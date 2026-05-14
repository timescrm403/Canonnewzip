package com.canonnew.model;

public class AppointmentRegisterData {



    public String product,productId,description,quantity;

    public AppointmentRegisterData(String product,String productId,String description,String quantity){
        this.product=product;
        this.productId=productId;

        this.description=description;
        this.quantity=quantity;

    }

    public String getProduct(){
        return product;
    }

    public void setProduct(String name){
        this.product=name;
    }


    public String getProductId(){
        return  productId;
    }

    public void setProductId(String name) {
        this.productId = name;
    }


    public String getDescription(){
        return  description;
    }

    public void setDescription(String name) {
        this.description = name;
    }

    public String getQuantity(){
        return  quantity;
    }

    public void setQuantity(String name) {
        this.quantity = name;
    }


}
