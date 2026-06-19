package iut.sae.algo.simplicite.etu66;

public class TasDeSable {

    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0 || bac[0].length == 0) {
            return bac;
        }

        int nbLignes = bac.length;
        int nbColonnes = bac[0].length;
        boolean modifie = true;

        while (modifie) {
            modifie = false;
            for (int i = 0; i < nbLignes; i++) {
                for (int j = 0; j < nbColonnes; j++) {
                    // Tente de faire glisser un grain vers le haut
                    if (i > 0 && bac[i][j] - bac[i - 1][j] >= 2) {
                        bac[i][j]--;
                        bac[i - 1][j]++;
                        modifie = true;
                    }
                    // Tente de faire glisser un grain vers la droite
                    if (j < nbColonnes - 1 && bac[i][j] - bac[i][j + 1] >= 2) {
                        bac[i][j]--;
                        bac[i][j + 1]++;
                        modifie = true;
                    }
                    // Tente de faire glisser un grain vers le bas
                    if (i < nbLignes - 1 && bac[i][j] - bac[i + 1][j] >= 2) {
                        bac[i][j]--;
                        bac[i + 1][j]++;
                        modifie = true;
                    }
                    // Tente de faire glisser un grain vers la gauche
                    if (j > 0 && bac[i][j] - bac[i][j - 1] >= 2) {
                        bac[i][j]--;
                        bac[i][j - 1]++;
                        modifie = true;
                    }
                }
            }
        }

        return bac;
    }
}
