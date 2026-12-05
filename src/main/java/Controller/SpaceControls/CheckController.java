package Controller.SpaceControls;

import Misctools.ColorLocal;
import Model.Board;
import Model.CheckMate.CheckAndMate;
import Model.Pieces.King;
import Model.Pieces.Piece;
import Model.Set;
import Model.Space;
import View.CheckView;

import javax.swing.*;

public class CheckController {
    private Board board;
    CheckAndMate checkAndMate;
    King currentking;

    public CheckController(Board b, ColorLocal color) {
        board = b;
        Set currentset;
        if (color == ColorLocal.BLACK) {
            currentset = board.getSetBlack();
        }
        else {
            currentset = board.getSetWhite();
        }

        currentking = new King(color);
        for (Piece p : currentset.Backrow) {
            if (p.getClass() == King.class) {
                currentking = (King) p;
            }
        }

        checkAndMate = new CheckAndMate(currentking, board);
    }

    public boolean checkcontroll(JButton[][] graphicalboard) {
        if (checkAndMate.check()) {
            CheckView checkView = new CheckView(currentking, board);
            checkView.HighLightCheck(graphicalboard, checkAndMate);
            return true;
        }
        else {
            return false;
        }
    }

    public boolean ifcheckedmovecancelcheck(Piece piece, Space moveTo) {
        Space oldspace = piece.getPos();
        Piece oldpiece;
        if (moveTo.getIsOccupied()) {
            oldpiece = board.findPieceBySpaceId(moveTo.getId());
            board.removePieceFromSet(oldpiece);
            oldspace.setIsOccupied();
            piece.setPos(moveTo);
            moveTo.setOccupiedPieceColor(piece.getColor());

            if (checkAndMate.check()) {
                oldspace.setIsOccupied();
                piece.setPos(oldspace);
                board.addPieceToSet(oldpiece);
                moveTo.setOccupiedPieceColor(oldpiece.getColor());
                return false;
            }
            else {
                oldspace.setIsOccupied();
                piece.setPos(oldspace);
                board.addPieceToSet(oldpiece);
                moveTo.setOccupiedPieceColor(oldpiece.getColor());
                return true;
            }
        }

        else {
            piece.setPos(moveTo);
            oldspace.setIsOccupied();
            moveTo.setIsOccupied();

            if (checkAndMate.check()) {
                oldspace.setIsOccupied();
                moveTo.setIsOccupied();
                piece.setPos(oldspace);
                return false;
            } else {
                oldspace.setIsOccupied();
                moveTo.setIsOccupied();
                piece.setPos(oldspace);
                return true;
            }
        }
    }

    public boolean mated() {
        return checkAndMate.mate();
    }
}