package com.canonnew.ui.invoice;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;

import com.canonnew.R;
import com.canonnew.helper.AppPreferences;
import com.canonnew.helper.PreferenceKeys;
import com.canonnew.model.Product;
import com.canonnew.model.ProductResponse;
import com.canonnew.ui.BaseAppcompatActivty;
import com.canonnew.webservice.API;
import com.canonnew.webservice.RestAdapter;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;



public class ProductActivity extends BaseAppcompatActivty implements View.OnClickListener {

    private Spinner spinPCode;
    private EditText txtDescription;
    private EditText txtQuantity;
    private EditText txtRate;
    private EditText txtTaxSGST;
    private EditText txtTaxCGST;
    private EditText txtTaxIGST;
    private EditText txtAmount;
    private Button btnAddProduct;
    private String productCodes[];
    private String productDes[];
    private String gsts[];
    List<ProductResponse.ProdCodeAndDescription> products = new ArrayList<>();
    int selectedProduct = 0;
    private RadioButton rdbSGSt;
    private RadioButton rdbIGST;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.inflate_product);
        getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        spinPCode = findViewById(R.id.spinProductCode);
        txtDescription = findViewById(R.id.txtDescription);
        txtQuantity = findViewById(R.id.txtQuantity);
        txtRate = findViewById(R.id.txtRate);
        txtTaxSGST = findViewById(R.id.txtSGSTTaxableValue);
        txtTaxCGST = findViewById(R.id.txtCGSTTaxableValue);
        txtTaxIGST = findViewById(R.id.txtIGSTTaxableValue);
        txtAmount = findViewById(R.id.txtAmount);
        btnAddProduct = findViewById(R.id.btnAddProduct);
        btnAddProduct.setOnClickListener(this);

        rdbSGSt = findViewById(R.id.rdbSgst);
        rdbIGST = findViewById(R.id.rdbIgst);

        txtTaxIGST.setEnabled(false);
        txtTaxIGST.setClickable(false);
        txtTaxIGST.setFocusable(false);
        txtTaxSGST.setEnabled(false);
        txtTaxSGST.setClickable(false);
        txtTaxSGST.setFocusable(false);

        txtTaxCGST.setEnabled(false);
        txtTaxCGST.setClickable(false);
        txtTaxCGST.setFocusable(false);

        txtAmount.setEnabled(false);
        txtAmount.setClickable(false);
        txtAmount.setFocusable(false);
        txtDescription.setClickable(false);
        txtDescription.setFocusable(false);

        rdbSGSt.setOnCheckedChangeListener((compoundButton, b) -> {
            if (!TextUtils.isEmpty(txtRate.getText().toString()) && !TextUtils.isEmpty(txtQuantity.getText().toString())) {
                calculateTax(txtRate.getText().toString().trim(), txtQuantity.getText().toString().trim());
            }
        });
        rdbIGST.setOnCheckedChangeListener((compoundButton, b) -> {
            if (!TextUtils.isEmpty(txtRate.getText().toString()) && !TextUtils.isEmpty(txtQuantity.getText().toString())) {
                calculateTax(txtRate.getText().toString().trim(), txtQuantity.getText().toString().trim());
            }
        });

        txtRate.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                calculateTax(charSequence.toString(), txtQuantity.getText().toString().trim());
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        txtQuantity.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (!TextUtils.isEmpty(txtRate.getText().toString())) {
                    calculateTax(txtRate.getText().toString(), charSequence.toString());
                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        spinPCode.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (products.size() > i) {
                    selectedProduct = i;
                    txtDescription.setText(products.get(selectedProduct).Description);
                }
                }
            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        getProductDetails();

    }

    private void calculateTax(String strRate, String strQty) {
        try {
            DecimalFormat twoDForm = new DecimalFormat("#.##");
            double rate = Double.parseDouble(strRate);
            double qty = 1;
            if (!TextUtils.isEmpty(strQty)) {
                qty = Double.parseDouble(txtQuantity.getText().toString());
            }
            String sgsttax = products.get(selectedProduct).SGSTax;
            double sTax = 0;
            if (sgsttax.contains("@")) {
                sTax = Double.parseDouble(sgsttax.split("@")[1]);
            } else {
                sTax = Double.parseDouble(sgsttax);
            }
            String cgsttax = products.get(selectedProduct).CGSTax;
            double gTax = 0;
            if (cgsttax.contains("@")) {
                gTax = Double.parseDouble(cgsttax.split("@")[1]);
            } else {
                gTax = Double.parseDouble(cgsttax);
            }
            String igsttax = products.get(selectedProduct).IGSTax;
            double iTax = 0;
            if (igsttax.contains("@")) {
                iTax = Double.parseDouble(igsttax.split("@")[1]);
            } else if (igsttax.contains("-")) {
                iTax = Double.parseDouble(igsttax.split("-")[1]);
            } else {
                iTax = Double.parseDouble(igsttax);
            }
            double sTaxtAmount = (qty * rate * sTax) / 100;
            double cTaxtAmount = (qty * rate * gTax) / 100;
            double iTaxtAmount = (qty * rate * iTax) / 100;
            if (rdbSGSt.isChecked()) {
                txtTaxSGST.setText("" + twoDForm.format(sTaxtAmount));
                txtTaxCGST.setText("" + twoDForm.format(cTaxtAmount));
                txtTaxIGST.setText("");
                double amount = (qty * rate) + sTaxtAmount + cTaxtAmount;
                txtAmount.setText("" + twoDForm.format(amount));
            } else if (rdbIGST.isChecked()) {
                txtTaxSGST.setText("");
                txtTaxCGST.setText("");
                txtTaxIGST.setText("" + twoDForm.format(iTaxtAmount));
                double amount = (qty * rate) + iTaxtAmount;
                txtAmount.setText("" + twoDForm.format(amount));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getProductDetails() {
        showLoadingDialog(this);
        API api = RestAdapter.getInstance().getRetrofit().create(API.class);
        String id= AppPreferences.getStringValue(getApplicationContext(), PreferenceKeys.keyEmpId);

        Call<ProductResponse> call = api.getProductResponse("GetProductCodeAndDes",id);
        call.enqueue(new Callback<ProductResponse>() {
            @Override
            public void onResponse(Call<ProductResponse> call, Response<ProductResponse> response) {
                if (response != null && response.body() != null) {
                    products = response.body().ProdCodeAndDescription;
                    productCodes = new String[products.size()];
                    productDes = new String[products.size()];
                    gsts = new String[products.size()];
                    for (int i = 0; i < products.size(); i++) {
                        productCodes[i] = products.get(i).MatCode;
                        productDes[i] = products.get(i).Description;
                    }
                    ArrayAdapter<String> pcAdapter = new ArrayAdapter<String>(ProductActivity.this, android.R.layout.simple_expandable_list_item_1, productCodes);
                    spinPCode.setAdapter(pcAdapter);
                }
                hideLoading();
            }

            @Override
            public void onFailure(Call<ProductResponse> call, Throwable t) {
                Log.d("TAG", "onFailure: ");
                hideLoading();
            }
        });
    }

    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.btnAddProduct:
                String productCode = spinPCode.getSelectedItem().toString();
                String productDescription = txtDescription.getText().toString();
                String quantity = txtQuantity.getText().toString().trim();
                String rate = txtRate.getText().toString().trim();
                String sgstTax = txtTaxSGST.getText().toString().trim();
                String cgstTax = txtTaxCGST.getText().toString().trim();
                String igstTax = txtTaxIGST.getText().toString().trim();
                String amount = txtAmount.getText().toString().trim();

                if (TextUtils.isEmpty(quantity)) {
                    txtQuantity.setError("Please enter product quantity");
                    return;
                }
                if (TextUtils.isEmpty(rate)) {
                    txtRate.setError("Please enter rate");
                    return;
                }
                if (rdbSGSt.isChecked()) {
                    if (TextUtils.isEmpty(sgstTax)) {
                        txtTaxSGST.setError("Please enter sgst tax");
                        return;
                    }
                    if (TextUtils.isEmpty(cgstTax)) {
                        txtTaxCGST.setError("Please enter cgst tax");
                        return;
                    }
                    igstTax = "0";
                }
                if (rdbIGST.isChecked()) {
                    if (TextUtils.isEmpty(igstTax)) {
                        txtTaxIGST.setError("Please enter igst tax");
                        return;
                    }
                    sgstTax = "0";
                    cgstTax = "0";
                }

                if (TextUtils.isEmpty(amount)) {
                    txtAmount.setError("Please enter amount");
                    return;
                }

                Product product = new Product();
                product.ProductCode = productCode;
                product.Description = productDescription;
                product.Qty = quantity;
                product.Rate = rate;
                product.TaxSGST = sgstTax;
                product.TaxCGST = cgstTax;
                product.TaxIGST = igstTax;
                product.Amount = amount;

                Intent intent = new Intent();
                intent.putExtra("product", product);
                setResult(RESULT_OK, intent);
                finish();

                break;
            default:
                break;
        }
    }

}
