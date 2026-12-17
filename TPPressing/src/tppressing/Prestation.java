/*
 * Naoki Borie-Duclaud
 * Corentin Dareau
 * DB
 * Gestion d’un pressing
 * Novembre-Decembre 2026
 */
package tppressing;
 
public abstract class Prestation{
 
    private char categorie; //catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd)
 
    public Prestation(char categorie) { //ne peut pas être abstrait car il initialise categorire 
        this.categorie = categorie;
    }
 
    public double lavage(double[][] tabTarifs) { //méthode qui permet de calculer le prix du lavage, étant donné le tableau contenant les tarifs de l’établissement, elle ne peut pas être abstraite car le calcul est le même pour toutes les sous classes
        double Prix = 0;
        if (categorie == 'A') {
            Prix = tabTarifs[0][0];
        } else if (categorie == 'B') {
            Prix = tabTarifs[0][1];
        } else if (categorie == 'C') {
            Prix = tabTarifs[0][2];
        }
        return Prix;
    }
 
    public double sechage(double[][] tabTarifs) {  //méthode qui permet de calculer le prix du sechage, étant donné le tableau contenant les tarifs de l’établissement, elle ne peut pas être abstraite car le calcul est le même pour toutes les sous classes 
        double Prix = 0;
        if (categorie == 'A') {
            Prix = tabTarifs[1][0];
        } else if (categorie == 'B') {
            Prix = tabTarifs[1][1];
        } else if (categorie == 'C') {
            Prix = tabTarifs[1][2];
        }
        return Prix;
    }
 
    public double detachage(double[][] tabTarifs) { //méthode qui permet de calculer le prix du détachage, étant donné le tableau contenant les tarifs de l’établissement, elle ne peut pas être abstraite car le calcul est le même pour toutes les sous classes 
        double Prix = 0;
        if (categorie == 'A') {
            Prix = tabTarifs[2][0];
        } else if (categorie == 'B') {
            Prix = tabTarifs[2][1];
        } else if (categorie == 'C') {
            Prix = tabTarifs[2][2];
        }
        return Prix;
    }
 
    public double repassage(double[][] tabTarifs) { //Cette méthode ne peut pas être abstraite car le calcul est le même pour toutes les sous classes
        double Prix = 0;
        if (categorie == 'A') {
            Prix = tabTarifs[3][0];
        } else if (categorie == 'B') {
            Prix = tabTarifs[3][1];
        } else if (categorie == 'C') {
            Prix = tabTarifs[3][2];
        }
        return Prix;
    }
 
    public abstract double nettoyage(double[][] tabTarifs); //Cette méthode peut être abstraite car le calcul est différents en fonction de la prestation choisi
    @Override
    public String toString() {  //Cette méthode ne peut pas être abstraite car ça ne change pas en fonction des sous classes est le même pour toutes les sous classes
        return "Categorie du vetement : " + categorie;
    }
    public String versFichier() {
        return "" + categorie;
    }
}