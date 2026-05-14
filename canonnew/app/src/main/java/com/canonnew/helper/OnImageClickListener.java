package com.canonnew.helper;

public interface OnImageClickListener {
    void onImageClick(String imageData,String imageCode);
    void onSumClick(int totalPrice);
    void onSumDoubleClick(double totalprice);
    void onNextActivity(boolean onnextactivity);
}