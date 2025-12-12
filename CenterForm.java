package application;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class CenterForm {

    public static GridPane getForm() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        TextField fName = new TextField();
        TextField lName = new TextField();
        TextField email = new TextField();
        TextField phone = new TextField();
        TextField salary = new TextField();

        Button sendBtn = new Button("Send Application");
        sendBtn.setOnAction(e -> System.out.println("Application Sent"));

        grid.add(new Label("First Name:"), 0, 0);
        grid.add(fName, 1, 0);

        grid.add(new Label("Last Name:"), 0, 1);
        grid.add(lName, 1, 1);

        grid.add(new Label("Email:"), 0, 2);
        grid.add(email, 1, 2);

        grid.add(new Label("Phone:"), 0, 3);
        grid.add(phone, 1, 3);

        grid.add(new Label("Expected Salary:"), 0, 4);
        grid.add(salary, 1, 4);

        grid.add(sendBtn, 1, 5);

        return grid;
    }
}
