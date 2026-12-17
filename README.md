# TP Pressing : gestion d'un pressing en Java

Projet réalisé dans le cadre du cours de Conception et Programmation Objet (EPF, 2ème année, 2026/2027).

Auteurs : Naoki Borie-Duclaud et Corentin Dareau (groupe DB)

## Contexte

Un pressing propose trois types de prestations pour traiter les vêtements de ses clients :

- **Express** : lavage et séchage, repassage en option
- **Standard** : détachage, lavage, séchage et repassage
- **Intensive** : comme la standard, mais le prix du détachage et du lavage est majoré selon le type de tache (sueur 10 %, vin 20 %, graisse 30 %, encre 40 %)

Le prix dépend de la prestation et de la catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd).

## Objectifs

- Mettre en pratique les concepts de la programmation orientée objet : encapsulation, héritage, polymorphisme, constantes
- Respecter une conception imposée par des diagrammes UML
- Séparer les saisies, les affichages et les traitements
- Sauvegarder et recharger les données dans des fichiers texte

## Fonctionnalités

Le programme fonctionne en mode console avec un menu :

1. Afficher les informations de l'établissement (clients, dépôts, grille tarifaire)
2. Enregistrer un dépôt de vêtement (création du client s'il n'existe pas, choix de la prestation, calcul du prix)
3. Enregistrer le retrait d'un vêtement
4. Lister les dépôts effectués à une date donnée
5. Lister les dépôts d'un client entre deux dates
6. Sauvegarder et quitter : les clients et les dépôts sont enregistrés dans `FichierClients.txt` et `FichierDepots.txt`, puis rechargés au démarrage suivant

## Organisation du code

| Classe | Rôle |
|---|---|
| `Client` | Nom, téléphone et adresse électronique facultative d'un client |
| `Prestation` | Classe mère : catégorie du vêtement et calcul du prix |
| `PrestationExpress` | Hérite de `Prestation`, repassage en option |
| `PrestationStandard` | Hérite de `Prestation`, ajoute le détachage et le repassage |
| `PrestationIntensive` | Hérite de `PrestationStandard`, applique la majoration selon la tache |
| `Depot` | Un dépôt : client, prestation, prix, dates de dépôt et de retrait |
| `Etablissement` | Gère les tableaux de clients, de dépôts et de tarifs, ainsi que les fichiers |
| `TPPressing` | Programme principal et menu |

## Technologies utilisées

- Java (JDK 17 ou plus)
- NetBeans, projet « Java with Ant »
- `java.time` (`LocalDate`, `LocalDateTime`) pour les dates
- Fichiers texte pour la sauvegarde des données
- Git et GitHub pour le suivi des versions

## Lancer le programme

Ouvrir le dossier `TPPressing` dans NetBeans (File > Open Project), puis Run (F6).
