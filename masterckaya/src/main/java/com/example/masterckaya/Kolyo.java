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

import static com.example.masterckaya.DatabaseConnector.getsetkolyoObservableList;

public class Kolyo {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField aid;

    @FXML
    private Button dob;

    @FXML
    private TableColumn<getsetkolyo, Integer> idd;

    @FXML
    private TableColumn<getsetkolyo, String> ima;

    @FXML
    private TextField imm;

    @FXML
    private Button izmen;

    @FXML
    private TableColumn<getsetkolyo, Integer> kol;

    @FXML
    private TextField koll;

    @FXML
    private Button nzz;

    @FXML
    private Button obn;

    @FXML
    private Button pechat;

    @FXML
    private TextField poisc;

    @FXML
    private TableColumn<getsetkolyo, Integer> sen;

    @FXML
    private TextField senn;

    @FXML
    private Button soxrn;

    @FXML
    private TableView<getsetkolyo> tabl;

    @FXML
    private Button ydal;
    ObservableList<getsetkolyo> listBAP; //Название массива
    Connection conn1 = null; //Конектор равен нулю
    PreparedStatement pst1 = null;

    @FXML
    void dob(ActionEvent event) {
        conn1 = DatabaseConnector.getConnection();

        String sql = "insert into кольца (id, название, количество, цена) values(?,?,?,?)";

        try {
            assert conn1 != null;
            pst1 = conn1.prepareStatement(sql);
            pst1.setString(1, aid.getText());
            pst1.setString(2, imm.getText()); //textfild
            pst1.setString(3, koll.getText());
            pst1.setString(4, senn.getText());
            pst1.execute();

            JOptionPane.showMessageDialog(null, "Добавлено!");
            UpdateTable();
            search_user();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }


    @FXML
    void izmen(ActionEvent event) {
        try {
            conn1 = DatabaseConnector.getConnection();
            String value1 = aid.getText();
            String value2 = imm.getText();
            String value3 = koll.getText();
            String value4 = senn.getText();
            String sql = "UPDATE кольца SET id= '" + value1 + "',название= '" + value2 + "',количество= '" + value3 + "',цена= '" + value4 + "' where id='" + value1 + "' ";

            pst1 = conn1.prepareStatement(sql);
            pst1.execute();
            JOptionPane.showMessageDialog(null, "Изменено");

            UpdateTable();
            search_user();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }

    private void search_user() {
        idd.setCellValueFactory(new PropertyValueFactory<>("id"));
        ima.setCellValueFactory(new PropertyValueFactory<>("название"));
        kol.setCellValueFactory(new PropertyValueFactory<>("количество"));
        sen.setCellValueFactory(new PropertyValueFactory<>("цена"));


        FilteredList<getsetkolyo> filteredData = new FilteredList<>(listBAP, b -> true);
        poisc.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(person -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lowerCaseFilter = newValue.toLowerCase();

                // Исправлено преобразование ID в строку
                return String.valueOf(person.getId()).toLowerCase().contains(lowerCaseFilter) ||
                        person.getНазвание().toLowerCase().contains(lowerCaseFilter) ||
                        String.valueOf(person.getКоличество()).toLowerCase().contains(lowerCaseFilter) ||
                        String.valueOf(person.getЦена()).toLowerCase().contains(lowerCaseFilter);
            });
        });
        SortedList<getsetkolyo> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(tabl.comparatorProperty());
        tabl.setItems(sortedData);
    }


    private void UpdateTable() {
        idd.setCellValueFactory(new PropertyValueFactory<>("id"));
        ima.setCellValueFactory(new PropertyValueFactory<>("название"));
        kol.setCellValueFactory(new PropertyValueFactory<>("количество"));
        sen.setCellValueFactory(new PropertyValueFactory<>("цена"));

        listBAP = getsetkolyoObservableList();
        System.out.println("Загружено записей: " + listBAP.size()); // Проверка загрузки данных
        tabl.setItems(listBAP);
        tabl.refresh(); // Принудительное обновление таблицы
    }


    @FXML
    void nzd(ActionEvent event) throws IOException {
        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("kolyo.fxml"));
        Stage stage1 = (Stage) nzz.getScene().getWindow();
        stage1.close();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("менеджер_window.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 603, 403);
        Stage stage2 = new Stage();
        stage2.setTitle("меню менеджера");
        stage2.setScene(scene);
        stage2.show();
    }

    public void nzn(ActionEvent actionEvent) throws IOException {
        FXMLLoader fmxlLoader = new FXMLLoader(HelloApplication.class.getResource("kolyo_P.fxml"));
        Stage stage1 = (Stage) nzz.getScene().getWindow();
        stage1.close();

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("пользователь_window.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 603, 403);
        Stage stage2 = new Stage();
        stage2.setTitle("меню пользователя");
        stage2.setScene(scene);
        stage2.show();
    }


    @FXML
    void obn(ActionEvent event) {
        idd.setCellValueFactory(new PropertyValueFactory<getsetkolyo, Integer>("id"));
        ima.setCellValueFactory(new PropertyValueFactory<getsetkolyo, String>("название"));
        kol.setCellValueFactory(new PropertyValueFactory<getsetkolyo, Integer>("количество"));
        sen.setCellValueFactory(new PropertyValueFactory<getsetkolyo, Integer>("цена"));
        listBAP = getsetkolyoObservableList();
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
                writer.write("ID\tНазвание\tКоличество\tЦена"); // Заголовки
                writer.newLine();

                for (getsetkolyo tovar : listBAP) {
                    writer.write(String.format("%d\t%s\t%s\t%s",
                            tovar.getId(),
                            tovar.getНазвание(),
                            tovar.getКоличество(),
                            tovar.getЦена()));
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

        String sql = "Delete from кольца where id = ?";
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

    private void fillFieldsFromSelectedRow(getsetkolyo selectedTovar) {
        aid.setText(String.valueOf(selectedTovar.getId()));
        imm.setText(selectedTovar.getНазвание());
        koll.setText(String.valueOf(selectedTovar.getКоличество()));
        senn.setText(String.valueOf(selectedTovar.getЦена()));
    }


    @FXML
    void initialize() {

        assert aid != null : "fx:id=\"aid\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert dob != null : "fx:id=\"dob\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert idd != null : "fx:id=\"idd\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert ima != null : "fx:id=\"ima\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert imm != null : "fx:id=\"imm\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert izmen != null : "fx:id=\"izmen\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert kol != null : "fx:id=\"kol\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert koll != null : "fx:id=\"koll\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert nzz != null : "fx:id=\"nzz\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert obn != null : "fx:id=\"obn\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert pechat != null : "fx:id=\"pechat\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert poisc != null : "fx:id=\"poisc\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert sen != null : "fx:id=\"sen\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert senn != null : "fx:id=\"senn\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert soxrn != null : "fx:id=\"soxrn\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert tabl != null : "fx:id=\"tabl\" was not injected: check your FXML file 'kolyo.fxml'.";
        assert ydal != null : "fx:id=\"ydal\" was not injected: check your FXML file 'kolyo.fxml'.";

    }
}
