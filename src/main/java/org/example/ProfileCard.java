package org.example;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
public class ProfileCard extends Application{
    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        HBox topBox = new HBox();
        topBox.setPadding(new Insets(12));
        topBox.setAlignment(Pos.CENTER_LEFT);
        topBox.setStyle("-fx-background-color: #2C3E50;");

        Label nameLabel = new Label("Suhrob Qobulov");
        nameLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14;");
        topBox.getChildren().add(nameLabel);
        GridPane centerGrid = new GridPane();
        centerGrid.setHgap(10);
        centerGrid.setVgap(10);
        centerGrid.setPadding(new Insets(20));
        Label deptLabel = new Label("Department:");
        deptLabel.setStyle("-fx-font-weight: bold;");
        Label deptValue = new Label("Computer Science");
        Label yearLabel = new Label("Year:");
        yearLabel.setStyle("-fx-font-weight: bold;");
        Label yearValue = new Label("Freshman");
        Label gpaLabel = new Label("GPA:");
        gpaLabel.setStyle("-fx-font-weight: bold;");
        Label gpaValue = new Label("3.85");
        centerGrid.add(deptLabel, 0, 0);
        centerGrid.add(deptValue, 1, 0);
        centerGrid.add(yearLabel, 0, 1);
        centerGrid.add(yearValue, 1, 1);
        centerGrid.add(gpaLabel, 0, 2);
        centerGrid.add(gpaValue, 1, 2);
        Label bottomLabel = new Label("New Uzbekistan University");
        bottomLabel.setPadding(new Insets(8));
        bottomLabel.setAlignment(Pos.CENTER);
        bottomLabel.setMaxWidth(Double.MAX_VALUE);
        bottomLabel.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
        root.setTop(topBox);
        root.setCenter(centerGrid);
        root.setBottom(bottomLabel);
        Scene scene = new Scene(root, 400, 250);

        primaryStage.setTitle("Student Profile Card");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

