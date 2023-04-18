package com.example.chessgame;

public class Pion extends Piece {

    private boolean premierCoup;

    public Pion(boolean blanc, int x, int y) {
        super(blanc, x, y);
        this.premierCoup = true;
    }

    @Override
    public boolean estDeplacementValide(int startX, int startY, int endX, int endY, Plateau plateau) {
        int distanceY = endY - startY;
        int distanceX = Math.abs(endX - startX);

        if (this.isWhite() && distanceY > 0) { // Les pions blancs ne peuvent aller que vers le haut
            return false;
        } else if (!this.isWhite() && distanceY < 0) { // Les pions noirs ne peuvent aller que vers le bas
            return false;
        } else if (distanceY == 0) { // Le pion ne peut pas se déplacer horizontalement
            return false;
        } else if (distanceX > 1) { // Le pion ne peut avancer qu'une case horizontalement
            return false;
        } else if (distanceX == 1 && plateau.getPiece(endX, endY) == null) { // Si le pion mange une pièce, il doit se déplacer en diagonale
            return false;
        } else if (distanceY == 1 && distanceX == 0 && plateau.getPiece(endX, endY) != null) { // Si le pion avance d'une case et qu'il y a une pièce, il ne peut pas avancer
            return false;
        } else if (premierCoup && distanceY != 2 && distanceY != 1) { // Le pion peut avancer de deux cases uniquement au premier coup
            return false;
        } else if (!premierCoup && distanceY != 1) { // Le pion ne peut avancer que d'une case après le premier coup
            return false;
        } else if (distanceX == 1 && distanceY == 1) { // Le pion peut seulement manger une pièce en diagonale
            Piece pieceAtEndPos = plateau.getPiece(endX, endY);
            if (pieceAtEndPos == null || pieceAtEndPos.isWhite() == this.isWhite()) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String getType() {
        return "Pion";
    }

    public boolean isPremierCoup() {
        return premierCoup;
    }

    public void setPremierCoup(boolean premierCoup) {
        this.premierCoup = premierCoup;
    }

}