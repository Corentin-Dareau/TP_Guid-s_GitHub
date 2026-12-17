/*
 * Naoki Borie-Duclaud
 * Corentin Dareau
 * DB
 * Gestion d’un pressing
 * Novembre-Decembre 2026
 */
package tppressing;
 
public class PrestationStandard extends Prestation {
 
    public PrestationStandard(char categorie) { // Constructeur de la prestation standard
        super(categorie);
    }
 
    @Override
    public double nettoyage(double[][] tabTarifs) { // Calcule le prix total en additionnant les 4 phases du traitement
    return detachage(tabTarifs) + lavage(tabTarifs) + sechage(tabTarifs) + repassage(tabTarifs);
    }
    @Override
    public String toString() { // Retourne la description de la prestation standard
        return super.toString();
    }
}