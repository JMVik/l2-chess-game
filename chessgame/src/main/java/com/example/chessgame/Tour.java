package com.example.chessgame;

public class Tour extends Piece {

    public Tour(boolean blanc, int x, int y) {
        super(blanc, x, y);
    }

    @Override
    public boolean estDeplacementValide(int startX, int startY, int endX, int endY, Plateau plateau) {
        if (startX != endX && startY != endY) { // la tour ne peut se déplacer que verticalement ou horizontalement
            return false;
        }

        int directionX = (endX - startX) == 0 ? 0 : (endX - startX) / Math.abs(endX - startX);
        int directionY = (endY - startY) == 0 ? 0 : (endY - startY) / Math.abs(endY - startY);

        for (int i = startX + directionX, j = startY + directionY; i != endX || j != endY; i += directionX, j += directionY) {
            if (plateau.getPiece(i, j) != null) { // si une pièce se trouve sur le chemin, la tour ne peut pas avancer
                return false;
            }
        }

        Piece pieceAtEndPos = plateau.getPiece(endX, endY);
        if (pieceAtEndPos == null || pieceAtEndPos.isWhite() != this.isWhite()) { // si la case d'arrivée est vide ou contient une pièce ennemie, le déplacement est valide
            return true;
        }

        return false;
    }

    @Override
    public String getType() {
        return "Tour";
    }

}