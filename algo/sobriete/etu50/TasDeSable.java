package iut.sae.algo.sobriete.etu50;

public class TasDeSable 
{
    public static int[][] effondrer(int bac[][]) 
    {
        if (bac == null) return null;
        boolean Ismouvement = true;

        while (Ismouvement) 
        {
            Ismouvement = false;

            for (int i = 0; i < bac.length; i++) 
            {
                for (int j = 0; j < bac[i].length; j++) 
                {
                    if (repartir(bac, i, j)) 
                    {
                        Ismouvement = true;
                    }
                }
            }
        }
        
        return bac;
    }

    private static boolean repartir(int[][] tas, int i, int j) 
    {
        if (tas[i][j] <= 0) return false;
        
        boolean estInstable = false;
        
        // On regarde en haut
        if (i > 0 && tas[i][j] - tas[i-1][j] > 1) 
        {
            tas[i-1][j]++; 
            tas[i][j]--; 

            estInstable = true;
        }
        
        // On regarde à droite
        if (j + 1 < tas[i].length && tas[i][j] - tas[i][j+1] > 1) 
        {
            tas[i][j+1]++; 
            tas[i][j]--; 

            estInstable = true;
        }

        // On regarde à gauche
        if (i + 1 < tas.length && tas[i][j] - tas[i+1][j] > 1) 
        {
            tas[i+1][j]++; 
            tas[i][j]--; 

            estInstable = true;
        }

        // On regarde en bas
        if (j > 0 && tas[i][j] - tas[i][j-1] > 1) 
        {
            tas[i][j-1]++; 
            tas[i][j]--; 

            estInstable = true;
        }
        
        return estInstable;
        }
}
