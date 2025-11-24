package model;

import java.time.LocalDateTime;

public class FichierImage extends Fichier {
    private String resolution; // ex: 1920x1080
    private String format; // ex: PNG, JPG

    public FichierImage(String nom, long taille, LocalDateTime dateCreation, String chemin,
                        String resolution, String format) {
        super(nom, taille, dateCreation, chemin);
        this.resolution = resolution;
        this.format = format;
    }

    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    @Override
    public String getType() {
        return "Image";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Résolution: %s | Format: %s", resolution, format);
    }
}