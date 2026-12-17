/*
 * Naoki Borie-Duclaud
 * Corentin Dareau
 * DB
 * Gestion d’un pressing
 * Novembre-Decembre 2026
 */
package tppressing;
 
public class PrestationIntensive extends PrestationStandard {
 
    private int typeTache;  // Type de la tache à nettoyer (1 : sueur, 2 : vin, 3 : graisse, 4 : encre) 
    private static final double[] MAJORATIONS = {10, 20, 30, 40};  // Majorations appliquées pour chaque type de tache
 
    public PrestationIntensive(char categorie, int typeTache) { // Constructeur de la prestation intensive
        super(categorie);
        this.typeTache = typeTache;
    }
 
    @Override
    public String toString() { // Retourne les détails de la prestation intensive avec le type de tache et sa majoration
        return super.toString() + "; Type de tache : " + typeTache + "; Majoration : " + MAJORATIONS[typeTache - 1] + "%;";
    }
 
    @Override
    public double lavage(double[][] tabTarifs) { // Redéfinit le prix du lavage en appliquant la majoration liée à la tache
        return super.lavage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1] / 100.0);
    }
 
    @Override
    public double detachage(double[][] tabTarifs) { // Redéfinit le prix du détachage en appliquant la majoration liée à la tache
        return super.detachage(tabTarifs) * (1 + MAJORATIONS[typeTache - 1] / 100.0);
    }
    @Override
    public String versFichier() { // Ajoute le type de tache à la chaîne sauvegardée dans le fichier texte
        return super.versFichier() + " : " + typeTache;
    }
}