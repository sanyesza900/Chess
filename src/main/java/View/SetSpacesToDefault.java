package View;

import Misctools.ColorLocal;
import Model.Space;
import Model.Board;

import javax.swing.*;
import java.awt.*;

public class SetSpacesToDefault {
    JButton[][] graphicalBoard;

    public SetSpacesToDefault(JButton[][] g) {
        graphicalBoard = g;
    }

    //Tábla eredeti színére való visszaállitása
    public void defaultColor(Board board) {
        Color white = new Color(240, 217, 181);
        Color black = new Color(181, 136, 99);

        for (int row = 0; row < 8; row++) {
            for (int collumn = 0; collumn < 8; collumn++) {
                int currentId = 1 + collumn + 8 * row;
                Space s = board.getBoard().get(currentId);

                if (s.getColor() == ColorLocal.BLACK) {
                    graphicalBoard[row][collumn].setBackground(black);
                } else {
                    graphicalBoard[row][collumn].setBackground(white);
                }
            }
        }
    }


}
