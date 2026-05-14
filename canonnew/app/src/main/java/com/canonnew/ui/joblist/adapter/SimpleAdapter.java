package com.canonnew.ui.joblist.adapter;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;


import com.canonnew.R;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.model.DataList;

import java.util.List;

public class SimpleAdapter extends RecyclerView.Adapter<SimpleAdapter.MyViewHolder> {
    private List<DataList> dataListList;
    private List<DataList> dataListList1;
    private List<DataList> dataListList2;
    Context applicationContext;
    public  int i;
    public OnImageClickListener onImageClickListener;
    public OnImageClickListener onImageClickListener1;
    private int flag = 0;


    public SimpleAdapter(Context applicationContext, List<DataList> dataListList, OnImageClickListener listener, List<DataList> dataListList1, int flag, List<DataList> estimationList, OnImageClickListener listener1){
        this.applicationContext=applicationContext;
        this.dataListList=dataListList;
        this.onImageClickListener=listener;
        this.dataListList1=dataListList1;
        this.dataListList2=estimationList;
        this.onImageClickListener1=listener1;
        this.flag = flag;

    }

    @NonNull
    @Override
    public SimpleAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.attendance_row_list, parent, false);
        final SimpleAdapter.MyViewHolder myHolder = new SimpleAdapter.MyViewHolder(itemView);
        return myHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, final int position) {

        if (flag == 1){
            // DataList movie = dataListList.get(position);
            holder.textTitle.setText(dataListList.get(position).getTitle());
            holder.textQuantity.setText(dataListList.get(position).getQuantity());
            holder.textItotal.setText(dataListList.get(position).getItotal());
            holder.editPrice.setText(dataListList.get(position).getPrice());

            holder.linearLayout.setVisibility(dataListList.get(position) != null &&dataListList.get(position).getBillable().equals("1")? View.VISIBLE : View.INVISIBLE);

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
                /*
                    public final void notifyItemRemoved (int position)
                        Notify any registered observers that the item previously located at position
                        has been removed from the data set. The items previously located at and
                        after position may now be found at oldPosition - 1.

                        This is a structural change event. Representations of other existing items
                        in the data set are still considered up to date and will not be rebound,
                        though their positions may be altered.

                    Parameters
                        position : Position of the item that has now been removed
                */
                    notifyItemRemoved(position);
                /*
                    public final void notifyItemRangeChanged (int positionStart, int itemCount)
                        Notify any registered observers that the itemCount items starting at
                        position positionStart have changed. Equivalent to calling
                        notifyItemRangeChanged(position, itemCount, null);.

                        This is an item change event, not a structural change event. It indicates
                        that any reflection of the data in the given position range is out of date
                        and should be updated. The items in the given range retain the same identity.

                    Parameters
                        positionStart : Position of the first item that has changed
                        itemCount : Number of items that have changed
                */
                    notifyItemRangeChanged(position,dataListList.size());

                    // Show the removed item label
                    //Toast.makeText(applicationContext,"Removed : " + position,Toast.LENGTH_SHORT).show();
                }
            });
        }



        if (flag == 2){
            holder.editPrice.setVisibility(View.GONE);
            holder.textTitle.setText(dataListList1.get(position).getTitle().toString());
            holder.linearLayout.setVisibility(dataListList1.get(position) != null && dataListList1.get(position).getBillable().equals("1")? View.VISIBLE : View.INVISIBLE);
            holder.textQuantity.setText("Qty : "+dataListList1.get(position).getQuantity().toString());
            holder.textItotal.setText("Total : "+dataListList1.get(position).getItotal().toString());
            holder.priceTextview.setText("Price : "+dataListList1.get(position).getPrice().toString());
            holder.priceTextview.setVisibility(View.VISIBLE);
            holder.Imageremove.setVisibility(View.GONE);
            holder.decrementBtn.setVisibility(View.GONE);
            holder.incrementBtn.setVisibility(View.GONE);
        }

        if (flag==3){

            DataList movie1 = dataListList2.get(position);
            holder.textTitle.setText(movie1.getTitle());
            holder.textQuantity.setText(movie1.getQuantity());
            holder.textItotal.setText(movie1.getItotal());
            holder.editPrice.setText(movie1.getPrice());
            holder.linearLayout.setVisibility(View.VISIBLE);

            holder.Imageremove.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    onImageClickListener1.onImageClick(dataListList2.get(position).getTitle().toString(),dataListList2.get(position).getCodePos());

                    dataListList2.remove(position);
                    add();

                    notifyItemRemoved(position);

                    notifyItemRangeChanged(position,dataListList2.size());

                }
            });


        }


    }

   /* @Override
    public int getItemCount() {
        return;
    }*/

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        if (flag==1){
            return dataListList.size();
        }
        else if (flag==2) {
            return dataListList1.size();
        }
        else {
            return dataListList2.size();
        }

    }
    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView textQuantity,textItotal,textTitle,priceTextview;
        public EditText editPrice;
        ImageView decrementBtn, incrementBtn,Imageremove;
        LinearLayout linearLayout;
        public CheckBox checkBox;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            textTitle = (TextView) itemView.findViewById(R.id.title_id);
            textQuantity = (TextView) itemView.findViewById(R.id.quantity_id);
            textItotal = (TextView) itemView.findViewById(R.id.itotal_id);
            priceTextview = (TextView) itemView.findViewById(R.id.priceTextview_id);
            editPrice = (EditText) itemView.findViewById(R.id.price_id);
            ///  editPrice.setSelection(0);

            checkBox = (CheckBox) itemView.findViewById(R.id.chk);


            Imageremove = (ImageView) itemView.findViewById(R.id.remove_id);

            linearLayout=(LinearLayout) itemView.findViewById(R.id.hideRow_layout);

            decrementBtn = (ImageView) itemView.findViewById(R.id.decrement_btn);
            decrementBtn.setOnClickListener(this);

            incrementBtn = (ImageView) itemView.findViewById(R.id.increment_btn);
            incrementBtn.setOnClickListener(this);

            if (flag==1){
                editPrice.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        dataListList.get(getAdapterPosition()).setPrice(editPrice.getText().toString());
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {
                    }
                });

            }

            if (flag==3){
                editPrice.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    }

                    @Override
                    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                        dataListList2.get(getAdapterPosition()).setPrice(editPrice.getText().toString());
                    }

                    @Override
                    public void afterTextChanged(Editable editable) {
                    }
                });

            }

        }

        @Override
        public void onClick(View v) {
            switch (v.getId()) {
                case R.id.increment_btn:
                    if (flag==1){
                        if (Integer.parseInt(dataListList.get(getAdapterPosition()).getQuantity())>=30){
                            return;
                        }
                        else {
                            if (editPrice.getText().toString().isEmpty()|| Integer.parseInt(editPrice.getText().toString())<=0){
                                Toast.makeText(applicationContext, "Enter Valid Price", Toast.LENGTH_SHORT).show();
                            }
                            else {
                                i = Integer.parseInt(textQuantity.getText().toString());
                                i++;
                                //textQuantity.setText(position, quantity,String.valueOf(i));
                                dataListList.get(getAdapterPosition()).setQuantity(String.valueOf(i));
                                int price=Integer.parseInt(editPrice.getText().toString());
                                int sum=price*i;
                                dataListList.get(getAdapterPosition()).setItotal(String.valueOf(sum));
                                add();

                                notifyDataSetChanged();
                            }
                        }

                    }
                    else {
                        if (Integer.parseInt(dataListList2.get(getAdapterPosition()).getQuantity())>=30){
                            return;
                        }
                        else {
                            if (editPrice.getText().toString().isEmpty()|| Integer.parseInt(editPrice.getText().toString())<=0){
                                Toast.makeText(applicationContext, "Enter Valid Price", Toast.LENGTH_SHORT).show();
                            }
                            else {
                                i = Integer.parseInt(textQuantity.getText().toString());
                                i++;
                                //textQuantity.setText(position, quantity,String.valueOf(i));
                                dataListList2.get(getAdapterPosition()).setQuantity(String.valueOf(i));
                                int price=Integer.parseInt(editPrice.getText().toString());
                                int sum=price*i;
                                dataListList2.get(getAdapterPosition()).setItotal(String.valueOf(sum));
                                add();

                                notifyDataSetChanged();
                            }
                        }
                    }

                    break;
                case R.id.decrement_btn:
                    if (flag==1){
                        if (Integer.parseInt(dataListList.get(getAdapterPosition()).getQuantity())<=0){
                            return;
                        }else{
                            if(editPrice.getText().toString().isEmpty()|| Integer.parseInt(editPrice.getText().toString())<=0){
                                Toast.makeText(applicationContext, "Enter Valid Price", Toast.LENGTH_SHORT).show();
                            }
                            else{
                                i = Integer.parseInt(textQuantity.getText().toString());
                                i--;
                                //textQuantity.setText(String.valueOf(i));
                                //notifyItemChanged(getAdapterPosition());
                                dataListList.get(getAdapterPosition()).setQuantity(String.valueOf(i));
                                int price=Integer.parseInt(editPrice.getText().toString());
                                int sum=price*i;
                                dataListList.get(getAdapterPosition()).setItotal(String.valueOf(sum));
                                add();
                                notifyDataSetChanged();
                            }
                        }

                    }else {
                        if (Integer.parseInt(dataListList2.get(getAdapterPosition()).getQuantity())<=0){
                            return;
                        }else{
                            if(editPrice.getText().toString().isEmpty()|| Integer.parseInt(editPrice.getText().toString())<=0){
                                Toast.makeText(applicationContext, "Enter Valid Price", Toast.LENGTH_SHORT).show();
                            }
                            else{
                                i = Integer.parseInt(textQuantity.getText().toString());
                                i--;
                                //textQuantity.setText(String.valueOf(i));
                                //notifyItemChanged(getAdapterPosition());
                                dataListList2.get(getAdapterPosition()).setQuantity(String.valueOf(i));
                                int price=Integer.parseInt(editPrice.getText().toString());
                                int sum=price*i;
                                dataListList2.get(getAdapterPosition()).setItotal(String.valueOf(sum));
                                add();
                                notifyDataSetChanged();
                            }
                        }

                    }

                    break;
            }

        }
    }

    public void add() {
        if (flag==1){
            int totalPrice = 0;

            for (int i = 0; i<dataListList.size(); i++)
            {
                totalPrice += Integer.parseInt(dataListList.get(i).getItotal());
            }
            onImageClickListener.onSumClick(totalPrice);
        }

        else {
            int totalPrice = 0;

            for (int i = 0; i<dataListList2.size(); i++)
            {
                totalPrice += Integer.parseInt(dataListList2.get(i).getItotal());
            }
            onImageClickListener1.onSumClick(totalPrice);
        }
    }





}