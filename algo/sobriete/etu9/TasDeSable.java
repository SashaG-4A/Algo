package iut.sae.algo.sobriete.etu9;

public class TasDeSable {
    
    public static int[][] effondrer(int[][] bac) {
        if (bac == null || bac.length == 0) {
            return bac;
        }
        int nbchute = 1; 
        
        while (nbchute > 0) {
            
            nbchute = 0;
            
            for (int i = 0; i < bac.length; i++) {
                for (int j = 0; j < bac[0].length; j++) {
                    
                    if (i > 0 && bac[i][j] - bac[i - 1][j] > 1) {
                        bac[i][j]--;
                        bac[i - 1][j]++;
                        nbchute++;
                    }
                    if (j < bac[0].length - 1 && bac[i][j] - bac[i][j + 1] > 1) {
                        bac[i][j]--;
                        bac[i][j + 1]++;
                        nbchute++;
                    }
                    if (i < bac.length - 1 && bac[i][j] - bac[i + 1][j] > 1) {
                        bac[i][j]--;
                        bac[i + 1][j]++;
                        nbchute++;
                    }
                    if (j > 0 && bac[i][j] - bac[i][j - 1] > 1) {
                        bac[i][j]--;
                        bac[i][j - 1]++;
                        nbchute++;
                    }
                }
            }
        }
        
        return bac;
    }
}
