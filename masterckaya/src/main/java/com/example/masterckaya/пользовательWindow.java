package com.example.masterckaya;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import javax.swing.*;

public class пользовательWindow {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button avt;

    @FXML
    private Button exit;

    @FXML
    private Button kolyo;

    @FXML
    private Button razrab;

    @FXML
    void avt(ActionEvent event) throws IOException {
        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("пользователь_window.fxml"));
        Stage stage1 = (Stage) avt.getScene().getWindow();
        stage1.close();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 603, 403);
        Stage stage2 = new Stage();
        stage2.setTitle("авторизация");
        stage2.setScene(scene);
        stage2.show();

    }

    @FXML
    void exit(ActionEvent event) {
System.exit(0);
    }

    @FXML
    void kolyo(ActionEvent event) throws IOException {
        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("пользователь_window.fxml"));
        Stage stage1 = (Stage) kolyo.getScene().getWindow();
        stage1.close();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("kolyo_P.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 603, 403);
        Stage stage2 = new Stage();
        stage2.setTitle("товары");
        stage2.setScene(scene);
        stage2.show();

    }

    @FXML
    void razrab(ActionEvent event) {
        JOptionPane.showMessageDialog(null,"Киселева Юлия Исп-31");
    }

    @FXML
    void initialize() {
        assert avt != null : "fx:id=\"avt\" was not injected: check your FXML file 'пользовательWindow.fxml'.";
        assert exit != null : "fx:id=\"exit\" was not injected: check your FXML file 'пользовательWindow.fxml'.";
        assert kolyo != null : "fx:id=\"kolyo\" was not injected: check your FXML file 'пользовательWindow.fxml'.";
        assert razrab != null : "fx:id=\"razrab\" was not injected: check your FXML file 'пользовательWindow.fxml'.";

    }

}
