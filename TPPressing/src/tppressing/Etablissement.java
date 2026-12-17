/*
* Naoki Borie-Duclaud
* Corentin Dareau
* DB
* Gestion d’un pressing
* Novembre-Decembre 2026
*/
package tppressing;
 
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
 
public class Etablissement {
 
    private String nom; // Nom de l'établissement
    private int nbreClients = 0; // Nombre de clients de l'établissement
    private int nbreDepots = 0; // Nombre de dépôts effectués dans l'établissement
    private Client[] tabClients = new Client[MAX_CLIENTS]; // Tableau contenant tous les clients de l'établissement
    private Depot[] tabDepots = new Depot[MAX_DEPOTS]; // Tableau contenant tous les dépôts effectués dans l'établissement
    private double[][] tabTarifs; // Tableau contenant les tarifs pratiqués par l'établissement
    private static final int MAX_CLIENTS = 100; // Taille du tableau de clients
    private static final int MAX_DEPOTS = 500; // Taille du tableau de dépôts
    private static final String FICH_CLIENTS = "FichierClients.txt"; // Nom du fichier de sauvegarde des clients
    private static final String FICH_DEPOTS = "FichierDepots.txt"; // Nom du fichier de sauvegarde des dépôts
 
    public Etablissement(String nom, double[][] tabTarifs) { // Constructeur de l'établissement
        this.nom = nom;
        this.tabTarifs = tabTarifs;
    }
 
