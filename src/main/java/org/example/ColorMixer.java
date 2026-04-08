package org.example;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.Random;

public class ColorMixer extends Application{
    @Override
    public void start(Stage stage) {
        double[][] colors = {
                {0.2, 0.6, 0.8},
                {0.8, 0.3, 0.2},
                {0.3, 0.8, 0.4}
        };

        Random rand = new Random();
        int index = rand.nextInt(colors.length);

        double r = colors[index][0];
        double g = colors[index][1];
        double b = colors[index][2];
        Rectangle rect = new Rectangle(200, 200);
        rect.setFill(new Color(r, g, b, 1));
        Label rLabel = new Label(String.format("R: %.2f", r));
        Label gLabel = new Label(String.format("G: %.2f", g));
        Label bLabel = new Label(String.format("B: %.2f", b));
        String hex = String.format("#%02X%02X%02X",
                (int)(r * 255),
                (int)(g * 255),
                (int)(b * 255)
        );

        Label hexLabel = new Label(hex);
        hexLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        VBox root = new VBox(8);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(rect, rLabel, gLabel, bLabel, hexLabel);
        Scene scene = new Scene(root, 300, 400);

        stage.setTitle("Color Mixer");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
