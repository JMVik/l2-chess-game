package com.example.chessgame;

public class Plateau {
    private Piece[][] board;

    public Plateau() {
        this.board = new Piece[8][8];
        initialiserPieces();
    }

    private void initialiserPieces() {
        // Pions noirs
        for (int i = 0; i < 8; i++) {
            board[i][1] = new Pion(false, i, 1);
        }
        // Pions blancs
        for (int i = 0; i < 8; i++) {
            board[i][6] = new Pion(true, i, 6);
        }
        // Tours noires
        board[0][0] = new Tour(false, 0, 0);
        board[7][0] = new Tour(false, 7, 0);
        // Tours blanches
        board[0][7] = new Tour(true, 0, 7);
        board[7][7] = new Tour(true, 7, 7);
        // Cavaliers noirs
        board[1][0] = new Cavalier(false, 1, 0);
        board[6][0] = new Cavalier(false, 6, 0);
        // Cavaliers blancs
        board[1][7] = new Cavalier(true, 1, 7);
        board[6][7] = new Cavalier(true, 6, 7);
        // Fous noirs
        board[2][0] = new Fou(false, 2, 0);
        board[5][0] = new Fou(false, 5, 0);
        // Fous blancs
        board[2][7] = new Fou(true, 2, 7);
        board[5][7] = new Fou(true, 5, 7);
        // Reine noire
        board[3][0] = new Reine(false, 3, 0);
        // Reine blanche
        board[3][7] = new Reine(true, 3, 7);
        // Roi noir
        board[4][0] = new Roi(false, 4, 0);
        // Roi blanc
        board[4][7] = new Roi(true, 4, 7);
    }

    public Piece getPiece(int x, int y) {
        if (x < 0 || x > 7 || y < 0 || y > 7) {
            return null;
        }
        return board[x][y];
    }

    public boolean estCaseValide(int x, int y) {
        if (x < 0 || x >= 8 || y < 0 || y >= 8) {
            return false;
        }
        return true;
    }

    public boolean deplacerPiece(int startX, int startY, int endX, int endY) {
        if (startX < 0 || startX > 7 || startY < 0 || startY > 7 || endX < 0 || endX > 7 || endY < 0 || endY > 7) {
            return false;
        }

        Piece piece = board[startX][startY];
        if (piece == null) {
            return false;
        }
        if (piece.estDeplacementValide(startX, startY, endX, endY, this)) {
            board[startX][startY] = null;
            board[endX][endY] = piece;
            piece.setPosition(endX, endY);
            return true;
        }
        return false;
    }

    public boolean enEchec(boolean couleurRoi) {
        int xRoi = -1;
        int yRoi = -1;

        // Trouver la position du roi de la couleur spécifiée
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece piece = board[i][j];
                if (piece instanceof Roi && piece.isWhite() == couleurRoi) {
                    xRoi = i;
                    yRoi = j;
                }
            }
        }

        if (xRoi == -1 || yRoi == -1) {
            return false;
        }

        // Vérifier si une pièce de l'adversaire peut prendre le roi
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece piece = board[i][j];
                if (piece != null && piece.isWhite() != couleurRoi && piece.estDeplacementValide(i, j, xRoi, yRoi, this)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean enEchecEtMat(boolean couleurRoi) {
        // Trouver la position du roi de la couleur spécifiée
        int xRoi = -1;
        int yRoi = -1;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece piece = board[i][j];
                if (piece instanceof Roi && piece.isWhite() == couleurRoi) {
                    xRoi = i;
                    yRoi = j;
                }
            }
        }
        if (xRoi == -1 || yRoi == -1) {
            return false; // si le roi n'est pas présent sur le plateau, il ne peut pas être en échec et mat
        }

        // Vérifier si le roi est en échec
        if (!enEchec(couleurRoi)) {
            return false; // si le roi n'est pas en échec, il ne peut pas être en échec et mat
        }

        // Vérifier si le roi peut échapper à l'échec
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) {
                    continue; // ignorer la position actuelle du roi
                }
                int xDest = xRoi + i;
                int yDest = yRoi + j;
                if (estCaseValide(xDest, yDest) && deplacerPiece(xRoi, yRoi, xDest, yDest)) {
                    boolean roiEchappe = !enEchec(couleurRoi);
                    deplacerPiece(xDest, yDest, xRoi, yRoi); // annuler le déplacement du roi
                    if (roiEchappe) {
                        return false; // si le roi peut échapper à l'échec, il n'est pas en échec et mat
                    }
                }
            }
        }

        // Vérifier si une pièce peut capturer la pièce qui met le roi en échec
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Piece piece = board[i][j];
                if (piece != null && piece.isWhite() == couleurRoi) {
                    for (int k = 0; k < 8; k++) {
                        for (int l = 0; l < 8; l++) {
                            if (piece.estDeplacementValide(i, j, k, l, this) && deplacerPiece(i, j, k, l)) {
                                boolean roiEchappe = !enEchec(couleurRoi);
                                deplacerPiece(k, l, i, j); // annuler le déplacement de la pièce
                                if (roiEchappe) {
                                    return false; // si la pièce peut être capturée, le roi n'est pas en échec et mat
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}