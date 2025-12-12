package application;

import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class TopSection {

    public static HBox getTopBox() {
        HBox box = new HBox();
        box.setPadding(new Insets(10));

        Image img = new Image(TopSection.class.getResourceAsStream("/images/book.jpg"));
        ImageView view = new ImageView(img);

        view.setFitWidth(100);
        view.setPreserveRatio(true);

        box.getChildren().add(view);
        return box;
    }
}
