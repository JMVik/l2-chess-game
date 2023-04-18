package com.example.chessgame;

public class Cavalier extends Piece {

    public Cavalier(boolean blanc, int x, int y) {
        super(blanc, x, y);
    }

    @Override
    public boolean estDeplacementValide(int startX, int startY, int endX, int endY, Plateau plateau) {
        int deltaX = Math.abs(endX - startX);
        int deltaY = Math.abs(endY - startY);
        return (deltaX == 2 && deltaY == 1) || (deltaX == 1 && deltaY == 2);
    }

    @Override
    public String getType() {
        return "Cavalier";
    }
}