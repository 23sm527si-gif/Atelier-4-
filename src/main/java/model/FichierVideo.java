package model;

import java.time.LocalDateTime;

public class FichierVideo extends Fichier {
    private double duree; // en secondes
    private String resolution; // ex: 1920x1080
    private String codec; // ex: h264, hevc

    public FichierVideo(String nom, long taille, LocalDateTime dateCreation, String chemin,
                        double duree, String resolution, String codec) {
        super(nom, taille, dateCreation, chemin);
        this.duree = duree;
        this.resolution = resolution;
        this.codec = codec;
    }

    public double getDuree() { return duree; }
    public void setDuree(double duree) { this.duree = duree; }

    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }

    public String getCodec() { return codec; }
    public void setCodec(String codec) { this.codec = codec; }

    @Override
    public String getType() {
        return "Vidéo";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Durée: %.2f s | Résolution: %s | Codec: %s", duree, resolution, codec);
    }
}