/*
 * Naoki Borie-Duclaud
 * Corentin Dareau
 * DB
 * Gestion d’un pressing
 * Novembre-Decembre 2026
 */
package tppressing;
 
public class Client {
 
    private String nom; // Nom du client
    private String tel; // Numéro de téléphone
    private String email; // Adresse électronique
 
    public Client(String nom, String tel) { // Constructeur qui permet de créer un client en donnant un nom et un numéro de téléphone
        this.nom = nom;
        this.tel = tel;
        this.email = null;
    }
 
    public Client(String nom, String tel, String email) { // Constructeur qui permet de créer un client en donnant en plus une adresse électronique, lorsqu’elle est renseigné
        this.nom = nom;
        this.tel = tel;
        this.email = email;
    }
 
    public String toString() { //Retourne les informations du client sous forme de texte
        return "Nom : " + nom + "; Telephone : " + tel + "; Email : " + email + ";";
    }
 
    public boolean placerApres(Client autre) { // Méthode qui permet de comparer deux clients. Elle retourne true si le client correspondant à l’objet appelant doit être placé après l’autre dans le tableau des clients, false sinon.
        int res = this.nom.compareTo(autre.nom);
        if (res != 0) {
            return res > 0;
        }
        return this.tel.compareTo(autre.tel) > 0;
    }
 
    public String getNom() { // Retourne le nom du client
        return this.nom;
    }
 
    public String getTel() { // Retourne le numéro de téléphone du client
        return this.tel;
    }
    public String versFichier(){ // Formate les données du client pour la sauvegarde dans le fichier texte
        String ch = nom + " : "+tel;
        if (email!=null){
            ch+=" : "+email;
        }
        return ch; 
    }
}