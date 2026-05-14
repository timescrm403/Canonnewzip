package com.canonnew.model;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class BrandNameModel {
    @SerializedName("BrandNames")
    @Expose
    private List<BrandName> brandNames = null;

    public List<BrandName> getBrandNames() {
        return brandNames;
    }

    public void setBrandNames(List<BrandName> brandNames) {
        this.brandNames = brandNames;
    }

    public class BrandName {

        @SerializedName("Description")
        @Expose
        private String description;

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }
    }}
