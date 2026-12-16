
package bowling;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Gère une partie de bowling avec plusieurs joueurs.
 */
public class PartieMultiJoueurs implements IPartieMultiJoueurs {

    private Map<String, PartieMonoJoueur> joueurs;
    private List<String> nomsDesJoueurs;

    private int joueurCourant;
    private boolean demarree;

    /**
     * Constructeur
     */
    public PartieMultiJoueurs() {
        joueurs = new LinkedHashMap<>();
        nomsDesJoueurs = new ArrayList<>();
        joueurCourant = 0;
        demarree = false;
    }

    /**
     * Démarre une nouvelle partie.
     */
    @Override
    public String demarreNouvellePartie(String[] nomsDesJoueurs) {

        if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
            throw new IllegalArgumentException(
                "Il faut au moins un joueur"
            );
        }

        joueurs.clear();
        this.nomsDesJoueurs.clear();

        for (String nom : nomsDesJoueurs) {

            if (nom == null || nom.trim().isEmpty()
                    || joueurs.containsKey(nom)) {
                throw new IllegalArgumentException(
                    "Nom de joueur invalide ou en double"
                );
            }

            joueurs.put(nom, new PartieMonoJoueur());
            this.nomsDesJoueurs.add(nom);
        }

        joueurCourant = 0;
        demarree = true;

        return prochainTir();
    }

    /**
     * Enregistre un lancer pour le joueur courant.
     */
    @Override
    public String enregistreLancer(int nombreDeQuillesAbattues) {

        if (!demarree) {
            throw new IllegalStateException(
                "La partie n'a pas encore commencé"
            );
        }

        PartieMonoJoueur partie =
            joueurs.get(nomsDesJoueurs.get(joueurCourant));

        boolean tourContinue =
            partie.enregistreLancer(nombreDeQuillesAbattues);

        // Si le tour est terminé, on passe au joueur suivant.
        if (!tourContinue) {
            passerAuJoueurSuivant();
        }

        return prochainTir();
    }

    /**
     * Passe au prochain joueur dont la partie n'est pas terminée.
     */
    private void passerAuJoueurSuivant() {

        int nombreDeJoueurs = nomsDesJoueurs.size();

        for (int i = 1; i <= nombreDeJoueurs; i++) {

            int prochainIndex =
                (joueurCourant + i) % nombreDeJoueurs;

            String nom = nomsDesJoueurs.get(prochainIndex);

            if (!joueurs.get(nom).estTerminee()) {
                joueurCourant = prochainIndex;
                return;
            }
        }

        // Tous les joueurs ont terminé leur partie.
        joueurCourant = -1;
    }

    /**
     * Construit le message indiquant le prochain lancer.
     */
    private String prochainTir() {

        if (joueurCourant == -1) {
            return "Partie terminée";
        }

        String nom = nomsDesJoueurs.get(joueurCourant);

        PartieMonoJoueur partie = joueurs.get(nom);

        return "Prochain tir : joueur " + nom
            + ", tour n° " + partie.numeroTourCourant()
            + ", boule n° " + partie.numeroProchainLancer();
    }

    /**
     * Retourne le score d'un joueur.
     */
    @Override
    public int scorePour(String nomDuJoueur) {

        if (!joueurs.containsKey(nomDuJoueur)) {
            throw new IllegalArgumentException("Joueur inconnu");
        }

        return joueurs.get(nomDuJoueur).score();
    }
}
