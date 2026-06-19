package iut.sae.algo.efficacite.etu19;

public class TasDeSable {
    /*
     * Principe :
     * Cet algorithme essaie de créer une zone de parcours délimitée plus petite que
     * le bac
     * Ce dernier est censé être efficace quand la zone délimitée est plus
     * petite que le bac. L'objectif est de parcourir le moins de cases
     * inutiles possibles.
     * Cas d'efficacité :
     * Pour un bac trés grand avec des tas rapprochés
     * cet algorithme sera plus efficace que la version de simplicité
     * 
     */

    public static int[][] effondrer(int bac[][]) {
        int lignes = bac.length;
        int colonnes = bac[0].length;
        if (lignes == 0 || colonnes == 0)
            return bac;

        // On cherche à limiter la zone de calcul
        int largeurMin = colonnes - 1;
        int largeurMax = 0;
        int hauteurMin = lignes - 1;
        int hauteurMax = 0;
        int rayon;
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {// On définit les bornes...
                if (bac[i][j] != 0) {
                    if (j < largeurMin) {
                        // le début de la largeur (borne gauche)
                        largeurMin = j;
                    }
                    if (i < hauteurMin) {
                        // Le début de la hauteur (borne haute)
                        hauteurMin = i;
                    }
                    if (j > largeurMax) {
                        // La fin de la largeur (borne droite)
                        largeurMax = j;
                    }
                    if (i > hauteurMax) {
                        // La fin de la hauteur (borne basse)
                        hauteurMax = i;
                    }
                    // On élargit cette zone en fonction de la hauteur du tas de sable actuel
                    rayon = bac[i][j] / 2;
                    // On détermine jusqu'où on peut élargir la zone délimitée
                    if (largeurMax + rayon <= bac[0].length) {
                        largeurMax += rayon; // Si la zone délimitée + le rayon de la pile rentre dans le bac alors on
                                             // ajoute le rayon à la largeur maximale de la zone délimitée
                    } else {
                        largeurMax = bac[0].length; // Sinon on élargit la zone délimitée autant qu'on peut (c'est à
                                                    // dire la largeur du bac)
                    }
                    if (largeurMin - rayon >= 0) { // S'il y'a de la place à gauche...
                        largeurMin -= rayon; // On élargit la zone délimitée vers la gauche de largeur rayon
                    } else {
                        largeurMin = 0; // Sinon on élargit autant qu'on peut vers la gauche
                    }
                    if (hauteurMin - rayon >= 0) {// On verifie la possibilite d'élargir en haut
                        hauteurMin -= rayon;
                    } else {
                        hauteurMin = 0; // Sinon on élargit autant qu'on peut jusqu'à la limite
                    }
                    if (hauteurMax + rayon <= bac.length) { // On vérifie si on peut élargir en bas
                        hauteurMax += rayon;
                    } else {
                        hauteurMax = bac.length; // Sinon on élargit autant qu'on peut
                    }
                }
            }
        }

        boolean bloquee = false;
        while (!bloquee) {
            int modif = 0;
            for (int i = hauteurMin; i < hauteurMax; i++) {
                for (int j = largeurMin; j < largeurMax; j++) {
                    if (ecoulerHaut(bac, i, j, lignes, colonnes))
                        modif++;
                    if (ecoulerDroite(bac, i, j, lignes, colonnes))
                        modif++;
                    if (ecoulerBas(bac, i, j, lignes, colonnes))
                        modif++;
                    if (ecoulerGauche(bac, i, j, lignes, colonnes))
                        modif++;
                }
            }
            if (modif == 0) {
                bloquee = true;
            }
        }

        return bac;
    }

    /**
     * Cette fonction vérifie si le tas peut s'écouler en haut et s'écoule
     */
    public static boolean ecoulerHaut(int[][] bac, int i, int j, int lignes, int colonnes) {
        if (i > 0 && (bac[i][j] - bac[i - 1][j]) >= 2) {
            bac[i - 1][j] += 1;
            bac[i][j] -= 1;
            return true;
        }
        return false;
    }

    /**
     * Cette fonction vérifie si le tas peut s'écouler à droite et s'écoule
     */
    public static boolean ecoulerDroite(int[][] bac, int i, int j, int lignes, int colonnes) {
        if (j + 1 < colonnes && (bac[i][j] - bac[i][j + 1]) >= 2) {
            bac[i][j + 1] += 1;
            bac[i][j] -= 1;
            return true;
        }
        return false;
    }

    /**
     * Cette fonction vérifie si le tas peut s'écouler en Bas et s'écoule
     */
    public static boolean ecoulerBas(int[][] bac, int i, int j, int lignes, int colonnes) {
        if (i + 1 < lignes && (bac[i][j] - bac[i + 1][j]) >= 2) {
            bac[i + 1][j] += 1;
            bac[i][j] -= 1;
            return true;
        }
        return false;
    }

    /**
     * Cette fonction vérifie si le tas peut s'écouler à Gauche et s'écoule
     */
    public static boolean ecoulerGauche(int[][] bac, int i, int j, int lignes, int colonnes) {
        if (j > 0 && (bac[i][j] - bac[i][j - 1]) >= 2) {
            bac[i][j - 1] += 1;
            bac[i][j] -= 1;
            return true;
        }
        return false;
    }

}
