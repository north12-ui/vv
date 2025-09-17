package com.example.masterckaya;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class DatabaseConnector {
    private static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/master";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static Connection connection;

    // Получение соединения (Singleton)
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
                System.out.println("Подключение к БД установлено!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка подключения: " + e.getMessage());
        }
        return connection;
    }

    // Закрытие соединения (вызывать только при завершении приложения)
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Подключение закрыто");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Получение списка товаров
    public static ObservableList<getsetkolyo> getsetkolyoObservableList() {
        ObservableList<getsetkolyo> list = FXCollections.observableArrayList();
        try (PreparedStatement ps = getConnection().prepareStatement("SELECT * FROM кольца");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new getsetkolyo(
                        rs.getInt("id"),
                        rs.getString("название"),
                        rs.getInt("количество"),
                        rs.getInt("цена")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    // Получение списка пользователей
    public static ObservableList<getsetUser> getsetUserObservableList() {
        ObservableList<getsetUser> list = FXCollections.observableArrayList();
        try (PreparedStatement ps = getConnection().prepareStatement("SELECT * FROM users");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new getsetUser(
                        rs.getInt("id"),
                        rs.getString("login"),
                        rs.getString("password"),
                        rs.getString("position")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
