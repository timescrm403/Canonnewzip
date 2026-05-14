package com.canonnew.model;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class HardwareList {

    @SerializedName("MaterialDetails")
    @Expose
    private List<MaterialDetail> materialDetails = null;

    public List<MaterialDetail> getMaterialDetails() {
        return materialDetails;
    }

    public void setMaterialDetails(List<MaterialDetail> materialDetails) {
        this.materialDetails = materialDetails;
    }
    public class MaterialDetail {

        @SerializedName("MatId")
        @Expose
        private String matId;
        @SerializedName("MatCode")
        @Expose
        private String matCode;
        @SerializedName("Description")
        @Expose
        private String description;
        @SerializedName("SaleRate")
        @Expose
        private String saleRate;
        @SerializedName("Updated")
        @Expose
        private String updated;
        @SerializedName("HasSerial")
        @Expose
        private String hasSerial;
        @SerializedName("isProduct")
        @Expose
        private String isProduct;
        @SerializedName("StockQty")
        @Expose
        private String stockQty;
        @SerializedName("LowStock")
        @Expose
        private String lowStock;
        @SerializedName("MatLocation")
        @Expose
        private String matLocation;
        @SerializedName("GroupName")
        @Expose
        private String groupName;
        @SerializedName("Remarks")
        @Expose
        private String remarks;
        @SerializedName("HSNCode")
        @Expose
        private String hSNCode;



        @SerializedName("AlternativePartNo")
        @Expose
        private String alternativePartNo;

        @SerializedName("TSRStockQty")
        @Expose
        private String tSRStockQty;

        @SerializedName("Quantity")
        @Expose
        private String quantity;

        public String getQuantity() {
            return quantity;
        }

        public void setQuantity(String quantity) {
            this.quantity = quantity;
        }

        public String gettSRStockQty() {
            return tSRStockQty;
        }

        public void settSRStockQty(String tSRStockQty) {
            this.tSRStockQty = tSRStockQty;
        }
        public String getMatId() {
            return matId;
        }

        public void setMatId(String matId) {
            this.matId = matId;
        }

        public String getMatCode() {
            return matCode;
        }

        public void setMatCode(String matCode) {
            this.matCode = matCode;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getSaleRate() {
            return saleRate;
        }

        public void setSaleRate(String saleRate) {
            this.saleRate = saleRate;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

        public String getHasSerial() {
            return hasSerial;
        }

        public void setHasSerial(String hasSerial) {
            this.hasSerial = hasSerial;
        }

        public String getIsProduct() {
            return isProduct;
        }

        public void setIsProduct(String isProduct) {
            this.isProduct = isProduct;
        }

        public String getStockQty() {
            return stockQty;
        }

        public void setStockQty(String stockQty) {
            this.stockQty = stockQty;
        }

        public String getLowStock() {
            return lowStock;
        }

        public void setLowStock(String lowStock) {
            this.lowStock = lowStock;
        }

        public String getMatLocation() {
            return matLocation;
        }

        public void setMatLocation(String matLocation) {
            this.matLocation = matLocation;
        }

        public String getGroupName() {
            return groupName;
        }

        public void setGroupName(String groupName) {
            this.groupName = groupName;
        }

        public String getRemarks() {
            return remarks;
        }

        public void setRemarks(String remarks) {
            this.remarks = remarks;
        }

        public String getHSNCode() {
            return hSNCode;
        }

        public void setHSNCode(String hSNCode) {
            this.hSNCode = hSNCode;
        }

        public String getAlternativePartNo() {
            return alternativePartNo;
        }

        public void setAlternativePartNo(String alternativePartNo) {
            this.alternativePartNo = alternativePartNo;
        }

    }
}