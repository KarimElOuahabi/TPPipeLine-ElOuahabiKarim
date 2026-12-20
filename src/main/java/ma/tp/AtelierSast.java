package ma.tp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Random;

/** Cas volontairement incorrects pour analyse statique uniquement. */
public final class AtelierSast {
    private AtelierSast() {
        // Classe utilitaire sans serveur ni connexion de production.
    }

    public static void suppressionFragile(Connection db, String nom) throws SQLException {
        try (Statement requete = db.createStatement()) {
            requete.executeUpdate("DELETE FROM exemples WHERE nom = '" + nom + "'");
        }
    }

    public static void suppressionParametree(Connection db, String nom) throws SQLException {
        try (PreparedStatement requete = db.prepareStatement("DELETE FROM exemples WHERE nom = ?")) {
            requete.setString(1, nom);
            requete.executeUpdate();
        }
    }

    public static String renduFragile(String nom) {
        return "<p>" + nom + "</p>";
    }

    public static String renduDansTexteHtml(String nom) {
        String texte = nom.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
        return "<p>" + texte + "</p>";
    }

    public static int codePrevisible() {
        return new Random().nextInt(1000000);
    }

    public static boolean memeNomFragile(String gauche, String droite) {
        return gauche == droite;
    }

    public static boolean memeNom(String gauche, String droite) {
        return java.util.Objects.equals(gauche, droite);
    }
}
