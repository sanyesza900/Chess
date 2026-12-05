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
import java.util.ArrayList;

public class CheckController {
    private Board board;
    CheckAndMate checkAndMate;
    King currentking;

    public CheckController(Board b, ColorLocal color) {
        board = b;
        Set currentset = (color == ColorLocal.BLACK)
                ? board.getSetBlack()
                : board.getSetWhite();

        currentking = new King(color);
        for (Piece p : currentset.Backrow) {
            if (p.getClass() == King.class) {
                currentking = (King) p;
            }
        }

        checkAndMate = new CheckAndMate(currentking, board);
    }

    public void checkcontroll(JButton[][] graphicalboard) {
        if (checkAndMate.check()) {
            CheckView checkView = new CheckView(currentking, board);
            checkView.HighLightCheck(graphicalboard, checkAndMate);
        }
    }

    public ArrayList<Space> getLegalCastleSpaces() {
        return checkAndMate.getLegalCastleSpaces();
    }

    public boolean ifcheckedmovecancelcheck(Piece piece, Space moveTo) {
        return checkAndMate.isMoveLegal(piece, moveTo);
    }

    public boolean mated() {
        return checkAndMate.mate();
    }

    public boolean stalemated() {
        return checkAndMate.stalemate();
    }
}