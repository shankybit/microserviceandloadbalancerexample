package com.springgateway.APIGatewayServer.entity;

public class DummyObject {

    private String dumdum;

    private int numb;

    public DummyObject(String dumdum, int numb) {
        this.dumdum = dumdum;
        this.numb = numb;
    }

    public String getDumdum() {
        return dumdum;
    }

    public void setDumdum(String dumdum) {
        this.dumdum = dumdum;
    }

    public int getNumb() {
        return numb;
    }

    public void setNumb(int numb) {
        this.numb = numb;
    }
}
