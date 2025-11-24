package ui;

import model.*;
import service.GestionnaireFichiers;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private GestionnaireFichiers gestionnaire = new GestionnaireFichiers();
    private Scanner sc = new Scanner(System.in);

    public void afficher() {
        int choix;
        do {
            System.out.println("\n=== GESTIONNAIRE DE FICHIERS ===");
            System.out.println("1. Créer un fichier");
            System.out.println("2. Lister tous les fichiers");
            System.out.println("3. Rechercher un fichier par nom");
            System.out.println("4. Modifier un fichier (ex: renommer / changer chemin)");
            System.out.println("5. Supprimer un fichier");
            System.out.println("6. Lister par type (Texte/Image/Audio/Vidéo)");
            System.out.println("0. Quitter");
            System.out.print("Choix > ");
            choix = safeNextInt();

            switch (choix) {
                case 1 -> creerFichier();
                case 2 -> listerTous();
                case 3 -> rechercher();
                case 4 -> modifier();
                case 5 -> supprimer();
                case 6 -> listerParType();
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);
    }

    private int safeNextInt() {
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Veuillez entrer un nombre : ");
        }
        int v = sc.nextInt();
        sc.nextLine(); // consomme la fin de ligne
        return v;
    }

    private long safeNextLong(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextLong()) {
            sc.nextLine();
            System.out.print("Entrez un nombre entier : ");
        }
        long v = sc.nextLong();
        sc.nextLine();
        return v;
    }

    private double safeNextDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            sc.nextLine();
            System.out.print("Entrez un nombre (ex: 12.5) : ");
        }
        double v = sc.nextDouble();
        sc.nextLine();
        return v;
    }

    private void creerFichier() {
        System.out.println("Type de fichier : 1=Texte 2=Image 3=Audio 4=Vidéo");
        int t = safeNextInt();
        System.out.print("Nom du fichier (ex: doc.txt) : ");
        String nom = sc.nextLine();
        long taille = safeNextLong("Taille (octets) : ");
        System.out.print("Chemin (ex: /home/user/docs) : ");
        String chemin = sc.nextLine();
        LocalDateTime date = LocalDateTime.now();

        switch (t) {
            case 1 -> {
                System.out.print("Encodage (ex: UTF-8) : ");
                String enc = sc.nextLine();
                System.out.print("Nombre de lignes : ");
                int lignes = safeNextInt();
                FichierTexte ft = new FichierTexte(nom, taille, date, chemin, enc, lignes);
                gestionnaire.ajouter(ft);
                System.out.println("Fichier texte créé !");
            }
            case 2 -> {
                System.out.print("Résolution (ex: 1920x1080) : ");
                String res = sc.nextLine();
                System.out.print("Format (ex: PNG, JPG) : ");
                String fmt = sc.nextLine();
                FichierImage fi = new FichierImage(nom, taille, date, chemin, res, fmt);
                gestionnaire.ajouter(fi);
                System.out.println("Fichier image créé !");
            }
            case 3 -> {
                double duree = safeNextDouble("Durée (secondes) : ");
                System.out.print("Codec (ex: mp3) : ");
                String codec = sc.nextLine();
                FichierAudio fa = new FichierAudio(nom, taille, date, chemin, duree, codec);
                gestionnaire.ajouter(fa);
                System.out.println("Fichier audio créé !");
            }
            case 4 -> {
                double duree = safeNextDouble("Durée (secondes) : ");
                System.out.print("Résolution (ex: 1920x1080) : ");
                String resv = sc.nextLine();
                System.out.print("Codec (ex: h264) : ");
                String codecv = sc.nextLine();
                FichierVideo fv = new FichierVideo(nom, taille, date, chemin, duree, resv, codecv);
                gestionnaire.ajouter(fv);
                System.out.println("Fichier vidéo créé !");
            }
            default -> System.out.println("Type inconnu.");
        }
    }

    private void listerTous() {
        List<Fichier> all = gestionnaire.listerTous();
        if (all.isEmpty()) {
            System.out.println("Aucun fichier.");
            return;
        }
        for (Fichier f : all) {
            System.out.println(f);
        }
    }

    private void rechercher() {
        System.out.print("Nom à rechercher : ");
        String nom = sc.nextLine();
        Fichier f = gestionnaire.rechercherParNom(nom);
        if (f == null) {
            System.out.println("Fichier introuvable.");
        } else {
            System.out.println("Trouvé : " + f);
        }
    }

    private void modifier() {
        System.out.print("Nom du fichier à modifier : ");
        String nom = sc.nextLine();
        Fichier f = gestionnaire.rechercherParNom(nom);
        if (f == null) {
            System.out.println("Fichier introuvable.");
            return;
        }

        System.out.println("1. Renommer\n2. Changer chemin\n3. Changer taille\n0. Annuler");
        int choix = safeNextInt();
        switch (choix) {
            case 1 -> {
                System.out.print("Nouveau nom : ");
                String n = sc.nextLine();
                f.setNom(n);
                System.out.println("Nom modifié.");
            }
            case 2 -> {
                System.out.print("Nouveau chemin : ");
                String c = sc.nextLine();
                f.setChemin(c);
                System.out.println("Chemin modifié.");
            }
            case 3 -> {
                long t = safeNextLong("Nouvelle taille (octets) : ");
                f.setTaille(t);
                System.out.println("Taille modifiée.");
            }
            case 0 -> System.out.println("Annulé.");
            default -> System.out.println("Choix invalide.");
        }
    }

    private void supprimer() {
        System.out.print("Nom du fichier à supprimer : ");
        String nom = sc.nextLine();
        boolean ok = gestionnaire.supprimer(nom);
        if (ok) System.out.println("Supprimé.");
        else System.out.println("Suppression échouée : fichier introuvable.");
    }

    private void listerParType() {
        System.out.print("Type (Texte/Image/Audio/Vidéo) : ");
        String type = sc.nextLine();
        List<Fichier> list = gestionnaire.listerParType(type);
        if (list.isEmpty()) System.out.println("Aucun fichier de ce type.");
        else for (Fichier f : list) System.out.println(f);
    }
}