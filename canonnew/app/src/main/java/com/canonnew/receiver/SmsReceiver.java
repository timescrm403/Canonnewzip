package com.canonnew.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.util.Log;

import com.canonnew.util.BundleKeys;


/**
 * Created by Madhavan on 8/17/2017.
 */

public class SmsReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        Bundle data  = intent.getExtras();

        Object[] pdus = (Object[]) data.get("pdus");

        for(int i=0;i<pdus.length;i++){
            SmsMessage smsMessage = SmsMessage.createFromPdu((byte[]) pdus[i]);

            String sender = smsMessage.getDisplayOriginatingAddress();
            Log.e("SENDER","test"+sender);
            //You must check here if the sender is your provider and not another one with same text.
            if (sender.contains("TIMESS")){
                String messageBody = smsMessage.getMessageBody();

                //Pass on the text to our listener.
                Intent otpIntent = new Intent();
                otpIntent.setAction(BundleKeys.otpVerify);
                otpIntent.putExtra(BundleKeys.otpMsg, messageBody);
                context.sendBroadcast(otpIntent);
            }
        }

    }


}
