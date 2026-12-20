def runCommand(String command) {
    if (isUnix()) {
        sh command
    } else {
        bat command
    }
}

def notifySlack(String status) {
    withEnv(["PIPELINE_STATUS=${status}"]) {
        String cmd = isUnix() ? 'python3 ci/notify.py' : 'python ci/notify.py'
        if (params.SLACK_LIVE) {
            withCredentials([string(credentialsId: 'slack-webhook', variable: 'SLACK_WEBHOOK_URL')]) {
                runCommand(cmd + ' --live')
            }
        } else {
            runCommand(cmd + ' --local')
        }
    }
}

pipeline {
    agent any
    tools { maven 'Maven3' }
    options {
        skipDefaultCheckout(true)
        timeout(time: 15, unit: 'MINUTES')
    }
    parameters {
        booleanParam(name: 'SLACK_LIVE', defaultValue: false,
                     description: 'Envoyer au canal Slack via le secret slack-webhook')
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Notification de début') {
            steps { script { notifySlack('STARTED') } }
        }
        stage('Compilation') {
            steps { script { runCommand('mvn -B -ntp clean compile') } }
        }
        stage('Tests') {
            steps { script { runCommand('mvn -B -ntp test') } }
            post { always { junit 'target/surefire-reports/*.xml' } }
        }
        stage('JAR') {
            steps {
                script { runCommand('mvn -B -ntp -DskipTests package') }
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }
    post {
        always {
            script {
                if (fileExists('ci/notify.py')) {
                    notifySlack(currentBuild.currentResult)
                }
            }
        }
    }
}
