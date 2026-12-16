
package bowling;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PartieMultiJoueursTest {

    @Test
    void demarrerUnePartie() {

        IPartieMultiJoueurs partie = new PartieMultiJoueurs();

        String resultat = partie.demarreNouvellePartie(
            new String[]{"Pierre", "Paul"}
        );

        assertEquals(
            "Prochain tir : joueur Pierre, tour n° 1, boule n° 1",
            resultat
        );
    }

    @Test
    void passageAuJoueurSuivant() {

        IPartieMultiJoueurs partie = new PartieMultiJoueurs();

        partie.demarreNouvellePartie(
            new String[]{"Pierre", "Paul"}
        );

        assertEquals(
            "Prochain tir : joueur Pierre, tour n° 1, boule n° 2",
            partie.enregistreLancer(5)
        );

        assertEquals(
            "Prochain tir : joueur Paul, tour n° 1, boule n° 1",
            partie.enregistreLancer(3)
        );
    }

    @Test
    void calculDesScoresIndividuels() {

        IPartieMultiJoueurs partie = new PartieMultiJoueurs();

        partie.demarreNouvellePartie(
            new String[]{"Pierre", "Paul"}
        );

        partie.enregistreLancer(5);
        partie.enregistreLancer(3);

        partie.enregistreLancer(10);

        partie.enregistreLancer(7);
        partie.enregistreLancer(3);

        assertEquals(18, partie.scorePour("Pierre"));
        assertEquals(10, partie.scorePour("Paul"));
    }

    @Test
    void joueurInconnu() {

        IPartieMultiJoueurs partie = new PartieMultiJoueurs();

        partie.demarreNouvellePartie(
            new String[]{"Pierre", "Paul"}
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> partie.scorePour("Jacques")
        );
    }

    @Test
    void tableauDeJoueursInvalide() {

        IPartieMultiJoueurs partie = new PartieMultiJoueurs();

        assertThrows(
            IllegalArgumentException.class,
            () -> partie.demarreNouvellePartie(null)
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> partie.demarreNouvellePartie(new String[]{})
        );
    }

    @Test
    void partieNonDemarree() {

        IPartieMultiJoueurs partie = new PartieMultiJoueurs();

        assertThrows(
            IllegalStateException.class,
            () -> partie.enregistreLancer(5)
        );
    }
}
