package com.example.chessgame;

public class Roi extends Piece {
    public Roi(boolean isWhite, int x, int y) {
        super(isWhite, x, y);
    }

    @Override
    public boolean estDeplacementValide(int departX, int departY, int arriveeX, int arriveeY, Plateau plateau) {
        // le roi peut se déplacer d'une case dans toutes les directions
        int dx = Math.abs(departX - arriveeX);
        int dy = Math.abs(departY - arriveeY);
        return (dx <= 1 && dy <= 1);
    }

    @Override
    public String getType() {
        return "Roi";
    }
}