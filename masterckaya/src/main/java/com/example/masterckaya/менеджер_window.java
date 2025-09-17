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

public class менеджер_window {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button avtoriz;

    @FXML
    private Button kol;

    @FXML
    private Button pol;

    @FXML
    private Button razrab;

    @FXML
    private Button vix;

    @FXML
    void avtoriz(ActionEvent event) throws IOException {
        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("менеджер_window.fxml"));
        Stage stage1 = (Stage) avtoriz.getScene().getWindow();
        stage1.close();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 603, 403);
        Stage stage2 = new Stage();
        stage2.setTitle("авторизация");
        stage2.setScene(scene);
        stage2.show();

    }

    @FXML
    void kol(ActionEvent event) throws IOException {
        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("менеджер_window.fxml"));
        Stage stage1 = (Stage) kol.getScene().getWindow();
        stage1.close();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("kolyo.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 603, 403);
        Stage stage2 = new Stage();
        stage2.setTitle("товар");
        stage2.setScene(scene);
        stage2.show();

    }

    @FXML
    void pol(ActionEvent event) throws IOException {
        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("менеджер_window.fxml"));
        Stage stage1 = (Stage) pol.getScene().getWindow();
        stage1.close();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("polzovatel.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 603, 403);
        Stage stage2 = new Stage();
        stage2.setTitle("пользователи");
        stage2.setScene(scene);
        stage2.show();
    }

    @FXML
    void razrab(ActionEvent event) {
        JOptionPane.showMessageDialog(null,"Киселева юлия исп-31");
    }

    @FXML
    void vix(ActionEvent event) {
System.exit(0);
    }

    @FXML
    void initialize() {
        assert avtoriz != null : "fx:id=\"avtoriz\" was not injected: check your FXML file 'менеджер_window.fxml'.";
        assert kol != null : "fx:id=\"kol\" was not injected: check your FXML file 'менеджер_window.fxml'.";
        assert pol != null : "fx:id=\"pol\" was not injected: check your FXML file 'менеджер_window.fxml'.";
        assert razrab != null : "fx:id=\"razrab\" was not injected: check your FXML file 'менеджер_window.fxml'.";
        assert vix != null : "fx:id=\"vix\" was not injected: check your FXML file 'менеджер_window.fxml'.";

    }

}
