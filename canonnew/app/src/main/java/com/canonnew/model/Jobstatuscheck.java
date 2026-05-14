package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Jobstatuscheck {


    @SerializedName("Info")
    @Expose
    private Boolean info;

    public Boolean getInfo() {
        return info;
    }

    public void setInfo(Boolean info) {
        this.info = info;
    }
}
