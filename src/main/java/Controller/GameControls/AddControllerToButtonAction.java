package Controller.GameControls;

import javax.swing.*;

public class AddControllerToButtonAction {
    BoardController boardc;

    public AddControllerToButtonAction(BoardController bc) {
        boardc = bc;
    }

    public void addAction(JButton[][] graphicalboard) {
        for (int row = 0; row < 8; row++) {
            for (int collumn = 0; collumn < 8; collumn++) {
                graphicalboard[row][collumn].addActionListener(boardc);
            }
        }
    }
}