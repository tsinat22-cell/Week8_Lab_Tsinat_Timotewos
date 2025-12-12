package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        root.setTop(TopSection.getTopBox());
        root.setBottom(BottomSection.getBottomBox());
        root.setCenter(CenterForm.getForm());

        Scene scene = new Scene(root, 600, 500);

        stage.setTitle("Employment Application");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
