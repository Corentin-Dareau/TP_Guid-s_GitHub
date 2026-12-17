/*
 * Naoki Borie-Duclaud
 * Corentin Dareau
 * DB
 * Gestion d’un pressing
 * Novembre-Decembre 2026
 */
package tppressing;

public class PrestationExpress extends Prestation {

    private boolean repassage;  //true si le vêtement doit être repassé, false sinon 

    public PrestationExpress(char categorie, boolean repassage) { // Constructeur de la prestation express
        super(categorie);
        this.repassage = repassage;
    }

    @Override
    public String toString() { // Retourne la description de la prestation express
        if (repassage == true) {
            return super.toString() + "; Le vetement doit etre repasse";
        } else {
            return super.toString() + "; Le vetement ne doit pas etre repasse";
        }
    }

    @Override
    public double nettoyage(double[][] tabTarifs) { // Calcule le prix total : lavage + séchage (+ repassage si demandé)
        double prix = lavage(tabTarifs) + sechage(tabTarifs);
        if (repassage) {
            prix += repassage(tabTarifs);
        }
        return prix;
    }

    @Override
    public String versFichier() { // Rajoute dans le fichier dépôts si le repassage a été demandé ou pas
        return super.versFichier() + " : " + repassage;
    }
}
