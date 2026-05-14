package com.canonnew.ui.admin.sales;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.QuotationDetails;

public class AppointmentEstimateViewAdapter extends RecyclerView.Adapter<AppointmentEstimateViewAdapter.MyViewHolder> {

    private QuotationDetails quotationDetails;


    public AppointmentEstimateViewAdapter(QuotationDetails quotationDetails) {
        this.quotationDetails=quotationDetails;
    }

    @NonNull
    @Override
    public AppointmentEstimateViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.estimation_list_row, parent, false);
        return new AppointmentEstimateViewAdapter.MyViewHolder(itemView);
    }


    @Override
    public void onBindViewHolder(@NonNull AppointmentEstimateViewAdapter.MyViewHolder holder, int position) {

        holder.txt1.setText(quotationDetails.getOpenAppoinments().get(position).getDescription());
        holder.txt2.setText("Hsn : "+quotationDetails.getOpenAppoinments().get(position).getHSN());
        holder.txt3.setText("Quantity : "+quotationDetails.getOpenAppoinments().get(position).getQty());
        holder.txt4.setText("Price : "+quotationDetails.getOpenAppoinments().get(position).getRate());
        holder.txt5.setText("Tax : "+quotationDetails.getOpenAppoinments().get(position).getTax());
        holder.txt6.setText("Total : "+quotationDetails.getOpenAppoinments().get(position).getAmount());

    }

    @Override
    public int getItemCount() {
        return quotationDetails.getOpenAppoinments().size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView txt1, txt2, txt3,txt4, txt5, txt6;

        public MyViewHolder(View view) {
            super(view);
            txt1 = (TextView) view.findViewById(R.id.desript_id);
            txt2 = (TextView) view.findViewById(R.id.hsn_id);
            txt3 = (TextView) view.findViewById(R.id.qty_id);
            txt4 = (TextView) view.findViewById(R.id.rate_id);
            txt5 = (TextView) view.findViewById(R.id.tax_id);
            txt6 = (TextView) view.findViewById(R.id.total_id);
        }
    }

}
