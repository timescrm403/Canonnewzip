package com.canonnew.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.gson.annotations.SerializedName;

import java.util.List;



public class MachineList {

    @SerializedName("MachineInfo")
    public List<MachineInfo> MachineInfo;

    public static class MachineInfo implements Parcelable{
        @SerializedName("CustomerId")
        public String CustomerId;
        @SerializedName("MachineId")
        public String MachineId;
        @SerializedName("MachineInfo")
        public String MachineInfo;

        protected MachineInfo(Parcel in) {
            CustomerId = in.readString();
            MachineId = in.readString();
            MachineInfo = in.readString();
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(CustomerId);
            dest.writeString(MachineId);
            dest.writeString(MachineInfo);
        }

        @Override
        public int describeContents() {
            return 0;
        }

        public static final Creator<MachineInfo> CREATOR = new Creator<MachineInfo>() {
            @Override
            public MachineInfo createFromParcel(Parcel in) {
                return new MachineInfo(in);
            }

            @Override
            public MachineInfo[] newArray(int size) {
                return new MachineInfo[size];
            }
        };
    }
}
