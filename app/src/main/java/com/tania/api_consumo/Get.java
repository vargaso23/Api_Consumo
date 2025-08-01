package com.tania.api_consumo;

public class Get {

    private int userld;
    private int id;
    private String title;
    private String body;

    public Get(int userld, int id, String title, String body) {
        this.userld = userld;
        this.id = id;
        this.title = title;
        this.body = body;
    }

    public int getUserld() {
        return userld;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public void setUserld(int userld) {
        this.userld = userld;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
