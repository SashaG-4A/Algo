package iut.sae.algo.sobriete.etu39;

public class TasDeSable {
    public static int[][] effondrer(int bac[][]) {
        boolean changement = true;
        while (changement) {
            changement = false;
            for (int i = 0; i < bac.length; i++) {
                for (int j = 0; j < bac[0].length; j++) {
                    if (i - 1 >= 0 && bac[i][j] - bac[i - 1][j] >= 2) {
                        bac[i][j]--;
                        bac[i - 1][j]++;
                        changement = true;
                    }
                    if (j + 1 < bac[0].length && bac[i][j] - bac[i][j + 1] >= 2) {
                        bac[i][j]--;
                        bac[i][j + 1]++;
                        changement = true;
                    }
                    if (i + 1 < bac.length && bac[i][j] - bac[i + 1][j] >= 2) {
                        bac[i][j]--;
                        bac[i + 1][j]++;
                        changement = true;
                    }
                    if (j - 1 >= 0 && bac[i][j] - bac[i][j - 1] >= 2) {
                        bac[i][j]--;
                        bac[i][j - 1]++;
                        changement = true;
                    }

                }
            }
        }
        return bac;
    }

}     
