"""Send a Jenkins status to a Slack incoming webhook or a loopback test server."""
import argparse
import json
import os
import threading
from http.server import BaseHTTPRequestHandler, HTTPServer
from urllib.parse import urlsplit
from urllib.request import HTTPRedirectHandler, Request, build_opener


class NoRedirect(HTTPRedirectHandler):
    def redirect_request(self, *args):
        return None


class Receiver(BaseHTTPRequestHandler):
    def log_message(self, *args):
        pass

    def do_POST(self):
        data = json.loads(self.rfile.read(int(self.headers["Content-Length"])))
        valid = (self.path == "/test" and self.headers.get_content_type() == "application/json"
                 and data == self.server.expected)
        self.send_response(200 if valid else 400)
        self.end_headers()
        self.wfile.write(b"ok" if valid else b"invalid")


def send(url, payload):
    req = Request(url, json.dumps(payload).encode(), {"Content-Type": "application/json"})
    with build_opener(NoRedirect).open(req, timeout=10) as response:
        if response.status != 200 or response.read().strip() != b"ok":
            raise ValueError("Unexpected reply")


def main():
    parser = argparse.ArgumentParser()
    mode = parser.add_mutually_exclusive_group(required=True)
    mode.add_argument("--live", action="store_true")
    mode.add_argument("--local", action="store_true")
    args = parser.parse_args()
    env = os.environ
    msg = "{JOB_NAME} #{BUILD_NUMBER} | {PIPELINE_STATUS} | {BUILD_URL}".format_map(env)
    payload = {"text": msg}
    if args.local:
        with HTTPServer(("127.0.0.1", 0), Receiver) as server:
            server.expected = payload
            server.timeout = 12
            thread = threading.Thread(target=server.handle_request, daemon=True)
            thread.start()
            send("http://127.0.0.1:%d/test" % server.server_port, payload)
            thread.join(2)
        print("[TEST LOCAL] HTTP 200 ok | " + msg)
    else:
        url = env["SLACK_WEBHOOK_URL"]
        parts = urlsplit(url)
        if (parts.scheme != "https" or parts.netloc != "hooks.slack.com"
                or not parts.path.startswith("/services/")):
            raise ValueError("Invalid Slack endpoint")
        send(url, payload)
        print("[SLACK] HTTP 200 ok | " + msg)


if __name__ == "__main__":
    try:
        main()
    except Exception:
        raise SystemExit("Notification failed. Check credentials and connectivity.") from None
