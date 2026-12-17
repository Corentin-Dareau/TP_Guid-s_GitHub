/*
 * Naoki Borie-Duclaud
 * Corentin Dareau
 * DB
 * Gestion d’un pressing
 * Novembre-Decembre 2026
 */
package tppressing;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class TPPressing {

    public static void main(String[] args) throws IOException {
        double[][] tabTarifs = { // Initialisation de la grille des tarifs par catégorie {A, B, C}
            {8.0, 12.0, 14.0}, // Lavage
            {4.0, 4.20, 4.40}, // Séchage
            {3.0, 4.50, 5.25}, // Détachage
            {5.0, 5.0, 8.0} //Repassage
        };
        Etablissement etab = new Etablissement("Etablissement", tabTarifs); // Création d'une instance de la classe etablissement

        try { // Tente de charger les fichiers clients et depots, si ils ne sont pas présent, on continue quand même
            etab.depuisFichierClients();
            etab.depuisFichierDepots();
            System.out.println("Fichiers de sauvegarde charges.");
        } catch (FileNotFoundException e) {
            System.out.println("Fichiers de sauvegarde introuvables : Demarrage avec un etablissement vide.");
        }

        Scanner sc = new Scanner(System.in);
        String choix = "-1"; // Choix est un string afin de ne pas avoir d'erreurs si l'utilisateur ne saisit pas d'entier lors du choix

        while (!choix.equals("0")) {
            System.out.println(); // Affichage des options du menu
            System.out.println("==================== MENU PRESSING ====================");
            System.out.println("(1) Afficher les informations de l'etablissement");
            System.out.println("(2) Enregistrer un depot de vetement(s)");
            System.out.println("(3) Enregistrer le retrait d'un vetement");
            System.out.println("(4) Lister les depots effectues a une date donnee");
            System.out.println("(5) Lister les depots d'un client entre deux dates");
            System.out.println("(0) Sauvegarder et quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextLine();
            System.out.println();
            while (!choix.equals("0") && !choix.equals("1") && !choix.equals("2") && !choix.equals("3") && !choix.equals("4") && !choix.equals("5")) { // Contrôle de validité du choix saisi
                System.out.println("Choix invalide. Veuillez saisir un chiffre entre 0 et 5.");
                choix = sc.nextLine();
                System.out.println();
            }

            if (choix.equals("1")) { // Option 1 : Affichage général de l'établissement
                etab.afficher();
            }

            if (choix.equals("2")) { // Option 2 : Enregistrement de nouveaux dépôts
                etab.deposer();
            }

            if (choix.equals("3")) { // Option 3 : Enregistrement du retrait de vêtements
                etab.retirer();
            }

            if (choix.equals("4")) { // Option 4 : Recherche des dépôts à une date précise
                try {
                    System.out.print("Entrez la date recherchee (format AAAA-MM-JJ) : ");
                    LocalDate dateD = LocalDate.parse(sc.nextLine());
                    etab.lister(dateD);
                } catch (DateTimeParseException e) {
                    System.out.println("Format de date invalide. Utilisez le format AAAA-MM-JJ (ex: 2026-12-06).");
                }
            }

            if (choix.equals("5")) { // Option 5 : Recherche des dépôts d'un client sur une période
                try {
                    System.out.print("Nom du client : ");
                    String nomHist = sc.nextLine();
                    System.out.print("Numero de telephone : ");
                    String telHist = sc.nextLine();
                    System.out.print("Date de debut (format AAAA-MM-JJ) : ");
                    LocalDate dateDeb = LocalDate.parse(sc.nextLine());
                    System.out.print("Date de fin (format AAAA-MM-JJ) : ");
                    LocalDate dateFin = LocalDate.parse(sc.nextLine());
                    etab.lister(nomHist, telHist, dateDeb, dateFin);
                } catch (DateTimeParseException e) {
                    System.out.println("Format de date invalide. Utilisez le format AAAA-MM-JJ.");
                }
            }

            if (choix.equals("0")) { // Option 0 : Sortie de la boucle pour sauvegarder
                System.out.println("Sauvegarde des donnees en cours...");
                break;
            }
        }
        etab.versFichierClients(); // Sauvegarde finale des clients et des dépôts avant la fermeture du programme
        etab.versFichierDepots();
        System.out.println("Sauvegarde terminee. Arret du programme...");
    }
}
