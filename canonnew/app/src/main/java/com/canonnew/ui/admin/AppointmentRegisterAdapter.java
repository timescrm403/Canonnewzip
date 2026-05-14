package com.canonnew.ui.admin;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.AppointmentRegisterData;

import java.util.ArrayList;

public class AppointmentRegisterAdapter extends RecyclerView.Adapter<AppointmentRegisterAdapter.MyViewHolder> {

    ArrayList<AppointmentRegisterData> appointmentDataList;


    public AppointmentRegisterAdapter(ArrayList<AppointmentRegisterData> appointmentDataList) {
        this.appointmentDataList=appointmentDataList;
    }

    @NonNull
    @Override
    public AppointmentRegisterAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.appoitment_quotation_list_row, parent, false);
        return new AppointmentRegisterAdapter.MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentRegisterAdapter.MyViewHolder holder, int position) {

        holder.txtProduct.setText(appointmentDataList.get(position).getProduct());
        holder.txtdescription.setText(appointmentDataList.get(position).getDescription());
        holder.txtQty.setText(appointmentDataList.get(position).getQuantity());

        holder.cancelImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //  onImageClickListener.onImageClick(dataListList.get(position).getTitle().toString(),dataListList.get(position).getCodePos());

                appointmentDataList.remove(position);
                // dataListList.notify();
                // add();

                notifyItemRemoved(position);

                notifyItemRangeChanged(position,appointmentDataList.size());

            }
        });

    }

    @Override
    public int getItemCount() {
        return appointmentDataList.size();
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
