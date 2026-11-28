package Controller;

import Model.Board;

import javax.swing.*;

public class AddControllerToButtonAction {
    BoardController boardc;

    public AddControllerToButtonAction(BoardController bc) {
        boardc = bc;
    }

    public void addAction(JButton[][] graphicalboard) {
        Board board = boardc.getBoard();

        for (int row = 0; row < 8; row++) {
            for (int collumn = 0; collumn < 8; collumn++) {
                int currentId = 1 + collumn + 8 * row;
                graphicalboard[row][collumn].addActionListener(boardc);
            }
        }
    }
}