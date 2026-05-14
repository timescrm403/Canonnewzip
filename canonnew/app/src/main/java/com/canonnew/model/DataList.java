package com.canonnew.model;

import android.os.Parcel;
import android.os.Parcelable;

public class DataList implements Parcelable {

    private String title,codePos, price, quantity,itotal,flag;
    private String billable;


    public DataList(String title,String codePos,String price, String quantity, String itotal,String flag,String billable) {
        this.title = title;
        this.price = price;
        this.quantity = quantity;
        this.itotal = itotal;
        this.codePos = codePos;
        this.flag = flag;
        this.billable = billable;
    }

    protected DataList(Parcel in) {
        title = in.readString();
        codePos = in.readString();
        price = in.readString();
        quantity = in.readString();
        itotal = in.readString();
        flag = in.readString();
        billable = in.readString();
    }

    public static final Creator<DataList> CREATOR = new Creator<DataList>() {
        @Override
        public DataList createFromParcel(Parcel in) {
            return new DataList(in);
        }

        @Override
        public DataList[] newArray(int size) {
            return new DataList[size];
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

    }
}