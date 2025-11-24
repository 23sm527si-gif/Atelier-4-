package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Fichier {
    protected String nom;
    protected long taille; // en octets
    protected LocalDateTime dateCreation;
    protected String chemin;

    public Fichier(String nom, long taille, LocalDateTime dateCreation, String chemin) {
        this.nom = nom;
        this.taille = taille;
        this.dateCreation = dateCreation;
        this.chemin = chemin;
    }

    // Getters / Setters (encapsulation)
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public long getTaille() { return taille; }
    public void setTaille(long taille) { this.taille = taille; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public String getChemin() { return chemin; }
    public void setChemin(String chemin) { this.chemin = chemin; }

    // Abstraction : chaque type affiche son type
    public abstract String getType();

    // Méthode utilitaire
    protected String formatDate() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return dateCreation.format(fmt);
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Nom: %s | Taille: %d bytes | Date: %s | Chemin: %s",
                getType(), nom, taille, formatDate(), chemin
        );
    }
}