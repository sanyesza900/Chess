package View;

import Model.Space;
import Model.Pieces.Piece;

import javax.swing.*;

public class PieceView {
    Piece piece;

    public PieceView(Piece p) {
        piece = p;
    }

    public void renderPiece(JButton[][] graphicalBoard) {
        Space s = piece.getPos();
        graphicalBoard[s.getRow()][s.getCollumn()].setText(piece.getUtf().value());

        /*
        Color white = new Color(240, 217, 181);
        Color black = new Color(181, 136, 99);
        Font PieceFont = new Font("Serif", Font.PLAIN, 88);
        button.setForeground(Color.BLACK);
        button.setFont(PieceFont);

        if (s.getColor() == ColorLocal.WHITE) {
            button.setBackground(white);
        }
        else {
            button.setBackground(black);
        }

        button.setMargin(new Insets(0, 0, 0, 0));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
         */
    }
}