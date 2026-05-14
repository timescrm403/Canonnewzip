package com.canonnew.model;

public class ImageModel {

    private String title, price;
    private String uri;

    private boolean isChecked=false;

    public ImageModel(String uri) {
        this.uri = uri;
        this.price = price;

    }

    public String getUri() {
        return uri;
    }

    public void setUri(String name) {
        this.uri = name;
    }



    public boolean isChecked() {
        return isChecked;
    }

    public void setChecked(boolean checked) {
        isChecked = checked;
    }
}

