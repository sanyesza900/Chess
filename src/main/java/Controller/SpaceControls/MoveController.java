package Controller.SpaceControls;

import Misctools.ColorLocal;
import Model.Board;
import Model.Pieces.King;
import Model.Pieces.Pawn;
import Model.Pieces.Piece;
import Model.Pieces.Rook;
import Model.Set;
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

    public boolean pieceMove(Space moveto, Board board, CheckController checkController) {
        if (piece.getClass() == King.class && castling(moveto, board, checkController)) {
            return true;
        }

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

    public boolean castling(Space moveTo, Board board, CheckController checkController) {
        if (!checkController.getLegalCastleSpaces().contains(moveTo)) {
            return false;
        }

        Space oldKingSpace = piece.getPos();
        boolean isShortCastle = moveTo.getId() > oldKingSpace.getId();

        int rookOldId = isShortCastle ? moveTo.getId() + 1 : moveTo.getId() - 2;
        int rookNewId = isShortCastle ? moveTo.getId() - 1 : moveTo.getId() + 1;

        Piece rook = board.findPieceBySpaceId(rookOldId);
        if (rook == null || rook.getClass() != Rook.class) {
            return false;
        }

        Space oldRookSpace = rook.getPos();
        Space newRookSpace = board.returnSpaceById(rookNewId);

        graphicalboard[oldKingSpace.getRow()][oldKingSpace.getCollumn()].setText("");
        oldKingSpace.setIsOccupied();
        oldKingSpace.setOccupiedPieceColor(null);
        piece.setPos(moveTo);
        moveTo.setIsOccupied();
        moveTo.setOccupiedPieceColor(piece.getColor());
        new PieceView(piece).renderPiece(graphicalboard);
        piece.setHasmovedTrue();

        graphicalboard[oldRookSpace.getRow()][oldRookSpace.getCollumn()].setText("");
        oldRookSpace.setIsOccupied();
        oldRookSpace.setOccupiedPieceColor(null);
        rook.setPos(newRookSpace);
        newRookSpace.setIsOccupied();
        newRookSpace.setOccupiedPieceColor(rook.getColor());
        new PieceView(rook).renderPiece(graphicalboard);
        rook.setHasmovedTrue();

        return true;
    }


}