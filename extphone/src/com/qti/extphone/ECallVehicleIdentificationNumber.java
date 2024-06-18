/*
 * Copyright (c) 2024 Qualcomm Innovation Center, Inc. All rights reserved.
 * SPDX-License-Identifier: BSD-3-Clause-Clear
 */

package com.qti.extphone;

import android.os.Parcel;
import android.os.Parcelable;

public class ECallVehicleIdentificationNumber implements Parcelable {
    private static final String DEF_VALUE = "";
    private static final String TAG = "ECallVehicleIdentificationNumber";

    private String mIsoWmi;              /**< World Manufacturer Index (WMI) */
    private String mIsoVds;              /**< Vehicle Type Descriptor (VDS) */
    private String mIsoVisModelyear;     /**< Model year from Vehicle Identifier Section (VIS) */
    private String mIsoVisSeqPlant;      /**< Plant code + sequential number from VIS */

    public ECallVehicleIdentificationNumber(String wmi, String vds, String visYear,
            String seqPlant) {
        this.mIsoWmi = wmi;
        this.mIsoVds = vds;
        this.mIsoVisModelyear = visYear;
        this.mIsoVisSeqPlant = seqPlant;
    }

    public ECallVehicleIdentificationNumber() {
        mIsoWmi = DEF_VALUE;
        mIsoVds = DEF_VALUE;
        mIsoVisModelyear = DEF_VALUE;
        mIsoVisSeqPlant = DEF_VALUE;
    }

    public ECallVehicleIdentificationNumber(Parcel in) {
        mIsoWmi = in.readString();
        mIsoVds = in.readString();
        mIsoVisModelyear = in.readString();
        mIsoVisSeqPlant = in.readString();
    }

    public String getIsoWmi() {
        return mIsoWmi;
    }

    public void setIsoWmi(String wmi) {
        this.mIsoWmi = wmi;
    }

    public String getIsoVds() {
        return mIsoVds;
    }

    public void setIsoVds(String vds) {
        this.mIsoVds = vds;
    }

    public String getIsoVisModelyear() {
        return mIsoVisModelyear;
    }

    public void setIsoVisModelyear(String visYear) {
        this.mIsoVisModelyear = visYear;
    }

    public String getIsoVisSeqPlant() {
        return mIsoVisSeqPlant;
    }

    public void setIsoVisSeqPlant(String seqPlant) {
        this.mIsoVisSeqPlant = seqPlant;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(mIsoWmi);
        out.writeString(mIsoVds);
        out.writeString(mIsoVisModelyear);
        out.writeString(mIsoVisSeqPlant);
    }

    public static final Parcelable.Creator<ECallVehicleIdentificationNumber> CREATOR =
              new Parcelable.Creator() {
        @Override
        public ECallVehicleIdentificationNumber createFromParcel(Parcel in) {
            return new ECallVehicleIdentificationNumber(in);
        }

        @Override
        public ECallVehicleIdentificationNumber[] newArray(int size) {
            return new ECallVehicleIdentificationNumber[size];
        }
    };

    public void readFromParcel(Parcel in) {
        mIsoWmi = in.readString();
        mIsoVds = in.readString();
        mIsoVisModelyear = in.readString();
        mIsoVisSeqPlant = in.readString();
    }

    @Override
    public String toString() {
        return "ECallVehicleIdentificationNumber{" +
                "mIsoWmi=" + mIsoWmi +
                ", mIsoVds=" + mIsoVds +
                ", mIsoVisModelyear=" + mIsoVisModelyear +
                ", mIsoVisSeqPlant=" + mIsoVisSeqPlant +
                '}';
    }

}

