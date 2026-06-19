package iut.sae.algo.sobriete.etu51;

public class TasDeSable {

    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0 || bac[0].length == 0){
            return bac;
        }
        while (estInstable(bac)){
            grainEffondrer(bac);
        }
        return bac;
    }

    public static boolean estInstable(int[][] bac) {
        for (int ligne = 0; ligne < bac.length; ligne++) {
            for (int colonne = 0; colonne < bac[0].length; colonne++) {
                if (ligne > 0 && bac[ligne][colonne] - bac[ligne-1][colonne] >= 2){
                    return true;
                }
                if (ligne < bac.length-1 && bac[ligne][colonne] - bac[ligne+1][colonne] >= 2){
                    return true;
                }
                if (colonne > 0 && bac[ligne][colonne] - bac[ligne][colonne-1] >= 2){
                    return true;
                }
                if (colonne < bac[0].length-1 && bac[ligne][colonne] - bac[ligne][colonne+1] >= 2){
                    return true;
                }
            }
        }
        return false;
    }

    public static void grainEffondrer(int[][] bac) {
        for (int ligne = 0; ligne < bac.length; ligne++) {
            for (int colonne = 0; colonne < bac[0].length; colonne++) {
                if (ligne > 0 && bac[ligne][colonne] - bac[ligne-1][colonne] >= 2) {
                    bac[ligne][colonne]--;
                    bac[ligne-1][colonne]++;
                }
                if (colonne < bac[0].length-1 && bac[ligne][colonne] - bac[ligne][colonne+1] >= 2) {
                    bac[ligne][colonne]--;
                    bac[ligne][colonne+1]++;
                }
                if (ligne < bac.length-1 && bac[ligne][colonne] - bac[ligne+1][colonne] >= 2) {
                    bac[ligne][colonne]--;
                    bac[ligne+1][colonne]++;
                }
                if (colonne > 0 && bac[ligne][colonne] - bac[ligne][colonne-1] >= 2) {
                    bac[ligne][colonne]--;
                    bac[ligne][colonne-1]++;
                }
            }
        }
    }
}
