package com.canonnew.ui.admin.sales;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AppointmentDetails;

public class AppointmentDetailsViewAdapter extends RecyclerView.Adapter<AppointmentDetailsViewAdapter.MyViewHolder> {
    private AppointmentDetails appointmentDetails;


    public AppointmentDetailsViewAdapter(AppointmentDetails appointmentDetails) {
        this.appointmentDetails=appointmentDetails;
    }

    @NonNull
    @Override
    public AppointmentDetailsViewAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.appoitment_quotation_list_row, parent, false);
        return new AppointmentDetailsViewAdapter.MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentDetailsViewAdapter.MyViewHolder holder, int position) {

        holder.txtProduct.setText(appointmentDetails.getOpenAppoinments().get(position).getProduct());
        holder.txtdescription.setText(appointmentDetails.getOpenAppoinments().get(position).getSubDescription());
        holder.txtQty.setText(appointmentDetails.getOpenAppoinments().get(position).getQty());

        holder.cancelImg.setVisibility(View.GONE);

    }

    @Override
    public int getItemCount() {
        return appointmentDetails.getOpenAppoinments().size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        public TextView txtProduct,txtdescription,txtQty;
        public ImageView cancelImg;

        public MyViewHolder(View view) {
            super(view);

            txtProduct = (TextView) view.findViewById(R.id.product);
            txtdescription = (TextView) view.findViewById(R.id.description);
            txtQty = (TextView) view.findViewById(R.id.quantity);


            cancelImg = (ImageView) view.findViewById(R.id.cancel);

        }
    }
}
