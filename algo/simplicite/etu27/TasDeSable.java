package iut.sae.algo.simplicite.etu27;

public class TasDeSable {
    // verifie si on peut donner au haut
    public static boolean peutDonnerHaut(int[][] bac, int i, int j) {
        if (i - 1 < 0){
            return false;
        }else{
            return bac[i][j] - bac[i-1][j] > 1;
        }
    }
    // Test si on peut donner a droite
    public static boolean peutDonnerDroite(int[][] bac, int i, int j) {
        if (j + 1 >= bac[i].length){
            return false;
        }else{
            return bac[i][j] - bac[i][j+1] > 1;
        }
    }
    // verifie si on peut donner en bas
    public static boolean peutDonnerBas(int[][] bac, int i, int j) {
        if (i + 1 >= bac.length){
            return false;
        }else{
            return bac[i][j] - bac[i+1][j] > 1;
        }
    }
    // verifie si on peut donner a gauche
    public static boolean peutDonnerGauche(int[][] bac, int i, int j) {
        if (j - 1 < 0){
            return false;
        }else{
            return bac[i][j] - bac[i][j-1] > 1;
        }
    }
    // fait couler 1 grain de (i,j) vers (destI,destJ)
    public static void faireCouler(int[][] bac, int i, int j, int destI, int destJ) {
        bac[i][j] = bac[i][j] - 1;
        bac[destI][destJ] = bac[destI][destJ] + 1;
    }
    // fait un seul passage sur tout le bac
    // retourne true si au moins une case a bouge
    public static boolean unPassage(int[][] bac) {
        boolean quelqueChoseABouge = false;

        for (int i = 0; i < bac.length; i++) {
            for (int j = 0; j < bac[i].length; j++) {

                if (peutDonnerHaut(bac, i, j)) {
                    faireCouler(bac, i, j, i-1, j);
                    quelqueChoseABouge = true;
                }
                if (peutDonnerDroite(bac, i, j)) {
                    faireCouler(bac, i, j, i, j+1);
                    quelqueChoseABouge = true;
                }
                if (peutDonnerBas(bac, i, j)) {
                    faireCouler(bac, i, j, i+1, j);
                    quelqueChoseABouge = true;
                }
                if (peutDonnerGauche(bac, i, j)) {
                    faireCouler(bac, i, j, i, j-1);
                    quelqueChoseABouge = true;
                }
            }
        }

        return quelqueChoseABouge;
    }
    // effondre le tas jusqu'a ce qu'il soit stable
    public static int[][] effondrer(int[][] bac) {
        boolean encoreInstable = true;

        while (encoreInstable) {
            encoreInstable = unPassage(bac);
        }

        return bac;
    }
}
