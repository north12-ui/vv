package com.example.masterckaya;

public class getsetkolyo {
    int id, количество, цена;
    String название;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getКоличество() {
        return количество;
    }

    public void setКоличество(int количество) {
        this.количество = количество;
    }

    public int getЦена() {
        return цена;
    }

    public void setЦена(int цена) {
        this.цена = цена;
    }

    public String getНазвание() {
        return название;
    }

    public void setНазвание(String название) {
        this.название = название;
    }

    public getsetkolyo(int id, String количество, int цена, int название) {
        this.id = id;
        this.количество = Integer.parseInt(количество);
        this.цена = цена;
        this.название = String.valueOf(название);
    }
}