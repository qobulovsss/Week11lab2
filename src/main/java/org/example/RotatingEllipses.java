package org.example;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
public class RotatingEllipses extends Application{
    @Override
    public void start(Stage stage) {
        EllipsePane pane = new EllipsePane();

        Scene scene = new Scene(pane, 500, 500);
        stage.setTitle("Rotating Ellipses");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}

