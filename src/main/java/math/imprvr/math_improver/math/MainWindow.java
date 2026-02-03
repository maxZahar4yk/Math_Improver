package math.imprvr.math_improver.math;

import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.util.Duration;
import math.imprvr.math_improver.HelloApplication;

import java.io.IOException;

import static math.imprvr.math_improver.HelloApplication.openNewWindow;

public class MainWindow {
    public static int complexity, amount,mode;

    @FXML
    Label warning;
    @FXML
    TextField text;
    @FXML
    RadioButton easy, medium, hard;
    ToggleGroup group =new ToggleGroup();

    @FXML
    private void initialize() {
        easy.setToggleGroup(group);
        medium.setToggleGroup(group);
        hard.setToggleGroup(group);
        easy.setSelected(true);
        group.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == easy) {
                complexity = 1; // Задаємо значення складності для легкого режиму
            } else if (newValue == medium) {
                complexity = 2; // Задаємо значення складності для середнього режиму
            } else if (newValue == hard) {
                complexity = 3; // Задаємо значення складності для складного режиму
            }
        });
    }
    @FXML
    private void multiply() throws IOException {
        if(checkWarnings()){
            amount=Integer.parseInt(text.getText());
            mode=1;
            openNewWindow();
        }
    }
    @FXML
    private void simpleTraining() throws IOException {
        if (checkWarnings()){
            amount=Integer.parseInt(text.getText());
            mode=0;
            openNewWindow();
        }
    }
    @FXML
    private void expression() throws IOException {
        mode=2;
        amount=Integer.parseInt(text.getText());
        openNewWindow();
    }

    private boolean checkWarnings(){
        boolean isReady=true;
        if (text.getText().equals("")){
            warning.setText("Вкажіть кількість прикладів для початку тренування!");
            isReady=false;
        }
        else if (Integer.parseInt(text.getText())<1){
            warning.setText("Вкажіть кількість прикладів більше 1");
            isReady=false;
        }
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), warning);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);

        FadeTransition fadeOut = new FadeTransition(Duration.seconds(2), warning);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);

        fadeIn.setOnFinished(event -> {
            fadeOut.playFromStart();
        });
        fadeIn.play();
        return isReady;
    }

}
