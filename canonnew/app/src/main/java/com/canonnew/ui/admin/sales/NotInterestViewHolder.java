package com.canonnew.ui.admin.sales;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.NotInterest;

public class NotInterestViewHolder extends RecyclerView.ViewHolder {
    private TextView Appointmentid;
    private TextView Customerinfo;
    private TextView Status;
    private TextView CallDate;
    private TextView Commitedon;
    public NotInterestViewHolder(View itemView) {
        super(itemView);
        Appointmentid = itemView.findViewById(R.id.appid);
        Customerinfo = itemView.findViewById(R.id.customerinfo);
        Status = itemView.findViewById(R.id.status);
        CallDate = itemView.findViewById(R.id.calldate);
        Commitedon = itemView.findViewById(R.id.commiton);
    }
    public void onBind(NotInterest.NotInterestAppoinment callBackAppoinment, View.OnClickListener listener) {
        if (callBackAppoinment != null) {
            Appointmentid.setText(callBackAppoinment.getAppointmentId());
            Customerinfo.setText(callBackAppoinment.getCustomerInfo());
            Status.setText(callBackAppoinment.getSubstatus());
            CallDate.setText(callBackAppoinment.getCallDate());
            Commitedon.setText(callBackAppoinment.getCommittedon());
            /*try {
                if(callBackAppoinment.getReason().equals("")){
                    Status.setText(callBackAppoinment.getSubstatus());
                }else{
                    Status.setText(callBackAppoinment.getSubstatus()+","+"Reason : "+callBackAppoinment.getReason());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }*/
              /* linear.setTag(jobinfo);
               linear.setOnClickListener(listener);
   */
        }
    }
}
