package Controller;

import Model.Board;
import Model.Space;
import View.BoardView;
import View.SetSpacesToDefault;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BoardController implements ActionListener {
    private final Board board;
    private final BoardView graphicalboard;

    public BoardController(Board b, BoardView gb) {
        board = b;
        graphicalboard = gb;
    }

    public void actionPerformed(ActionEvent e) {
        SetSpacesToDefault toDefault = new SetSpacesToDefault(graphicalboard.getGraphicalBoard());
        toDefault.defaultColor(board);

        Space space = board.returnSpaceById(Integer.parseInt(e.getActionCommand()));
        HightLightSpaceController highlightc = new HightLightSpaceController(space, graphicalboard.getGraphicalBoard());
        highlightc.highLight(board);
    }

    public Board getBoard() {
        return board;
    }

    public BoardView getGraphicalboard() {
        return graphicalboard;
    }
}