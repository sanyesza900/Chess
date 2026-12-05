import Controller.GameControls.AddControllerToButtonAction;
import Controller.GameControls.BoardController;
import Model.Board;
import View.BoardView;

public class Main {
    public void main() {
        //Grafika teszt
        Board board = new Board();
        BoardView boardView = new BoardView();
        boardView.CreateGraphicalBoard(board);

        BoardController boardcontroller = new BoardController(board, boardView);
        AddControllerToButtonAction addcontroll = new AddControllerToButtonAction(boardcontroller);
        addcontroll.addAction(boardView.getGraphicalBoard());

        //Table test
        /*
        Board t1 = new Board();
        HashMap<Integer, Space> board = t1.getBoard();
        t1.printBoard();
        System.out.println();
        */

        /*
        System.out.println();
        Piece king = t1.getSetWhite().Backrow.get(4);
        ArrayList<Space> movelist = king.canMoveTo(board);
        for (Space i : movelist) {
            System.out.println(i.getName());
        }
        */


        /*
        //Piece test
        Piece knight = new Knight(ColorLocal.WHITE);
        knight.setPos(board.get(20));
        knight.getPos().printSpace();
        //pawn.setHasmoved();
        System.out.println();
        ArrayList<Space> movelist = knight.canMoveTo(board);
        ArrayList<Space> attacklist = knight.attackList(movelist);
        System.out.println("Move list:");
        for (Space i : movelist) {
           System.out.println(i.getId());
        }

        System.out.println("Attack list:");
        for (Space i : attacklist) {
            System.out.println(i.getId());
        }
        */

    }
}