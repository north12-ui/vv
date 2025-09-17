package com.example.masterckaya;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.print.PrinterJob;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import javax.swing.*;

import static com.example.masterckaya.DatabaseConnector.getsetUserObservableList;

public class Polzovatel {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField aid;

    @FXML
    private Button dob;

    @FXML
    private TableColumn<getsetUser, Integer> idd;

    @FXML
    private Button izmen;

    @FXML
    private TextField lagin;

    @FXML
    private TableColumn<getsetUser, String> log;

    @FXML
    private Button nzd;

    @FXML
    private Button obn;

    @FXML
    private TextField parl;

    @FXML
    private TableColumn<getsetUser, String> pas;

    @FXML
    private Button pechat;

    @FXML
    private TextField poisc;

    @FXML
    private TableColumn<getsetUser, String> pos;

    @FXML
    private TextField positi;

    @FXML
    private Button soxrn;

    @FXML
    private TableView<getsetUser> tabl;

    @FXML
    private Button ydal;
    ObservableList<getsetUser> listBAP; //Название массива
    Connection conn1 = null; //Конектор равен нулю
    PreparedStatement pst1 = null;

    @FXML
    void dob(ActionEvent event) {
        conn1 = DatabaseConnector.getConnection();

        String sql = "insert into user (id, login, password, position) values(?,?,?,?)";

        try {
            assert conn1 != null;
            pst1 = conn1.prepareStatement(sql);
            pst1.setString(1, aid.getText());
            pst1.setString(2, lagin.getText()); //textfild
            pst1.setString(3, parl.getText());
            pst1.setString(4, positi.getText());
            pst1.execute();

            JOptionPane.showMessageDialog(null, "Добавлено!");
            UpdateTable();
            search_user();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }


    }

    private void UpdateTable() {
        idd.setCellValueFactory(new PropertyValueFactory<getsetUser, Integer>("id"));
        log.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("login"));
        pas.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("password"));
        pos.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("position"));
        listBAP = getsetUserObservableList();
        System.out.println("Загружено записей: " + listBAP.size()); // Проверка загрузки данных
        tabl.setItems(listBAP);
        tabl.refresh(); // Принудительное обновление таблицы
    }


    @FXML
    void izmen(ActionEvent event) {
        try {
            conn1 = DatabaseConnector.getConnection();
            String value1 = aid.getText();
            String value2 = lagin.getText();
            String value3 = parl.getText();
            String value4 = positi.getText();
            String sql = "UPDATE user SET id= '" + value1 + "',login= '" + value2 + "',password= '" + value3 + "',position= '" + value4 +"' where id='" + value1 + "' ";

            pst1 = conn1.prepareStatement(sql);
            pst1.execute();
            JOptionPane.showMessageDialog(null, "Изменено");

            UpdateTable();
            search_user();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }

    }

    @FXML
    void nzd(ActionEvent event) throws IOException {
        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("polzovatel.fxml"));
        Stage stage1 = (Stage) nzd.getScene().getWindow();
        stage1.close();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("менеджер_window.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 603, 403);
        Stage stage2 = new Stage();
        stage2.setTitle("меню менеджера");
        stage2.setScene(scene);
        stage2.show();
    }




    private void search_user() {
        idd.setCellValueFactory(new PropertyValueFactory<getsetUser, Integer>("id"));
        log.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("login"));
        pas.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("password"));
        pos.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("position"));


        FilteredList<getsetUser> filteredData = new FilteredList<>(listBAP, b -> true);
        poisc.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(person -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lowerCaseFilter = newValue.toLowerCase();

                // Исправлено преобразование ID в строку
                return String.valueOf(person.getId()).toLowerCase().contains(lowerCaseFilter) ||
                        person.getLogin().toLowerCase().contains(lowerCaseFilter) ||
                        person.getParol().toLowerCase().contains(lowerCaseFilter) ||
                        person.getPosition().toLowerCase().contains(lowerCaseFilter);
            });
        });
        SortedList<getsetUser> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tabl.comparatorProperty());
        tabl.setItems(sortedData);
    }

    @FXML
    void obn(ActionEvent event) {
        idd.setCellValueFactory(new PropertyValueFactory<getsetUser, Integer>("id"));
        log.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("login"));
        pas.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("password"));
        pos.setCellValueFactory(new PropertyValueFactory<getsetUser, String>("position"));
        listBAP = getsetUserObservableList();
        System.out.println("Загружено записей: " + listBAP.size()); // Проверка загрузки данных
        tabl.setItems(listBAP);
        tabl.refresh(); // Принудительное обновление таблицы

    }

    @FXML
    void pechat(ActionEvent event) {
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(tabl.getScene().getWindow())) {
            boolean success = job.printPage(tabl);
            if (success) {
                job.endJob();
                JOptionPane.showMessageDialog(null, "Готово");
            }
        }
    }

    @FXML
    void soxrn(ActionEvent event) {
        javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
        fileChooser.setTitle("Сохранить таблицу");
        fileChooser.getExtensionFilters().add(new javafx.stage.FileChooser.ExtensionFilter("Текстовый файл", "*.txt"));
        File file = fileChooser.showSaveDialog(tabl.getScene().getWindow());

        if (file != null) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write("ID\tЛогин\tПароль\tДолжность"); // Заголовки
                writer.newLine();

                for (getsetUser user : listBAP) {
                    writer.write(String.format("%d\t%s\t%s\t%s",
                            user.getId(),
                            user.getLogin(),
                            user.getParol(),
                            user.getPosition()));
                    writer.newLine();
                }
                JOptionPane.showMessageDialog(null, "Таблица сохранена в " + file.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Ошибка сохранения: " + e.getMessage());
            }
        }
    }

    @FXML
    void ydal(ActionEvent event) {
        conn1 = DatabaseConnector.getConnection();

        String sql = "Delete from user where id = ?";
        try {

            assert conn1 != null;
            pst1 = conn1.prepareStatement(sql);
            pst1.setString(1, aid.getText());
            pst1.execute();
            JOptionPane.showMessageDialog(null, "Удалён");
            UpdateTable();
            search_user();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    @FXML
    void initialize() {
        assert aid != null : "fx:id=\"aid\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert dob != null : "fx:id=\"dob\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert idd != null : "fx:id=\"idd\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert izmen != null : "fx:id=\"izmen\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert lagin != null : "fx:id=\"lagin\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert log != null : "fx:id=\"log\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert nzd != null : "fx:id=\"nzd\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert obn != null : "fx:id=\"obn\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert parl != null : "fx:id=\"parl\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert pas != null : "fx:id=\"pas\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert pechat != null : "fx:id=\"pechat\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert poisc != null : "fx:id=\"poisc\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert pos != null : "fx:id=\"pos\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert positi != null : "fx:id=\"positi\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert soxrn != null : "fx:id=\"soxrn\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert tabl != null : "fx:id=\"tabl\" was not injected: check your FXML file 'polzovatel.fxml'.";
        assert ydal != null : "fx:id=\"ydal\" was not injected: check your FXML file 'polzovatel.fxml'.";

    }

}
