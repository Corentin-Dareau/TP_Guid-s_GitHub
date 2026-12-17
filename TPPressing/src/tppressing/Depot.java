/*
 * Naoki Borie-Duclaud
 * Corentin Dareau
 * DB
 * Gestion d’un pressing
 * Novembre-Decembre 2026
 */
package tppressing;
 
import java.time.LocalDateTime;
 
public class Depot {
 
    private int num; // Numéro de dépôt
    private Client client; // Client qui a déposé le vêtement
    private Prestation prest; // Prestation choisie
    private double prix; // Prix de la prestation
    private LocalDateTime dateD; // Date et heure auxquels le dépôt a été effectué
    private LocalDateTime dateR; // Date et heure auxquels le client a récupéré le vêtement
 
    public Depot(int num, Client client, Prestation prest, double prix, LocalDateTime dateD) { // Constructeur initialisant un nouveau dépôt
        this.num = num;
        this.client = client;
        this.prest = prest;
        this.prix = prix;
        this.dateD = dateD;
    }
 
    @Override
    public String toString() { // Retourne les détails complets du dépôt sous forme de texte
        return "Numero de depot : " + num + "; Client : [" + client.toString() + "]; Prestation : [" + prest + "]; Prix : " + prix + "; Date de depot : " + dateD + "; Date de retrait : " + dateR + ";";
    }
    public void retirer(){ // Méthode qui permet d’enregistrer les jour et heure de récupération du vêtement
        this.dateR = LocalDateTime.now();
    }
    public void setDateR(LocalDateTime dateR) { // Permet de fixer la date de retrait d'un dépôt à celle en paramètre
        this.dateR = dateR;
    }
    public Client getClient() { // Retourne le client
        return this.client;
    }
    public int getNum() {
        return this.num;
    }
    public LocalDateTime getDateD() { // Retourne la date de dépôt
        return this.dateD;
    }
 
    public LocalDateTime getDateR() { // Retourne la date de retrait
        return this.dateR;
    }
    public String versFichier() { // Formate les informations du dépôt sur 3 lignes pour la sauvegarde dans le fichier dépôts
        String ch = num + " : " + dateD; 
        if (dateR != null) {
            ch += " : " + dateR;
        }
        ch += System.lineSeparator() + client.getNom() + " : " + client.getTel();
        ch += System.lineSeparator() + prest.versFichier() + " : "+ String.format(java.util.Locale.US, "%.2f", prix);
        return ch;
    }
}