package com.canonnew.ui.joblist.adapter;

import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.helper.OnImageClickListener;
import com.canonnew.model.QuotationList;


import java.util.List;

public class QuotationAdapter extends RecyclerView.Adapter<QuotationAdapter.MyViewHolder> {

    // private List<Movie> moviesList;
    private List<QuotationList> quotationList;
    public OnImageClickListener onImageClickListener;
    private List<QuotationList> quotationList1;

    private int flag = 0;

    public class MyViewHolder extends RecyclerView.ViewHolder {
        public TextView txtModel,txtHsn,txtQty,txtRate,txtTotalBasic,txtGst,txtTaxAmount,txtTotalAmount;
        public ImageView cancelImg;

        public MyViewHolder(View view) {
            super(view);
            txtModel = (TextView) view.findViewById(R.id.model);
            txtHsn = (TextView) view.findViewById(R.id.hsn);
            txtQty = (TextView) view.findViewById(R.id.qty);
            txtRate = (TextView) view.findViewById(R.id.rate);

            txtTotalBasic = (TextView) view.findViewById(R.id.totbasic);
            txtGst = (TextView) view.findViewById(R.id.gst);
            txtTaxAmount = (TextView) view.findViewById(R.id.taxamount);
            txtTotalAmount = (TextView) view.findViewById(R.id.totalamount);

            cancelImg = (ImageView) view.findViewById(R.id.cancel);

        }
    }


    public QuotationAdapter( List<QuotationList> quotationList,OnImageClickListener listener,List<QuotationList> quotationList1,int flag) {
        this.quotationList=quotationList;
        this.onImageClickListener=listener;
        this.quotationList1=quotationList1;
        this.flag = flag;

    }

    @Override
    public QuotationAdapter.MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.quotation_list_row, parent, false);
        return new QuotationAdapter.MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(QuotationAdapter.MyViewHolder holder, int position) {

        if (flag == 1){

            holder.txtModel.setText(quotationList.get(position).getmodel());
            holder.txtHsn.setText(quotationList.get(position).gethsn());
            holder.txtQty.setText(quotationList.get(position).getquantity());
            holder.txtRate.setText(quotationList.get(position).getprice());

            holder.txtTotalBasic.setText(quotationList.get(position).gettotalBasic());
            holder.txtGst.setText(quotationList.get(position).getgst());
            holder.txtTaxAmount.setText(quotationList.get(position).gettaxAmount());
            holder.txtTotalAmount.setText(quotationList.get(position).gettotalAmount());

            holder.cancelImg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    //  onImageClickListener.onImageClick(dataListList.get(position).getTitle().toString(),dataListList.get(position).getCodePos());

                    quotationList.remove(position);
                    // dataListList.notify();
                    // add();
                    onImageClickListener.onSumClick(flag);

                    notifyItemRemoved(position);

                    notifyItemRangeChanged(position,quotationList.size());

                }
            });

        }

        if (flag == 2){

            holder.txtModel.setText(quotationList1.get(position).getmodel());
            holder.txtHsn.setText(quotationList1.get(position).gethsn());
            holder.txtQty.setText(quotationList1.get(position).getquantity());
            holder.txtRate.setText(quotationList1.get(position).getprice());

            holder.txtTotalBasic.setText(quotationList1.get(position).gettotalBasic());
            holder.txtGst.setText(quotationList1.get(position).getgst());
            holder.txtTaxAmount.setText(quotationList1.get(position).gettaxAmount());
            holder.txtTotalAmount.setText(quotationList1.get(position).gettotalAmount());

           holder.cancelImg.setVisibility(View.GONE);

        }


    }

    @Override
    public int getItemCount() {

        if (flag == 1) {
            return quotationList.size();
        } else {
            return quotationList1.size();
        }
    }



}
