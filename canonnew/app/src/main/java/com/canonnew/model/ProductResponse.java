package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;


public class ProductResponse {


    @SerializedName("ProdCodeAndDescription")
    public List<ProdCodeAndDescription> ProdCodeAndDescription;

    public static class ProdCodeAndDescription {
        @SerializedName("MatId")
        public String MatId;
        @SerializedName("MatCode")
        public String MatCode;
        @SerializedName("Description")
        public String Description;
        @SerializedName("SaleRate")
        public String SaleRate;
        @SerializedName("Updated")
        public String Updated;
        @SerializedName("HasSerial")
        public String HasSerial;
        @SerializedName("LowStock")
        public String LowStock;
        @SerializedName("isProduct")
        public String isProduct;
        @SerializedName("BrandName")
        public String BrandName;
        @SerializedName("HSNCode")
        public String HSNCode;
        @SerializedName("UOM")
        public String UOM;
        @SerializedName("SGSTax")
        public String SGSTax;
        @SerializedName("CGSTax")
        public String CGSTax;
        @SerializedName("IGSTax")
        public String IGSTax;
        @SerializedName("PartNo")
        public String PartNo;
    }
}
