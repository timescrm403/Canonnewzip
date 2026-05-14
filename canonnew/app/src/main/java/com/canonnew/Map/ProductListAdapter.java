package com.canonnew.Map;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.HardwareList;

import java.util.List;

public class ProductListAdapter extends RecyclerView.Adapter<ProductListAdapter.ViewHolder>{

    private List<HardwareList.MaterialDetail> android;
    Context context;
    View.OnClickListener listener;


    public ProductListAdapter( Context context, List<HardwareList.MaterialDetail>android) {
        this.context=context;
        this.android = android;

       // this.listener = listener;
    }



    @Override
    public ProductListAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate( R.layout.product, viewGroup, false);
        return new ProductListAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProductListAdapter.ViewHolder holder, int i) {

        //holder.empid.setText( android.get( i ).getEmpid());
        holder.empname.setText( android.get( i ).getDescription());
      //  holder.linear.setTag(android.get( i ));
       // holder.linear.setOnClickListener(listener);
    }

    @Override
    public int getItemCount() {
        return android.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder{
        private TextView header,customerinfo,machineinfo,tx;
        private TextView empname;
        private TextView empid;
        private LinearLayout linear;
        public ViewHolder(View view) {
            super(view);

            //header = (TextView)view.findViewById(R.id.lblJobName);
            //customerinfo = (TextView)view.findViewById(R.id.lblType);
            //machineinfo = (TextView)view.findViewById(R.id.lblStatus);
            empname = view.findViewById(R.id.text3);
            empid = view.findViewById(R.id.empid);
            linear = view.findViewById(R.id.linear);
            //tx = (TextView)view.findViewById(R.id.btnChangeStatus);



        }
    }

}
