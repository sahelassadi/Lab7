/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7;

import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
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
import javafx.util.Duration;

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
        l1.setStroke(Color.BLACK);
        Line l2 = new Line(510, 50, 510, 300);
        l2.setStroke(Color.BLACK);
        Line l3 = new Line(510, 300, 70, 300);
        l3.setStroke(Color.BLACK);
        Line l4 = new Line(70, 300, 70, 50);
        l4.setStroke(Color.BLACK);

        Circle circle = new Circle();
        circle.setRadius(20);
        circle.setCenterX(20);
        circle.setCenterY(20);
        
       
        circle.setFill(Color.GREY);
        
        Ellipse ellipse = new Ellipse(250, 100, 50, 25);
        
        
        PathTransition path1 = new PathTransition();
        path1.setDuration(Duration.millis(2000));
        path1.setPath(l1);
        path1.setNode(circle);
        
        PathTransition path2 = new PathTransition();
        path2.setDuration(Duration.millis(1000));
        path2.setPath(l2);
        path2.setNode(circle);
        
        PathTransition path3 = new PathTransition();
        path3.setDuration(Duration.millis(2000));
        path3.setPath(l3);
        path3.setNode(circle);
        
        PathTransition path4 = new PathTransition();
        path4.setDuration(Duration.millis(1000));
        path4.setPath(l4);
        path4.setNode(circle);
        
        FadeTransition ftrans = new FadeTransition(Duration.millis(2000), ellipse);
        ftrans.setFromValue(1);
        ftrans.setToValue(0.25);
        
        ScaleTransition strans = new ScaleTransition(Duration.millis(1000), ellipse);
        strans.setToX(2);
        strans.setToY(1.5);
        
        RotateTransition rtrans = new RotateTransition(Duration.millis(2000), ellipse);
        rtrans.setFromAngle(0);
        rtrans.setToAngle(180);
        
        TranslateTransition ttrans = new TranslateTransition(Duration.millis(1000), ellipse);
        ttrans.setToX(100);
        
        path1.setOnFinished(event -> {path2.play(); strans.play();});
        path2.setOnFinished(event -> {path3.play(); rtrans.play();});
        path3.setOnFinished(event -> {path4.play(); ttrans.play();});
        
        start.setOnMouseClicked(event -> {
            if ((!path1.getStatus().equals(Animation.Status.RUNNING)) && (!path2.getStatus().equals(Animation.Status.RUNNING)) && (!path3.getStatus().equals(Animation.Status.RUNNING)) && (!path4.getStatus().equals(Animation.Status.RUNNING))) {
                ellipse.setScaleX(1);
                ellipse.setScaleY(1);
                ellipse.setRotate(0);
                ellipse.setTranslateX(0);
                ellipse.setTranslateY(0);
                path1.play();
                ftrans.play();
            }
        });
        
        reset.setOnMouseClicked(event -> {
            path1.stop();
            ftrans.stop();
            path2.stop();
            strans.stop();
            path3.stop();
            rtrans.stop();
            path4.stop();
            ttrans.stop();
            ellipse.setScaleX(1);
            ellipse.setScaleY(1);
            ellipse.setRotate(0);
            ellipse.setTranslateX(0);
            ellipse.setTranslateY(0);
            
            path1.play();
            ftrans.play();
        });
        
        exit.setOnMouseClicked(event -> {
            path1.stop();
            ftrans.stop();
            path2.stop();
            strans.stop();
            path3.stop();
            rtrans.stop();
            path4.stop();
            ttrans.stop();
            ellipse.setOpacity(1);
            ellipse.setScaleX(1);
            ellipse.setScaleY(1);
            ellipse.setRotate(0);
            ellipse.setTranslateX(0);
            ellipse.setTranslateY(0);
        });

        Pane pane = new Pane(circle, ellipse, l1, l2, l3, l4);
        VBox vbox = new VBox(pane, hbox);
        pane.setPrefSize(500, 410);
        Scene scene = new Scene(vbox, 600, 500);
        stage.setScene(scene);
        stage.show();
    }
}
