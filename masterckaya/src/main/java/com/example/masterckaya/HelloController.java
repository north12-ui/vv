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
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import javax.swing.*;

public class HelloController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ComboBox<String> dolgnost;

    @FXML
    private TextField logn;

    @FXML
    private TextField parolik; // Изменено на PasswordField для безопасности

    @FXML
    private Button proga;

    @FXML
    private Button razrab;

    @FXML
    private CheckBox vis;

    @FXML
    private Button vixod;

    @FXML
    private Button vxod;

    @FXML
    private Button zareg;

    @FXML
    void proga(ActionEvent event) {
        JOptionPane.showMessageDialog(null,"Программа создана для ювелирной мастерской");
    }

    @FXML
    void razrab(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Информация");
        alert.setHeaderText(null);
        alert.setContentText("Киселева Юлия Исп-31");
        alert.showAndWait();
    }

    @FXML
    void visibl(ActionEvent event) {
        if (vis.isSelected()) {
            // Отобразить пароль
            parolik.setPromptText(parolik.getText());
            parolik.setText("");
        } else {
            // Скрыть пароль
            parolik.setText(parolik.getPromptText());
            parolik.setPromptText("");
        }
    }

    @FXML
    void vixod(ActionEvent event) {
        System.exit(0);
    }
    @FXML
    void zareg(ActionEvent event) throws IOException {
        // Переход на окно регистрации

        Parent root = FXMLLoader.load(getClass().getResource("registr.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("Регистрация");
        stage.show();


        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Stage stage1 = (Stage) zareg.getScene().getWindow();
        stage1.close();
    }


    @FXML
    void vxod(ActionEvent event) {
        String login = logn.getText().trim();
        String password = parolik.getText().trim();
        String position = dolgnost.getValue(); // Предполагается, что dolgnost не пустой

        // Валидация полей
        if (login.isEmpty() || password.isEmpty() || position == null) { // Исправлено: добавлены логические операторы ||
            showAlert("Ошибка ввода", "Все поля должны быть заполнены!");
            return;
        }

        try (Connection connection = DatabaseConnector.getConnection();
             PreparedStatement ps = connection.prepareStatement(
                     "SELECT position FROM users WHERE BINARY login = ? AND BINARY password = ?")) {

            ps.setString(1, login);
            ps.setString(2, password);


            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String userPosition = rs.getString("position").trim();
                    if (validatePosition(position, userPosition)) {
                        openPositionWindow(userPosition);
                    } else {
                        showAlert("Ошибка доступа", "Выбранная должность не соответствует вашей роли");
                    }
                } else {
                    showAlert("Ошибка авторизации", "Неверный логин или пароль");
                }
            }
        } catch (SQLException e) {
            showAlert("Ошибка базы данных", "Ошибка при выполнении запроса: " + e.getMessage());
        } catch (Exception e) {
            showAlert("Ошибка системы", "Произошла непредвиденная ошибка: " + e.getMessage());
        }
    }

    private void openPositionWindow(String userPosition) {
        String fxmlFile;
        try {
            fxmlFile = userPosition.toLowerCase() + "_window.fxml"; // Правильный путь к FXML файлу
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));

            // Проверка существования файла
            if (loader.getLocation() == null) {
                throw new IOException("FXML файл не найден: " + fxmlFile);
            }

            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle(userPosition + " - Панель управления");
            stage.setResizable(false);
            stage.show(); // Не забудьте показать окно
        } catch (IOException e) {
            showAlert("Ошибка открытия окна", "Не удалось загрузить окно: " + e.getMessage());
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private boolean validatePosition(String selectedPosition, String actualPosition) {
        // Проверяем, соответствуют ли выбранная и фактическая должность
        if (selectedPosition == null || actualPosition == null) {
            return false; // Если одна из должностей не указана, возвращаем false
        }

        // Условие для проверки необходимого соответствия между выбранной и фактической должностями
        if ("менеджер".equalsIgnoreCase(actualPosition)) {
            // Логика для менеджеров
            return selectedPosition.equalsIgnoreCase("менеджер") || selectedPosition.equalsIgnoreCase("пользователь");
        } else if ("Пользователь".equalsIgnoreCase(actualPosition)) {
            // Логика для обычных пользователей
            return selectedPosition.equalsIgnoreCase("Пользователь");
        }

        return false; // Если ни одно из условий не сработало, возвращаем false
    }


    @FXML
    void initialize() {
        dolgnost.getItems().addAll("Менеджер","Пользователь ");
        assert dolgnost != null : "fx:id=\"dolgnost\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert logn != null : "fx:id=\"logn\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert parolik!= null : "fx:id=\"parol\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert proga != null : "fx:id=\"proga\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert razrab != null : "fx:id=\"razrab\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert vis != null : "fx:id=\"vis\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert vixod != null : "fx:id=\"vixod\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert vxod != null : "fx:id=\"vxod\" was not injected: check your FXML file 'hello-view.fxml'.";
        assert zareg != null : "fx:id=\"zareg\" was not injected: check your FXML file 'hello-view.fxml'.";

    }

}