package model;

import java.time.LocalDateTime;

public class FichierAudio extends Fichier {
    private double duree; // en secondes
    private String codec; // ex: mp3, aac

    public FichierAudio(String nom, long taille, LocalDateTime dateCreation, String chemin,
                        double duree, String codec) {
        super(nom, taille, dateCreation, chemin);
        this.duree = duree;
        this.codec = codec;
    }

    public double getDuree() { return duree; }
    public void setDuree(double duree) { this.duree = duree; }

    public String getCodec() { return codec; }
    public void setCodec(String codec) { this.codec = codec; }

    @Override
    public String getType() {
        return "Audio";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Durée: %.2f s | Codec: %s", duree, codec);
    }
}