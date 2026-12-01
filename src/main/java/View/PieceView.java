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
    }
}