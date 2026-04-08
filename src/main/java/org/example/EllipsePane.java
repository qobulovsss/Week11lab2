package org.example;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
public class EllipsePane extends Pane{
    public EllipsePane() {
        paintEllipses();
    }

    @Override
    protected void setWidth(double width) {
        super.setWidth(width);
        paintEllipses();
    }

    @Override
    protected void setHeight(double height) {
        super.setHeight(height);
        paintEllipses();
    }

    private void paintEllipses() {
        getChildren().clear();

        double w = getWidth();
        double h = getHeight();

        for (int i = 0; i < 16; i++) {
            Ellipse ellipse = new Ellipse();

            ellipse.setCenterX(w / 2);
            ellipse.setCenterY(h / 2);
            ellipse.setRadiusX(w / 2 - 50);
            ellipse.setRadiusY(h / 2 - 50);

            ellipse.setFill(Color.WHITE);
            ellipse.setStroke(Color.color(Math.random(), Math.random(), Math.random()));
            ellipse.setRotate(i * (180.0 / 16));

            getChildren().add(ellipse);
        }
    }
}

