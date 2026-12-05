    package View;

    import Misctools.ColorLocal;
    import Model.CheckMate.CheckAndMate;
    import Model.Pieces.King;
    import Model.Set;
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

        public void highLightMoveAndAttackSpaces(JButton[][] graphicalBoard, ArrayList<Space> moveList, ArrayList<Space> attackList) {
            Space cs = piece.getPos();


            if (!moveList.isEmpty() || !attackList.isEmpty()) {
                graphicalBoard[cs.getRow()][cs.getCollumn()].setBackground(new Color(244, 241, 147));
            }

            for (Space s : moveList) {
                if (s.getColor() == ColorLocal.WHITE) {
                    graphicalBoard[s.getRow()][s.getCollumn()].setBackground(new Color(144, 238, 144));
                }
                else {
                    graphicalBoard[s.getRow()][s.getCollumn()].setBackground(new Color(70, 200, 120));
                }
            }

            for (Space s : attackList) {
                graphicalBoard[s.getRow()][s.getCollumn()].setBackground(new Color(250, 105, 105));
            }
        }
    }
