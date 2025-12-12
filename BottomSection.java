package application;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

import java.time.LocalDate;

public class BottomSection {

    public static HBox getBottomBox() {
        HBox box = new HBox();
        box.setPadding(new Insets(10));

        Label date = new Label("Today's Date: " + LocalDate.now());

        box.getChildren().add(date);
        return box;
    }
}
