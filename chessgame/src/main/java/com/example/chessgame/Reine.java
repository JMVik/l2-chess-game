package com.example.chessgame;

public class Reine extends Piece {

    public Reine(boolean isWhite, int x, int y) {
        super(isWhite, x, y);
    }

    @Override
    public boolean estDeplacementValide(int departX, int departY, int arriveeX, int arriveeY, Plateau plateau) {
        return new Fou(isWhite(), departX, departY).estDeplacementValide(departX, departY, arriveeX, arriveeY, plateau) ||
                new Tour(isWhite(), departX, departY).estDeplacementValide(departX, departY, arriveeX, arriveeY, plateau);
    }

    @Override
    public String getType() {
        return "Reine";
    }
}