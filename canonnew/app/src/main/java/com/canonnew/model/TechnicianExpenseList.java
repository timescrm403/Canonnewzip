package com.canonnew.model;

public class TechnicianExpenseList {

    public String title,amount,description,expenseId;

    public TechnicianExpenseList(String title,String amount,String description,String expenseId){
        this.title = title;
        this.amount = amount;
        this.description = description;
        this.expenseId = expenseId;

    }



    public String gettitle() {
        return title;
    }

    public void settitle(String name) {
        this.title = name;
    }

    public String getamount() {
        return amount;
    }

    public void setamount(String name) {
        this.amount = name;
    }

    public String getdescription() {
        return description;
    }

    public void setdescription(String name) {
        this.description = name;
    }

    public String getexpenseId() {
        return expenseId;
    }

    public void setexpenseId(String name) {
        this.expenseId = name;
    }
}
