package com.canonnew.model;

import android.os.Parcel;
import android.os.Parcelable;

public class QuotationList implements Parcelable {

    public String model,hsn, price, quantity,gst,totalBasic,taxAmount,totalAmount;


    public QuotationList(String model,String hsn,String price, String quantity, String gst,String totalBasic,String taxAmount,String totalAmount) {
        this.model = model;
        this.hsn = hsn;
        this.price = price;
        this.quantity = quantity;
        this.gst = gst;
        this.totalBasic = totalBasic;
        this.taxAmount = taxAmount;
        this.totalAmount = totalAmount;
    }

    protected QuotationList(Parcel in) {
        model = in.readString();
        hsn = in.readString();
        price = in.readString();
        quantity = in.readString();
        gst = in.readString();
        totalBasic = in.readString();
        taxAmount = in.readString();
        totalAmount = in.readString();
    }

    public static final Creator<QuotationList> CREATOR = new Creator<QuotationList>() {
        @Override
        public QuotationList createFromParcel(Parcel in) {
            return new QuotationList(in);
        }

        @Override
        public QuotationList[] newArray(int size) {
            return new QuotationList[size];
        }
    };

    public String getmodel() {
        return model;
    }

    public void setmodel(String name) {
        this.model = name;
    }

    public String gethsn() {
        return hsn;
    }

    public void sethsn(String name) {
        this.hsn = name;
    }

    public String getprice() {
        return price;
    }

    public void setprice(String name) {
        this.price = name;
    }

    public String getquantity() {
        return quantity;
    }

    public void setquantity(String name) {
        this.quantity = name;
    }

    public String getgst() {
        return gst;
    }

    public void setgst(String name) {
        this.gst = name;
    }

    public String gettotalBasic() {
        return totalBasic;
    }

    public void settotalBasic(String name) {
        this.totalBasic = name;
    }

    public String gettaxAmount() {
        return taxAmount;
    }

    public void settaxAmount(String name) {
        this.taxAmount = name;
    }

    public String gettotalAmount() {
        return totalAmount;
    }

    public void settotalAmount(String name) {
        this.totalAmount = name;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(model);
        dest.writeString(hsn);
        dest.writeString(price);
        dest.writeString(quantity);
        dest.writeString(gst);
        dest.writeString(totalBasic);
        dest.writeString(taxAmount);
        dest.writeString(totalAmount);
    }
}
