package View;

import Model.Board;
import Model.CheckMate.CheckAndMate;
import Model.Pieces.King;
import Model.Pieces.Piece;
import Model.Space;

import javax.swing.*;
import java.awt.*;

public class CheckView {
    Board board;
    King king;

    public CheckView (King k, Board b) {
        board = b;
        king = k;
    }

    public void HighLightCheck(JButton[][] graphicalboard, CheckAndMate checkAndMate) {
        if (checkAndMate.check()) {
            Space kingspace = king.getPos();
            graphicalboard[kingspace.getRow()][kingspace.getCollumn()].setBackground(new Color(255, 80, 80));
            for (Piece p : checkAndMate.getPiecesgivingcheck()) {
                Space piecespace = p.getPos();
                graphicalboard[piecespace.getRow()][piecespace.getCollumn()].setBackground(new Color(180, 105, 105));
            }
        }

    }
}