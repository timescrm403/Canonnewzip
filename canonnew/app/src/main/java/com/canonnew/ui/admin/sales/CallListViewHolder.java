package com.canonnew.ui.admin.sales;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;

import com.canonnew.R;
import com.canonnew.model.CallLater;

public class CallListViewHolder extends RecyclerView.ViewHolder {

    private TextView Appointmentid;
    private TextView Customerinfo;
    private TextView Status;
    private TextView CallDate;
    private TextView Followup;
    private TextView btnChangeStatus;


    public CallListViewHolder(View itemView) {
        super(itemView);
        Appointmentid = itemView.findViewById(R.id.appid);
        Customerinfo = itemView.findViewById(R.id.customerinfo);
        Status = itemView.findViewById(R.id.status);
        CallDate = itemView.findViewById(R.id.calldate);
        Followup = itemView.findViewById(R.id.followup);
        btnChangeStatus = itemView.findViewById(R.id.btnChangeStatus);

    }

    public void onBind(CallLater.CallBackAppoinment callBackAppoinment, View.OnClickListener listener) {

        if (callBackAppoinment != null) {
            Appointmentid.setText(callBackAppoinment.getAppointmentId());
            Customerinfo.setText(callBackAppoinment.getCustomerInfo());
             Status.setText(callBackAppoinment.getCustomerFeedBack());
            CallDate.setText(callBackAppoinment.getCallDate());
            Followup.setText(callBackAppoinment.getAttendedby());
            btnChangeStatus.setTag(callBackAppoinment);
            btnChangeStatus.setOnClickListener(listener);

           /* try {
                if(callBackAppoinment.getReason().equals("")){
                    Status.setText(callBackAppoinment.getSubstatus());
                }else{
                    Status.setText(callBackAppoinment.getSubstatus()+","+"Reason : "+callBackAppoinment.getReason());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }*/






        }

    }
}