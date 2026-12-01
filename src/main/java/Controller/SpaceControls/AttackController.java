package Controller.SpaceControls;

import Misctools.ColorLocal;
import Model.Board;
import Model.Pieces.Pawn;
import Model.Pieces.Piece;
import Model.Space;
import View.PieceView;

import javax.swing.*;
import java.util.ArrayList;

public class AttackController {
    ArrayList<Space> attacklist;
    Piece piece;

    public AttackController(ArrayList<Space> al, Piece p) {
        attacklist = al;
        piece = p;
    }

    public void attack(Space attackThis ,JButton[][] graphicalboard, Board board) {
        Space s = piece.getPos();
        Piece enemypiece = board.findPieceBySpaceId(attackThis.getId());
        if (piece.getColor() == ColorLocal.WHITE) {
            if (enemypiece.getClass() == Pawn.class) {
                board.getSetBlack().Frontrow.remove(enemypiece);
            }
            else {
                board.getSetBlack().Backrow.remove(enemypiece);
            }
        }
        else {
            if (enemypiece.getClass() == Pawn.class) {
                board.getSetWhite().Frontrow.remove(enemypiece);
            }
            else {
                board.getSetWhite().Backrow.remove(enemypiece);
            }
        }

        graphicalboard[s.getRow()][s.getCollumn()].setText("");
        piece.setPos(attackThis);
        attackThis.setOccupiedPieceColor(piece.getColor());
        s.setIsOccupied();
        s.setOccupiedPieceColor(null);
        PieceView pv = new PieceView(piece);
        pv.renderPiece(graphicalboard);
        piece.setHasmovedTrue();
    }
}