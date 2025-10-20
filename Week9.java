/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week9;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 *
 * @author 6321596
 */
public class Week9 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Button start = new Button("Start");

        start.setPrefWidth(70);

        Button reset = new Button("Reset");
        reset.setPrefWidth(70);
        Button exit = new Button("Exit");
        exit.setPrefWidth(70);
        HBox hbox = new HBox(15, start, reset, exit);
        hbox.setAlignment(Pos.CENTER);

        hbox.setPadding(new Insets(10));

        Rectangle rectangle = new Rectangle();
        rectangle.setX(135);
        rectangle.setY(335);
        rectangle.setWidth(325);
        rectangle.setHeight(165);
        rectangle.setFill(null);
        rectangle.setStroke(Color.BLACK);

        Line l1 = new Line(70, 50, 510, 50);
        Line l2 = new Line(510, 50, 510, 300);
        Line l3 = new Line(510, 300, 70, 300);
        Line l4 = new Line(70, 300, 70, 50);

        Circle circle = new Circle();
        circle.setRadius(20);
        circle.setCenterX(20);
        circle.setCenterY(20);
        
        circle.setFill(Color.GREY);
        

        Pane pane = new Pane(l1, l2, l3,l4,   rectangle);
        VBox vbox = new VBox(pane, hbox);
        pane.setPrefSize(500, 410);
        Scene scene = new Scene(vbox, 600, 500);
        stage.setScene(scene);
        stage.show();
    }
}
