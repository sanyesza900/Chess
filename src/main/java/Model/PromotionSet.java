package Model;

import Misctools.ColorLocal;
import Model.Pieces.*;

import java.util.ArrayList;

public class PromotionSet {
    ArrayList<Piece> promotionorder = new ArrayList<>();

    public PromotionSet(ColorLocal c) {
        promotionorder.add(new Rook(c));
        promotionorder.add(new Knight(c));
        promotionorder.add(new Bishop(c));
        promotionorder.add(new Queen(c));
    }

    public ArrayList<Piece> getPromotionorder() {
        return promotionorder;
    }
}