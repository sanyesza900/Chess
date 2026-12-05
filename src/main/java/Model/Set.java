package Model;

import Misctools.ColorLocal;
import Model.Pieces.*;

import java.util.ArrayList;
import java.util.List;

public class Set {
    ColorLocal color;
    public List<Piece> Backrow = new ArrayList<>();
    public List<Piece> Frontrow = new ArrayList<>();

    //Creates a full set with the given color
    public Set(ColorLocal color) {
        for (int i = 0; i < 8; i++) {
            Frontrow.add(new Pawn(color));
        }
        Backrow.add(new Rook(color));
        Backrow.add(new Knight(color));
        Backrow.add(new Bishop(color));
        Backrow.add(new Queen(color));
        Backrow.add(new King(color));
        Backrow.add(new Bishop(color));
        Backrow.add(new Knight(color));
        Backrow.add(new Rook(color));

        this.color = color;
    }

    public void removePiece(Piece p) {
        if (p.getClass() == Pawn.class) {
            Frontrow.remove(p);
        }
        else {
            Backrow.remove(p);
        }
    }

    public void addPiece(Piece p) {
        if (p.getClass() == Pawn.class) {
            Frontrow.add(p);
        }
        else {
            Backrow.add(p);
        }
    }

    //Testing
    public void printSetWithSpaces() {
        System.out.println();
        if (color == ColorLocal.WHITE) {
            System.out.printf("White pieces position");
        }
        else {
            System.out.printf("Black Pieces position");
        }

        System.out.println();
        for (Piece pa : Frontrow) {
            pa.getPos().printSpace();
        }
        System.out.println();
        for (Piece p : Backrow) {
            p.getPos().printSpace();
        }
    }

    public ColorLocal getColor() {
        return color;
    }
}
