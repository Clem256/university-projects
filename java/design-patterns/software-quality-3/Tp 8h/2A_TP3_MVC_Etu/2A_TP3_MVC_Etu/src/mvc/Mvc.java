package mvc;

import packModele.Promotion;
import packVue.MainWindow;

public class Mvc {

    public static void main(String[] args) {
        Promotion promotion = new Promotion();
        promotion.loadFileCSV();

        MainWindow fen = new MainWindow(promotion);
        fen.setVisible(true);
    }

}
