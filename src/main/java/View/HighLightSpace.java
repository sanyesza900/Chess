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

        public void highLightMoveAndAttackSpaces(JButton[][] graphicalBoard) {
            Space cs = piece.getPos();
            Set pieceset;

            if (piece.getColor() == ColorLocal.WHITE) {
                pieceset = board.getSetWhite();
            }
            else {
                pieceset = board.getSetBlack();
            }
            King king = new King(ColorLocal.WHITE);
            for (Piece p : pieceset.Backrow) {
                if (p.getClass() == King.class) {
                    king = (King) p;
                }
            }

            ArrayList<Space> moveList;
            ArrayList<Space> attackList;
            CheckAndMate checkAndMate = new CheckAndMate(king, board);
            if (piece.getClass() != King.class) {
                moveList = piece.canMoveTo(board.getBoard());
                attackList = piece.attackList(moveList);
            }
            else {
                moveList = king.checkforkingmove(board);
                attackList = king.attackList(moveList);
            }

            ArrayList<Space> checkedmovelist = new ArrayList<>();
            ArrayList<Space> checkedattacklist = new ArrayList<>();
            if (checkAndMate.check()) {
                checkAndMate.checkforcheckintercept();
                ArrayList<Space> cam = checkAndMate.getChecklineofsight();
                for (Space s : moveList) {
                    if (!cam.contains(s)) {
                        s.printSpace();
                        checkedmovelist.add(s);
                    }
                }
                for (Space s : attackList) {
                    if (!cam.contains(s)) {
                        s.printSpace();
                        checkedattacklist.add(s);
                    }
                }

                moveList.removeAll(checkedmovelist);
                attackList.removeAll(checkedattacklist);
            }


            if (!moveList.isEmpty()) {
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

            if (attackList != null) {
                for (Space s : attackList) {
                    graphicalBoard[s.getRow()][s.getCollumn()].setBackground(new Color(250, 105, 105));
                }
            }
        }


    }
