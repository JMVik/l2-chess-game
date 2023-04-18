package com.example.chessgame;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class ChessGame extends Application {

    private Group root;
    private Scene scene;
    private Canvas canvas;
    private GraphicsContext gc;

    private Plateau plateau;
    private Joueur joueur1;
    private Joueur joueur2;
    private Joueur joueurCourant;

    private int startX = -1;
    private int startY = -1;
    private int endX = -1;
    private int endY = -1;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        plateau = new Plateau();
        joueur1 = new Joueur("Joueur 1", true);
        joueur2 = new Joueur("Joueur 2", false);
        joueurCourant = joueur1;

        root = new Group();
        scene = new Scene(root, 600, 600);
        canvas = new Canvas(600, 600);
        gc = canvas.getGraphicsContext2D();

        dessinerPlateau(gc);

        canvas.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                int mouseX = (int) event.getX();
                int mouseY = (int) event.getY();
                int cellSize = 75;

                if (joueurCourant.isWhite() == joueur1.isWhite()) {
                    // Le tour du joueur 1
                    if (startX == -1 && startY == -1) {
                        startX = mouseX / cellSize;
                        startY = mouseY / cellSize;
                        if (plateau.getPiece(startX, startY) == null || !plateau.getPiece(startX, startY).isWhite()) {
                            // Le joueur ne peut déplacer qu'une pièce blanche
                            startX = -1;
                            startY = -1;
                        }
                    } else {
                        endX = mouseX / cellSize;
                        endY = mouseY / cellSize;
                        if (deplacerPiece(startX, startY, endX, endY)) {
                            dessinerPlateau(gc);
                            if (plateau.enEchec(joueurCourant.isWhite())) {
                                System.out.println("Attention, votre roi est en échec !");
                            }
                            if (plateau.enEchecEtMat(!joueurCourant.isWhite())) {
                                System.out.println("Bravo " + joueurCourant.getNom() + ", vous avez gagné !");
                                System.exit(0);
                            }
                            joueurCourant = joueur2;
                        }
                        startX = -1;
                        startY = -1;
                        endX = -1;
                        endY = -1;
                    }
                } else {
                    // Le tour du joueur 2
                    if (startX == -1 && startY == -1) {
                        startX = mouseX / cellSize;
                        startY = mouseY / cellSize;
                        if (plateau.getPiece(startX, startY) == null || plateau.getPiece(startX, startY).isWhite()) {
                            // Le joueur ne peut déplacer qu'une pièce noire
                            startX = -1;
                            startY = -1;
                        }
                    } else {
                        endX = mouseX / cellSize;
                        endY = mouseY / cellSize;
                        if (deplacerPiece(startX, startY, endX, endY)) {
                            dessinerPlateau(gc);
                            if (plateau.estEchec(joueurCourant.isWhite())) {
                                System.out.println("Attention, votre roi est en échec !");
                            }
                            if (plateau.estEchecEtMat(!joueurCourant.isWhite())) {
                                System.out.println("Bravo " + joueurCourant.getNom() + ", vous avez gagné !");
                                System.exit(0);
                            }
                            joueurCourant = joueur1;
                        }
                        startX = -1;
                        startY = -1;
                        endX = -1;
                        endY = -1;
                    }
                }
            }
        });

        root.getChildren().add(canvas);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void dessinerPlateau(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, 600, 600);

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if ((i + j) % 2 == 0) {
                    gc.setFill(Color.BURLYWOOD);
                } else {
                    gc.setFill(Color.SADDLEBROWN);
                }

                if (i == startX && j == startY) {
                    gc.setFill(Color.YELLOW);
                }

                gc.fillRect(i * 75, j * 75, 75, 75);

                Piece piece = plateau.getPiece(i, j);
                if (piece != null) {
                    String pieceName = piece.getClass().getSimpleName();
                    String pieceColor = (piece.isWhite()) ? "white" : "black";
                    Image pieceImage = new Image(getClass().getResourceAsStream("/image/black_pion.png")); // Image pieceImage = new Image(getClass().getResourceAsStream("/image/" + pieceColor + "_" + pieceName + ".png"));
                    if (pieceImage.isError()) {
                        throw new RuntimeException("Failed to load piece image: /image/black_pion.png");
                    }
                    gc.drawImage(pieceImage, i * 75, j * 75, 75, 75);
                }
            }
        }
    }

    private void deplacerPiece(int startX, int startY, int endX, int endY) {
        Piece piece = plateau.getPiece(startX, startY);
        if (piece != null && piece.isWhite() == joueurCourant.isWhite()) {
            if (plateau.deplacerPiece(startX, startY, endX, endY)) {
                System.out.println("Déplacement valide !");
            } else {
                System.out.println("Déplacement invalide !");
            }
        } else {
            System.out.println("Aucune pièce à cet emplacement !");
        }
    }
}
