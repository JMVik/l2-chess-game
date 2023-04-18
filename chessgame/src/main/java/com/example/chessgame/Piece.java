package com.example.chessgame;

public abstract class Piece {
    private boolean isWhite;
    private int x;
    private int y;

    public Piece(boolean isWhite, int x, int y) {
        this.isWhite = isWhite;
        this.x = x;
        this.y = y;
    }

    public boolean isWhite() {
        return isWhite;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public abstract boolean estDeplacementValide(int departX, int departY, int arriveeX, int arriveeY, Plateau plateau);

    public abstract String getType();
}