package com.example.chessgame;

public class Joueur {

    private String nom;
    private boolean couleur;

    public Joueur(String nom, boolean couleur) {
        this.nom = nom;
        this.couleur = couleur;
    }

    public String getNom() {
        return nom;
    }

    public boolean isWhite() {
        return couleur;
    }

}