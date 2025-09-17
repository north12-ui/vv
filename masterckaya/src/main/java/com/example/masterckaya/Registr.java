package com.example.masterckaya;


import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class Registr {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button akk;

    @FXML
    private ComboBox<String> dolgnost;

    @FXML
    private TextField login;

    @FXML
    private TextField parol;

    @FXML
    private CheckBox vis;

    @FXML
    private Button zareg;

    @FXML
    void akk(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Stage stage1 = (Stage) akk.getScene().getWindow();
        stage1.close();

        Scene scene;
        try {
            scene = new Scene(fxmlLoader.load(), 603, 403);
        } catch (IOException e) {
            showAlert("Ошибка загрузки", "Не удалось загрузить окно авторизации.");
            return;
        }

        Stage stage2 = new Stage();
        stage2.setTitle("Окно авторизации");
        stage2.setScene(scene);
        stage2.show();
    }

    @FXML
    void visibl(ActionEvent event) {
        if (vis.isSelected()) {
            parol.setPromptText(parol.getText());
            parol.setText("");
            parol.setDisable(true);
        } else {
            parol.setText(parol.getPromptText());
            parol.setPromptText("");
            parol.setDisable(false);
        }
    }


    @FXML
    void zareg(ActionEvent event) {
        String userLogin = login.getText();
        String userPassword = parol.getText();
        String position = dolgnost.getValue();

        if (userLogin.isEmpty() || userPassword.isEmpty() || position == null) {
            showAlert("Ошибка", "Заполните все поля!");
            return;
        }

        // Проверка уникальности логина
        if (isLoginExists(userLogin)) {
            showAlert("Ошибка", "Пользователь с таким логином уже существует.");
            return;
        }

        try (Connection connection = DatabaseConnector.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "INSERT INTO users (login, password, position) VALUES (?, ?, ?)")) {

            ps.setString(1, userLogin);
            ps.setString(2, userPassword);
            ps.setString(3, position);

            int affectedRows = ps.executeUpdate();
            if (affectedRows > 0) {
                showAlert("Успех", "Регистрация прошла успешно!");
            } else {
                showAlert("Ошибка", "Регистрация не удалась. Попробуйте позже.");
            }

        } catch (SQLException e) {
            showAlert("Ошибка БД", e.getMessage());
        }
    }

    // Метод для проверки существования логина
    private boolean isLoginExists(String userLogin) {
        try (Connection connection = DatabaseConnector.getConnection();
             PreparedStatement ps = connection.prepareStatement("SELECT COUNT(*) FROM users WHERE login = ?")) {
            ps.setString(1, userLogin);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0; // Если результат больше 0, значит логин существует
            }
        } catch (SQLException e) {
            showAlert("Ошибка БД", e.getMessage());
        }
        return false; // логин не существует
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    void initialize() {
        dolgnost.getItems().addAll( "Пользователь");
        assert akk != null : "fx:id=\"akk\" was not injected: check your FXML file 'registr.fxml'.";
        assert dolgnost != null : "fx:id=\"dolgnost\" was not injected: check your FXML file 'registr.fxml'.";
        assert login != null : "fx:id=\"login\" was not injected: check your FXML file 'registr.fxml'.";
        assert parol != null : "fx:id=\"parol\" was not injected: check your FXML file 'registr.fxml'.";
        assert vis != null : "fx:id=\"vis\" was not injected: check your FXML file 'registr.fxml'.";
        assert zareg != null : "fx:id=\"zareg\" was not injected: check your FXML file 'registr.fxml'.";

    }
}

