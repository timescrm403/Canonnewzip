package com.canonnew.model;

import android.os.Parcel;
import android.os.Parcelable;

public class NewInvoceList implements Parcelable {

    private String title, codePos, price, quantity, itotal, flag;
    private String billable;
    private String measurement, actionType, qty;


    public NewInvoceList(String title, String codePos, String price, String quantity, String itotal, String billable, String measurement, String actionType,String qty) {
        this.title = title;
        this.price = price;
        this.quantity = quantity;
        this.itotal = itotal;
        this.codePos = codePos;
        this.billable = billable;
        this.measurement = measurement;
        this.actionType = actionType;
        this.qty = qty;
    }

    protected NewInvoceList(Parcel in) {
        title = in.readString();
        codePos = in.readString();
        price = in.readString();
        quantity = in.readString();
        itotal = in.readString();
        flag = in.readString();
        billable = in.readString();
        measurement = in.readString();
        actionType = in.readString();
        qty = in.readString();
    }

    public static final Creator<NewInvoceList> CREATOR = new Creator<NewInvoceList>() {
        @Override
        public NewInvoceList createFromParcel(Parcel in) {
            return new NewInvoceList(in);
        }

        @Override
        public NewInvoceList[] newArray(int size) {
            return new NewInvoceList[size];
        }
    };

    public String getCodePos() {
        return codePos;
    }

    public void setCodePos(String name) {
        this.codePos = name;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String name) {
        this.flag = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String name) {
        this.title = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String name) {
        this.price = name;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String name) {
        this.quantity = name;
    }

    public String getItotal() {
        return itotal;
    }

    public void setItotal(String name) {
        this.itotal = name;
    }

    public String getBillable() {
        return billable;
    }

    public void setBillable(String name) {
        this.billable = name;
    }

    public String getMeasurement() {
        return measurement;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public void setMeasurement(String name) {
        this.measurement = name;
    }

    public String getActionType() {
        return actionType;
    }

    public void setActionType(String name) {
        this.actionType = name;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(title);
        parcel.writeString(codePos);
        parcel.writeString(price);
        parcel.writeString(quantity);
        parcel.writeString(itotal);
        parcel.writeString(flag);
        parcel.writeString(billable);
        parcel.writeString(measurement);
        parcel.writeString(actionType);
        parcel.writeString(qty);

    }
}
