package View;

import Misctools.ColorLocal;
import Model.Space;
import Model.Board;
import Model.Pieces.Piece;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class HighLightSpace {
    Board board;
    Piece piece;

    public HighLightSpace(Piece p, Board b) {
        board = b;
        piece = p;
    }

    public void highLightMoveAndAttackSpaces(JButton[][] graphicalBoard) {
        Space cs = piece.getPos();
        graphicalBoard[cs.getRow()][cs.getCollumn()].setBackground(new Color(244, 241, 147));

        ArrayList<Space> moveList = piece.canMoveTo(board.getBoard());
        ArrayList<Space> attackList = piece.attackList(moveList);

        for (Space s : moveList) {
            if (s.getColor() == ColorLocal.WHITE) {
                graphicalBoard[s.getRow()][s.getCollumn()].setBackground(new Color(144, 238, 144));
            }
            else {
                graphicalBoard[s.getRow()][s.getCollumn()].setBackground(new Color(70, 200, 120));
            }
        }

        if (attackList != null) {
            for (Space s : attackList) {
                graphicalBoard[s.getRow()][s.getCollumn()].setBackground(new Color(250, 105, 105));
            }
        }
    }


}
