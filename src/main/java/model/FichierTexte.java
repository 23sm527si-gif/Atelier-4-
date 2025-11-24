package model;

import java.time.LocalDateTime;

public class FichierTexte extends Fichier {
    private String encodage; // ex: UTF-8
    private int nombreLignes;

    public FichierTexte(String nom, long taille, LocalDateTime dateCreation, String chemin,
                        String encodage, int nombreLignes) {
        super(nom, taille, dateCreation, chemin);
        this.encodage = encodage;
        this.nombreLignes = nombreLignes;
    }

    public String getEncodage() { return encodage; }
    public void setEncodage(String encodage) { this.encodage = encodage; }

    public int getNombreLignes() { return nombreLignes; }
    public void setNombreLignes(int nombreLignes) { this.nombreLignes = nombreLignes; }

    @Override
    public String getType() {
        return "Texte";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Encodage: %s | Lignes: %d", encodage, nombreLignes);
    }
}