package com.example.chessgame;

public class Fou extends Piece {
    public Fou(boolean isWhite, int x, int y) {
        super(isWhite, x, y);
    }

    @Override
    public boolean estDeplacementValide(int departX, int departY, int arriveeX, int arriveeY, Plateau plateau) {
        if (Math.abs(departX - arriveeX) == Math.abs(departY - arriveeY)) {
            int xDir = (arriveeX - departX > 0) ? 1 : -1;
            int yDir = (arriveeY - departY > 0) ? 1 : -1;
            int x = departX + xDir;
            int y = departY + yDir;
            while (x != arriveeX && y != arriveeY) {
                if (plateau.getPiece(x, y) != null) {
                    return false;
                }
                x += xDir;
                y += yDir;
            }
            return true;
        }
        return false;
    }

    @Override
    public String getType() {
        return "Fou";
    }
}