package View;

import Model.Board;
import Model.Space;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class BoardView extends JFrame {
    private JButton[][] graphicalBoard = new JButton[8][8];

    public void CreateGraphicalBoard(Board board) {
        HashMap<Integer, Space> gameboard = board.getBoard();

        setTitle("Chess board");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 800);
        setLocationRelativeTo(null);

        JPanel graphicalBoardPanel = new JPanel(new GridLayout(8, 8));
        for (int row = 0; row < 8; row++) {
            for (int collumn = 0; collumn < 8; collumn++) {
                int currentId = 1 + collumn + 8 * row;

                Space s = gameboard.get(currentId);
                SpaceView sv = new SpaceView(s);
                sv.renderSpace(graphicalBoard);

                PieceView pv = new PieceView(board.findPieceBySpaceId(currentId));
                switch (row + 1) {
                    case 1, 2, 7, 8 -> pv.renderPiece(graphicalBoard);
                }
                graphicalBoardPanel.add(graphicalBoard[s.getRow()][s.getCollumn()]);
            }

        }

        add(graphicalBoardPanel);
        setVisible(true);
    }

    public JButton[][] getGraphicalBoard() {
        return graphicalBoard;
    }

}