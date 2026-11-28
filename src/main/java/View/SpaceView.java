package View;

import Controller.BoardController;
import Misctools.ColorLocal;
import Model.Board;
import Model.Space;

import javax.swing.*;
import java.awt.*;

public class SpaceView {
    Space space;

    public SpaceView(Space s) {
        space = s;
    }

    public void renderSpace(JButton[][] graphicalBoard) {
        JButton button = new JButton();
        Color white = new Color(240, 217, 181);
        Color black = new Color(181, 136, 99);
        Font pieceFont = new Font("Serif", Font.PLAIN, 88);
        button.setForeground(Color.BLACK);
        button.setFont(pieceFont);

        if (space.getColor() == ColorLocal.WHITE) {
            button.setBackground(white);
        }
        else {
            button.setBackground(black);
        }

        button.setActionCommand(String.valueOf(space.getId()));
        button.setMargin(new Insets(0, 0, 0, 0));
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        graphicalBoard[space.getRow()][space.getCollumn()] = button;
    }
}