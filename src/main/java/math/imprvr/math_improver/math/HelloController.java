package math.imprvr.math_improver.math;

import javafx.animation.FadeTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.util.Duration;
import math.imprvr.math_improver.expressions.Expression;
import math.imprvr.math_improver.expressions.HardExpression;
import math.imprvr.math_improver.expressions.MidleExpression;
import math.imprvr.math_improver.generator.*;

import java.util.*;

import javafx.scene.control.TableRow;
import javafx.scene.control.TableCell;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label exmpl,failed,success,lable;
    @FXML
    private TextField answer;
    @FXML
    private Button btn_clck;
    @FXML
    TableView<Item> table;

    @FXML
    TableColumn<Item,String> ky;
    @FXML
    TableColumn<Item,Integer> kx;
    private final HashMap<String, LinkedList<Integer>> map=new HashMap<>();
    private final HashMap<String, Integer> list=new HashMap<>();
    private static int counter_s=0,counter_f=0;

    private final int  complexity=MainWindow.complexity, amount=MainWindow.amount,mode=MainWindow.mode;
    @FXML
    public void renew() {

        failed.setText("Зроблено помилок: " + counter_f);
        success.setText("Зроблено правильно: " + counter_s);

        ObservableList<Item> data = FXCollections.observableArrayList();

        for (Map.Entry<String, LinkedList<Integer>> entry : map.entrySet()) {
            String key = entry.getKey();
            LinkedList<Integer> values = entry.getValue();
            for (Integer value : values) {
                data.add(new Item(key, value));
            }
        }

        ky.setCellValueFactory(new PropertyValueFactory<>("key"));
        kx.setCellValueFactory(new PropertyValueFactory<>("value"));

        table.setItems(data);

        // 🔥 Правильне фарбування рядків
        table.setRowFactory(tv -> new TableRow<Item>() {
            @Override
            protected void updateItem(Item item, boolean empty) {
                super.updateItem(item, empty);

                if (item == null || empty) {
                    setStyle("");
                } else {
                    Integer correctValue = list.get(item.getKey());

                    if (correctValue != null && item.getValue() == correctValue) {
                        setStyle("-fx-background-color: #b7f7b7;"); // зелений
                    } else {
                        setStyle("-fx-background-color: #f7b7b7;"); // червоний
                    }
                }
            }
        });
    }

    @FXML
    public void initialize(){
        answer.requestFocus();
        answer.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                checkRezult();
            }
        });
       nextExmple();
    }
    private int rez;
    @FXML
    private void checkRezult(){
        if (!answer.getText().equals("")) {
            list.put(exmpl.getText(),rez);
            if (Integer.parseInt(answer.getText()) == rez) {
                btn_clck.setStyle("-fx-background-color: green");
                addToMultimap(exmpl.getText(), Integer.parseInt(answer.getText()));
                nextExmple();
                answer.setText("");
                counter_s++;
            } else {
                counter_f++;
                addToMultimap(exmpl.getText(), Integer.parseInt(answer.getText()));
                btn_clck.setStyle("-fx-background-color: red");
                answer.setText("");
            }
        }
    }
    public static int count=0;
    private final Random random=new Random();
    private void nextExmple(){
        if (count!=amount) {
            System.out.println(complexity);
            simpleExpl s = null;
            if (mode == 0) {
                switch (complexity) {
                    case 1 -> s = new simpleExpl();
                    case 2 -> s = new midlleExpl();
                    case 3 -> s = new hardExmpl();
                    default -> s = new simpleExpl();
                }
                exmpl.setText(s.example + " = ");
            } else if(mode==1){
                switch (complexity) {
                    case 1 -> s = new simpleExpl("*");
                    case 2 -> s = new midlleExpl("*");
                    case 3 -> s = new hardExmpl("*");
                    default -> s = new simpleExpl("*");
                }
                exmpl.setText(s.example + " = ");
            }
            else {
                switch (complexity) {
                    case 1 -> s = new Expression();
                    case 2 -> s = new MidleExpression();
                    case 3 -> s = new HardExpression();
                    default -> s = new Expression();
                }
                exmpl.setText(s.example);
            }
            rez = s.rezult;
            count++;
        }else {
            lable.setText("Тренування завершилось! Перейдіть до результатів!");
            FadeTransition fadeIn = new FadeTransition(Duration.seconds(5), lable);
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);

            FadeTransition fadeOut = new FadeTransition(Duration.seconds(5), lable);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);

            fadeIn.setOnFinished(event -> {
                fadeOut.playFromStart();
            });
            fadeIn.play();
            fadeIn.play();
            fadeIn.play();
            fadeIn.play();
        }
    }
    private void addToMultimap(String key, int value) {
        map.computeIfAbsent(key, k -> new LinkedList<>()).add(value);
    }
}