    public void afficher() { // Affiche toutes les informations de l'établissement (clients, dépôts, tarifs et capacités)
        System.out.println("========== " + nom + " ==========");
        System.out.println("Nombre de clients : " + nbreClients);
        System.out.println("Nombre de depots : " + nbreDepots);
        System.out.println("Liste des clients : "); // Affichage des clients
        for (int i = 0; i < nbreClients; i++) {
            System.out.println(i + 1 + ") " + tabClients[i]);
        }
        System.out.println("Liste des depots : "); // Affichage des dépôts
        for (int i = 0; i < nbreDepots; i++) {
            System.out.println(i + 1 + ") " + tabDepots[i]);
        }
        System.out.println("Liste des tarifs : "); // Affichage de la grille des tarifs
        for (int i = 0; i < tabTarifs.length; i++) {
            for (int j = 0; j < tabTarifs[i].length; j++) {
                System.out.print(tabTarifs[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Nombre max de clients : " + MAX_CLIENTS);
        System.out.println("Nombre max de depots : " + MAX_DEPOTS);
    }
 
    public Client ajouter(String nom, String tel) { // Méthode qui permet d’ajouter un client au tableau des clients de l’établissement, en donnant son nom et son numéro de téléphone. Elle retourne le client ajouté.
        return ajouter(nom, tel, null);
    }
 
    public Client ajouter(String nom, String tel, String email) { // Méthode qui permet d’ajouter un client en donnant, en plus, son adresse électronique. Elle retourne le client ajouté
        if (nbreClients < MAX_CLIENTS) {
            Client client = new Client(nom, tel, email);
            int i = nbreClients;
            for (; i > 0 && tabClients[i - 1].placerApres(client); i--) { // Décale vers la droite les clients placés après le nouveau client
                tabClients[i] = tabClients[i - 1];
            }
            tabClients[i] = client;
            nbreClients++;
            return client;
        }
        return null; // Retourne null si le tableau est plein
    }
 
    public Client rechercher(String nom, String tel) { // Méthode qui permet de rechercher, dans le tableau de clients de l’établissement, le client correspondant aux nom et numéro de téléphone donnés. Elle retourne le client qu’elle a trouvé ou null s’il n’y en a pas.
        for (int i = 0; i < this.nbreClients; i++) {
            if (tabClients[i].getNom().equals(nom) && tabClients[i].getTel().equals(tel)) {
                return tabClients[i];
            }
        }
        return null;
    }
 
    private int prochainNumero() { //numero du prochain depot
        if (nbreDepots == 0) {
            return 1;
        }
        return tabDepots[nbreDepots - 1].getNum() + 1;
 
    }
 
    public double ajouter(Client client, char categorie, boolean repassage) { // Méthode qui permet d’ajouter un dépôt pour une prestation express, en donnant le client, la catégorie du vêtement déposé et en indiquant s’il doit être repassé ou non. Elle retourne le prix de la prestation.
        if (nbreDepots < MAX_DEPOTS) {
            PrestationExpress prest = new PrestationExpress(categorie, repassage);
            double prix = prest.nettoyage(tabTarifs);
            Depot depot = new Depot(prochainNumero(), client, prest, prix, LocalDateTime.now());
            tabDepots[nbreDepots] = depot;
            nbreDepots++;
            return prix;
        }
        return -1; //retourne -1 si il n'y a plus de place pour ce dépôt
    }
 
    public double ajouter(Client client, char categorie) { // Méthode qui permet d’ajouter un dépôt pour une prestation standard, en donnant le client et la catégorie du vêtement déposé. Elle retourne le prix de la prestation.
        if (nbreDepots < MAX_DEPOTS) {
            PrestationStandard prest = new PrestationStandard(categorie);
            double prix = prest.nettoyage(tabTarifs);
            Depot depot = new Depot(prochainNumero(), client, prest, prix, LocalDateTime.now());
            tabDepots[nbreDepots] = depot;
            nbreDepots++;
            return prix;
        }
        return -1; //retourne -1 si il n'y a plus de place pour ce dépôt
    }
 
    public double ajouter(Client client, char categorie, int typeTache) { // Méthode qui permet d’ajouter un dépôt pour une prestation intensive, en donnant le client, la catégorie du vêtement déposé et le type de tache à traiter. Elle retourne le prix de la prestation.
        if (nbreDepots < MAX_DEPOTS) {
            PrestationIntensive prest = new PrestationIntensive(categorie, typeTache);
            double prix = prest.nettoyage(tabTarifs);
            Depot depot = new Depot(prochainNumero(), client, prest, prix, LocalDateTime.now());
            tabDepots[nbreDepots] = depot;
            nbreDepots++;
            return prix;
        }
        return -1; //retourne -1 si il n'y a plus de place pour ce dépôt
    }
 
    public void deposer() { // Méthode qui permet d’enregistrer le dépôt d’un vêtement
        Scanner sc = new Scanner(System.in); // Identification du client (création s'il est nouveau)
        System.out.println("Saisissez votre nom : ");
        String nomClient = sc.nextLine();
        System.out.println("Saisissez votre nummero de telephone : ");
        String telClient = sc.nextLine();
        Client client = this.rechercher(nomClient, telClient);
        if (client == null) {
            System.out.println("Nouveau client. Saisissez votre email (ou appuyez sur Entree pour ignorer) : ");
            String emailClient = sc.nextLine();
            if (emailClient.isEmpty()) {
                client = this.ajouter(nomClient, telClient);
            } else {
                client = this.ajouter(nomClient, telClient, emailClient);
            }
 
            if (client == null) {
                System.out.println("Impossible d'ajouter le client : capacite maximale atteinte.");
                return;
            }
        }
 
        System.out.println("Combien de vetements souhaitez-vous deposer ? "); // Saisie des vêtements à déposer
        int nbVetements = 0;
        while (nbVetements <= 0) {
            if (sc.hasNextInt()) {
                nbVetements = sc.nextInt();
                sc.nextLine(); // Vide le scanner
            } else {
                System.out.println("Veuillez saisir un nombre entier : ");
                sc.nextLine(); // Vide la saisie invalide
            }
        }
        for (int i = 0; i < nbVetements; i++) {
            if (this.nbreDepots >= MAX_DEPOTS) {
                System.out.println("Impossible d'ajouter plus de depots : capacite maximale atteinte.");
                break;
            }
 
            System.out.println("--- Vetement " + (i + 1) + " ---");
            System.out.println("Type de prestation (Express (1), Standard (2), Intensive (3)) : "); // Choix et vérification du type de prestation
            int typePrest = -1;
            while (typePrest != 1 && typePrest != 2 && typePrest != 3) {
                if (sc.hasNextInt()) {
                    typePrest = sc.nextInt();
                    sc.nextLine(); // Vide le scanner
                    if (typePrest != 1 && typePrest != 2 && typePrest != 3) {
                        System.out.println("Veuillez choisir un type de prestation valide (Express (1), Standard (2), Intensive (3)) : ");
                    }
                } else {
                    System.out.println("Veuillez choisir un type de prestation valide (Express (1), Standard (2), Intensive (3)) : ");
                    sc.nextLine(); // Vide la saisie invalide
                }
            }
            System.out.println("Categorie du vetement (A : leger, B : moyen, C : lourd) : "); // Choix et vérification de la catégorie du vêtement
            char categorie = sc.nextLine().toUpperCase().charAt(0);
            while (categorie != 'A' && categorie != 'B' && categorie != 'C') {
                System.out.println("Veuillez saisir une categorie du vetement valide (A : leger, B : moyen, C : lourd) : ");
                categorie = sc.nextLine().toUpperCase().charAt(0);
            }
 
            double prix = -1; // Création du dépôt selon la prestation choisie
            if (typePrest == 1) {
                System.out.println("Souhaitez-vous le repassage ? (O/N) : ");
                char rep = sc.nextLine().toUpperCase().charAt(0);
                while (rep != 'O' && rep != 'N') {
                    System.out.println("Veuillez choisir une option valide. (O/N) : ");
                    rep = sc.nextLine().toUpperCase().charAt(0);
                }
                boolean repassage = rep == 'O';
                prix = this.ajouter(client, categorie, repassage);
            }
            if (typePrest == 2) {
                prix = this.ajouter(client, categorie);
            }
            if (typePrest == 3) {
                System.out.println("Type de tache (1 : sueur, 2 : vin, 3 : graisse, 4 : encre) : ");
                int typeTache = -1;
                while (typeTache != 1 && typeTache != 2 && typeTache != 3 && typeTache != 4) {
                    if (sc.hasNextInt()) {
                        typeTache = sc.nextInt();
                        sc.nextLine(); // Vide le scanner
                        if (typeTache != 1 && typeTache != 2 && typeTache != 3 && typeTache != 4) {
                            System.out.println("Veuillez choisir un type de tache valide (1 : sueur, 2 : vin, 3 : graisse, 4 : encre) : ");
                        }
                    } else {
                        System.out.println("Veuillez choisir un type de tache valide (1 : sueur, 2 : vin, 3 : graisse, 4 : encre) : ");
                        sc.nextLine(); // Vide la saisie invalide
                    }
                }
                prix = this.ajouter(client, categorie, typeTache);
            }
            if (prix != -1) {
                System.out.println("Depot enregistre. Prix de la prestation : " + prix + " euros.");
            }
        }
    }
 
    public void retirer() { // Méthode qui permet d’enregistrer la récupération d’un vêtement
        Scanner sc = new Scanner(System.in); // Recherche du client
        System.out.println("Saisissez votre nom : ");
        String nomClient = sc.nextLine();
        System.out.println("Saisissez votre numero de telephone : ");
        String telClient = sc.nextLine();
        Client client = this.rechercher(nomClient, telClient);
        if (client == null) {
            System.out.println("Client introuvable.");
            return;
        }
        int nbARecuperer = 0;
        System.out.println("Liste des vetements a recuperer :"); // Affichage des vêtements non encore retirés (dateR == null)
        for (int i = 0; i < this.nbreDepots; i++) {
            if (tabDepots[i].getClient().getNom().equals(nomClient) && tabDepots[i].getClient().getTel().equals(telClient) && tabDepots[i].getDateR() == null) {
                System.out.println("- " + tabDepots[i]);
                nbARecuperer++;
            }
        }
        if (nbARecuperer == 0) {
            System.out.println("Aucun vetement a recuperer pour ce client.");
            return;
        }
        for (int i = 0; i < this.nbreDepots; i++) { // Validation du retrait vêtement par vêtement
            if (tabDepots[i].getClient().getNom().equals(nomClient) && tabDepots[i].getClient().getTel().equals(telClient) && tabDepots[i].getDateR() == null) {
                System.out.println("Recuperer ce vetement : " + tabDepots[i] + " ? (O/N) : ");
                char rep = sc.nextLine().toUpperCase().charAt(0);
                while (rep != 'O' && rep != 'N') {
                    System.out.println("Veuillez choisir une option valide (O/N) : ");
                    rep = sc.nextLine().toUpperCase().charAt(0);
                }
                if (rep == 'O') {
                    tabDepots[i].retirer();
                    System.out.println("Retrait enregistre.");
                }
            }
        }
    }
 
    public void lister(LocalDate dateD) { // Méthode qui affiche la liste de tous les dépôts effectués à une date donnée.
        int compteur = 0;
        System.out.println("Liste des depots effectues le " + dateD + " :");
        for (int i = 0; i < this.nbreDepots; i++) {
            LocalDate dateDepot = tabDepots[i].getDateD().toLocalDate();
            if (dateDepot.equals(dateD)) {
                System.out.println("- " + tabDepots[i]);
                compteur++;
            }
        }
        if (compteur == 0) {
            System.out.println("Aucun depot effectue a cette date.");
        }
    }
 
    public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin) { // Méthode qui affiche la liste de tous les dépôts effectués par un client entre deux dates données (incluses).
        Client client = this.rechercher(nom, tel);
        if (client == null) {
            System.out.println("Client introuvable.");
            return;
        }
        int compteur = 0;
        System.out.println("Liste des depots de " + nom + " entre le " + dateDeb + " et le " + dateFin + " :");
        for (int i = 0; i < this.nbreDepots; i++) {
            LocalDate dateDepot = tabDepots[i].getDateD().toLocalDate();
            if (tabDepots[i].getClient().getNom().equals(nom) && tabDepots[i].getClient().getTel().equals(tel) && !dateDepot.isBefore(dateDeb) && !dateDepot.isAfter(dateFin)) {
                System.out.println("- " + tabDepots[i]);
                compteur++;
            }
        }
        if (compteur == 0) {
            System.out.println("Aucun depot trouve pour ce client sur cette periode.");
        }
    }
 
    public void versFichierClients() throws IOException { // Sauvegarde tous les clients dans le fichier texte FICH_CLIENTS
        FileWriter fw = new FileWriter(FICH_CLIENTS);
        for (int i = 0; i < nbreClients; i++) {
            String chaine = tabClients[i].versFichier();
            fw.write(chaine + System.lineSeparator());
        }
        fw.close();
    }
 
    public void depuisFichierClients() throws FileNotFoundException, IOException { // Charge les clients depuis le fichier texte FICH_CLIENTS dans tabClients
        FileReader fr = new FileReader(FICH_CLIENTS);
        BufferedReader br = new BufferedReader(fr);
        String ligne = br.readLine();
        nbreClients = 0;
        while (ligne != null) {
            String[] infos = ligne.split(" : ");
            Client Cl = null;
            if (infos.length == 3) {
                Cl = new Client(infos[0], infos[1], infos[2]);
            } else {
                Cl = new Client(infos[0], infos[1]);
            }
            tabClients[nbreClients] = Cl;
            nbreClients++;
            ligne = br.readLine();
        }
        fr.close();
    }
 
    public void versFichierDepots() throws IOException { // Sauvegarde tous les dépôts dans le fichier texte FICH_DEPOTS
        FileWriter fw = new FileWriter(FICH_DEPOTS);
        for (int i = 0; i < nbreDepots; i++) {
            String chaine = tabDepots[i].versFichier();
            fw.write(chaine + System.lineSeparator());
        }
        fw.close();
    }
 
    public void depuisFichierDepots() throws FileNotFoundException, IOException { // Charge les dépôts depuis le fichier texte FICH_DEPOTS (3 lignes par dépôt)
        FileReader fr = new FileReader(FICH_DEPOTS);
        BufferedReader br = new BufferedReader(fr);
        nbreDepots = 0;
        String ligne1 = br.readLine();
        while (ligne1 != null) {
            String ligne2 = br.readLine();
            String ligne3 = br.readLine();
            String[] infos1 = ligne1.split(" : "); // Lecture de la ligne 1 : numéro et dates
            int num = Integer.parseInt(infos1[0]);
            LocalDateTime dateD = LocalDateTime.parse(infos1[1]);
            String[] infos2 = ligne2.split(" : "); // Lecture de la ligne 2 : recherche (ou création) du client
            Client client = rechercher(infos2[0], infos2[1]);
            if (client == null) { // client absent du fichier des clients : on l'ajoute pour ne pas avoir de depot sans client
                client = ajouter(infos2[0], infos2[1]);
            }
            String[] infos3 = ligne3.split(" : "); // Lecture de la ligne 3 : reconstruction de la prestation et du prix
            char categorie = infos3[0].charAt(0);
            Prestation prest;
            double prix;
            if (infos3.length == 2) {
                prest = new PrestationStandard(categorie);
                prix = Double.parseDouble(infos3[1]);
            } else if (infos3[1].equals("true") || infos3[1].equals("false")) {
                prest = new PrestationExpress(categorie, Boolean.parseBoolean(infos3[1]));
                prix = Double.parseDouble(infos3[2]);
            } else {
                prest = new PrestationIntensive(categorie, Integer.parseInt(infos3[1]));
                prix = Double.parseDouble(infos3[2]);
            }
 
            Depot depot = new Depot(num, client, prest, prix, dateD); // Création de l'objet Depot et ajout dans le tableau
            if (infos1.length == 3) {
                depot.setDateR(LocalDateTime.parse(infos1[2]));
            }
            tabDepots[nbreDepots] = depot;
            nbreDepots++;
            ligne1 = br.readLine();
        }
        fr.close();
    }
}