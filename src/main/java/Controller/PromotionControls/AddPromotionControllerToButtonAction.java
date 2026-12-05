package Controller.PromotionControls;

import javax.swing.*;

public class AddPromotionControllerToButtonAction {
    PromotionViewController promotioncontroller;

    public AddPromotionControllerToButtonAction(PromotionViewController pc) {
        promotioncontroller = pc;
    }

    public void addAction(JButton[] promotionview) {
        for (JButton b : promotionview) {
            b.addActionListener(promotioncontroller);
        }
    }

}