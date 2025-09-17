package com.example.masterckaya;

public class getsetUser {
   int id;
   String login,password,position;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getParol() {
        return password;
    }

    public void setParol(String parol) {
        this.password = parol;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public getsetUser(int id, String login, String parol, String position) {
        this.id = id;
        this.login = login;
        this.password = parol;
        this.position = position;
    }
}

