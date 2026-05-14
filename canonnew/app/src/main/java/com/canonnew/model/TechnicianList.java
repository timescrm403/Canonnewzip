package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;


public class TechnicianList {


    @SerializedName("Technicians")
    public List<Technicians> Technicians;

    public static class Technicians {
        @SerializedName("TechID")
        public String TechID;
        @SerializedName("TechName")
        public String TechName;
    }
}
