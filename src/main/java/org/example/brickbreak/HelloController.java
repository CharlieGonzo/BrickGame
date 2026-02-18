package org.example.brickbreak;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    boolean isMovingRight = false;

    boolean isMovingLeft = false;


    @FXML
    private Circle ball;

    private double ballXSpeed = 5.0;
    private double ballYSpeed = -5.0;

    @FXML
    private Rectangle paddle;

    @FXML
    void move(KeyEvent event) {
        System.out.println("here move");
        if (event.getCode() == KeyCode.RIGHT) {
            System.out.println("right move");
            isMovingLeft = false;
            isMovingRight = true;
        }
        if (event.getCode() == KeyCode.LEFT) {
            System.out.println("left move");
            isMovingRight = false;
            isMovingLeft = true;
        }
    }

    @FXML
    void stop(KeyEvent event) {
        System.out.println("here stop");
        if(event.getCode() == KeyCode.RIGHT) {
            isMovingRight = false;
        }

        if(event.getCode() == KeyCode.LEFT) {
            isMovingLeft = false;
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // AnimationTimer is the standard for JavaFX games
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                update();
            }
        };
        timer.start();

        // AnimationTimer is the standard for JavaFX games
        AnimationTimer ballMovement = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateBall();
            }
        };
        ballMovement.start();
    }

    private void updateBall() {
            ball.setCenterX(ball.getCenterX() + ballXSpeed);
            ball.setCenterY(ball.getCenterY()+ ballYSpeed);
    }

    private void update() {
        if (isMovingLeft) {
            if(paddle.getX() > 0) {
                paddle.setX(paddle.getX() - 10);
            }else{
                paddle.setX(0);
            }
        }
        if (isMovingRight) {
            if(paddle.getX() < paddle.getScene().getWidth() - paddle.getWidth()) {
                paddle.setX(paddle.getX() + 10);
            }else{
                paddle.setX(paddle.getScene().getWidth() - paddle.getWidth());
            }
        }
    }

}
