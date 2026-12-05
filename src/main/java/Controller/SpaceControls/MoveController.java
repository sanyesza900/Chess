package Controller.SpaceControls;

import Model.Board;
import Model.Pieces.Pawn;
import Model.Pieces.Piece;
import Model.Space;
import View.PieceView;

import javax.swing.*;
import java.util.ArrayList;

public class MoveController {
    private JButton[][] graphicalboard;
    private Piece piece;

    public MoveController(JButton[][] gp, Piece p) {
        graphicalboard = gp;
        piece = p;
    }

    public boolean pieceMove(Space moveto, Board board) {
        Space s = piece.getPos();
        ArrayList<Space> movelist = piece.canMoveTo(board.getBoard());
        ArrayList<Space> attacklist = piece.attackList(movelist);
        if (movelist.contains(moveto)) {
            graphicalboard[s.getRow()][s.getCollumn()].setText("");
            piece.setPos(moveto);
            moveto.setIsOccupied();
            moveto.setOccupiedPieceColor(piece.getColor());
            s.setIsOccupied();
            s.setOccupiedPieceColor(null);
            PieceView pv = new PieceView(piece);
            pv.renderPiece(graphicalboard);
            piece.setHasmovedTrue();
            return true;
        }

        else if (attacklist.contains(moveto)) {
            AttackController ac = new AttackController(attacklist, piece);
            ac.attack(moveto, graphicalboard, board);
            return true;
        }

        return false;
    }
}