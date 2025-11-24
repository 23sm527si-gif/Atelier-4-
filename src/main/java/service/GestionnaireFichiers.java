package service;

import model.Fichier;

import java.util.ArrayList;
import java.util.List;

public class GestionnaireFichiers {
    private List<Fichier> fichiers;

    public GestionnaireFichiers() {
        this.fichiers = new ArrayList<>();
    }

    // CREATE
    public void ajouter(Fichier f) {
        fichiers.add(f);
    }

    // READ - lister tous
    public List<Fichier> listerTous() {
        return new ArrayList<>(fichiers); // retourne une copie pour sécurité
    }

    // READ - recherche par nom (exact)
    public Fichier rechercherParNom(String nom) {
        for (Fichier f : fichiers) {
            if (f.getNom().equalsIgnoreCase(nom)) return f;
        }
        return null;
    }

    // UPDATE - remplacer un fichier existant (en pratique on modifie l'objet)
    public boolean supprimer(String nom) {
        Fichier f = rechercherParNom(nom);
        if (f != null) {
            fichiers.remove(f);
            return true;
        }
        return false;
    }

    // DELETE - suppression via objet
    public boolean supprimer(Fichier f) {
        return fichiers.remove(f);
    }

    // Filtrer par type (ex: "Image", "Audio", "Texte", "Vidéo")
    public List<Fichier> listerParType(String type) {
        List<Fichier> result = new ArrayList<>();
        for (Fichier f : fichiers) {
            if (f.getType().equalsIgnoreCase(type)) result.add(f);
        }
        return result;
    }
}