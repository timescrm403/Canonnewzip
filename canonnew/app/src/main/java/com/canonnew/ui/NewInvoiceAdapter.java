package com.canonnew.ui;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.model.NewInvoceList;
//import com.maduraiairsystems.R;
//import com.maduraiairsystems.helper.OnImageClickListener;
//import com.maduraiairsystems.model.NewInvoceList;

import java.util.List;

public class NewInvoiceAdapter extends RecyclerView.Adapter<NewInvoiceAdapter.MyViewHolder> {

    private List<NewInvoceList> dataListList;
    private List<NewInvoceList> dataListList1;
    private List<NewInvoceList> dataListList2;

    Context applicationContext;
    public int i;
    public OnImageClickListener onImageClickListener;

    private int flag = 0;

    public NewInvoiceAdapter(Context applicationContext,List<NewInvoceList> dataListList,OnImageClickListener listener,List<NewInvoceList> dataListList1,List<NewInvoceList> dataListList2,int flag) {
        this.applicationContext = applicationContext;
        this.dataListList = dataListList;
        this.onImageClickListener = listener;
        this.dataListList1 = dataListList1;
        this.dataListList2 = dataListList2;
        this.flag = flag;

    }

    @NonNull
    @Override
    public NewInvoiceAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.attendance1_row_list, parent, false);
        final NewInvoiceAdapter.MyViewHolder myHolder = new NewInvoiceAdapter.MyViewHolder(itemView);
        return myHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {

        // isBinding = true;


        if (flag == 1) {
            //DataList movie = dataListList.get(position);
            holder.textTitle.setText(dataListList.get(position).getTitle());
            holder.textQuantity.setText("Qty: "+dataListList.get(position).getQuantity());
            holder.textItotal.setText("Total: "+dataListList.get(position).getItotal());
            holder.editPrice.setText("Price: "+dataListList.get(position).getPrice());

            holder.textItotal.setVisibility(dataListList.get(position) != null && dataListList.get(position).getBillable().equals("1") ? View.VISIBLE : View.GONE);
            holder.editPrice.setVisibility(dataListList.get(position) != null && dataListList.get(position).getBillable().equals("1") ? View.VISIBLE : View.GONE);

            //  holder.linearLayout.setVisibility(dataListList.get(position) != null && dataListList.get(position).getBillable().equals("1") ? View.VISIBLE : View.INVISIBLE);

            // Set a click listener for item remove button
            holder.Imageremove.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // Get the clicked item label
                    // String itemLabel = dataListList.get(position);
                    // Remove the item on remove/button click
                    onImageClickListener.onImageClick(dataListList.get(position).getTitle().toString(),dataListList.get(position).getCodePos());

                    dataListList.remove(position);


                    // dataListList.notify();
                    add();


                    notifyItemRemoved(position);



                    notifyItemRangeChanged(position,dataListList.size());


                }
            });

            holder.txtMeasurement.setText(""+dataListList.get(position).getMeasurement());

            holder.txtActionType.setText(""+dataListList.get(position).getActionType());





        }


        if (flag == 2) {

            holder.textTitle.setText(dataListList1.get(position).getTitle().toString());
            //holder.linearLayout.setVisibility(dataListList1.get(position) != null && dataListList1.get(position).getBillable().equals("1") ? View.VISIBLE : View.INVISIBLE);
            holder.textQuantity.setText("Qty : " + dataListList1.get(position).getQuantity().toString());
            holder.textItotal.setText("Total : " + dataListList1.get(position).getItotal().toString());
            holder.editPrice.setText("Price : " + dataListList1.get(position).getPrice().toString());
            holder.editPrice.setVisibility(View.VISIBLE);
            holder.Imageremove.setVisibility(View.GONE);
            //  holder.decrementBtn.setVisibility(View.GONE);
            // holder.incrementBtn.setVisibility(View.GONE);

            holder.textItotal.setVisibility(dataListList1.get(position) != null && dataListList1.get(position).getBillable().equals("1") ? View.VISIBLE : View.GONE);
            holder.editPrice.setVisibility(dataListList1.get(position) != null && dataListList1.get(position).getBillable().equals("1") ? View.VISIBLE : View.GONE);


            holder.txtMeasurement.setText(""+dataListList1.get(position).getMeasurement());

            holder.txtActionType.setText(""+dataListList1.get(position).getActionType());




        }

        if (flag == 3) {

            holder.textTitle.setText(dataListList2.get(position).getTitle().toString());
            //holder.linearLayout.setVisibility(dataListList1.get(position) != null && dataListList1.get(position).getBillable().equals("1") ? View.VISIBLE : View.INVISIBLE);
            holder.textQuantity.setText("Qty : " + dataListList2.get(position).getQuantity().toString());
            holder.textItotal.setText("Total : " + dataListList2.get(position).getItotal().toString());
            holder.editPrice.setText("Price : " + dataListList2.get(position).getPrice().toString());
            holder.editPrice.setVisibility(View.VISIBLE);
            holder.Imageremove.setVisibility(View.GONE);
            //  holder.decrementBtn.setVisibility(View.GONE);
            // holder.incrementBtn.setVisibility(View.GONE);

            holder.textItotal.setVisibility(dataListList2.get(position) != null && dataListList2.get(position).getBillable().equals("1") ? View.VISIBLE : View.GONE);
            holder.editPrice.setVisibility(dataListList2.get(position) != null && dataListList2.get(position).getBillable().equals("1") ? View.VISIBLE : View.GONE);


            holder.txtMeasurement.setText(""+dataListList2.get(position).getMeasurement());

            holder.txtActionType.setText(""+dataListList2.get(position).getActionType());
        }






    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        if (flag == 1) {
            return dataListList.size();
        }  else {
            return dataListList1.size();
        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView textQuantity, textItotal, textTitle, priceTextview, txtMeasurement,txtActionType;
        public TextView editPrice;
        ImageView decrementBtn, incrementBtn, Imageremove;
        LinearLayout linearLayout;
        public CheckBox checkBox;
        public Spinner spinner;
       // public RelativeLayout relativeLayout;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            textTitle = (TextView) itemView.findViewById( R.id.title_id);
            textQuantity = (TextView) itemView.findViewById(R.id.quantity_id);
            textItotal = (TextView) itemView.findViewById(R.id.itotal_id);
            priceTextview = (TextView) itemView.findViewById(R.id.priceTextview_id);

            txtActionType = (TextView) itemView.findViewById(R.id.action_type_id);

            editPrice = (TextView) itemView.findViewById(R.id.price_id);
            ///editPrice.setSelection(0);

            txtMeasurement = (TextView) itemView.findViewById(R.id.measurement_id);

            checkBox = (CheckBox) itemView.findViewById(R.id.chk);

            spinner = (Spinner) itemView.findViewById(R.id.spinner_measure_id);


            Imageremove = (ImageView) itemView.findViewById(R.id.remove_id);


            linearLayout = (LinearLayout) itemView.findViewById(R.id.hideRow_layout);

            decrementBtn = (ImageView) itemView.findViewById(R.id.decrement_btn);
            decrementBtn.setOnClickListener(this);

            incrementBtn = (ImageView) itemView.findViewById(R.id.increment_btn);
            incrementBtn.setOnClickListener(this);

           // relativeLayout = (RelativeLayout) itemView.findViewById(R.id.full_layout_id);

        }

        @Override
        public void onClick(View v) {
            switch (v.getId()) {


            }

        }



    }

    public void add() {

        if (flag == 1) {
            double totalPrice = 0.0;

            for (int i = 0; i < dataListList.size(); i++) {
                totalPrice += Double.valueOf(dataListList.get(i).getItotal().toString());
            }
            onImageClickListener.onSumDoubleClick(totalPrice);
        }
    }

}



