/*
 * Copyright (c) 2024 Qualcomm Innovation Center, Inc. All rights reserved.
 * SPDX-License-Identifier: BSD-3-Clause-Clear
 */

package com.qti.extphone;

import android.os.Parcel;
import android.os.Parcelable;

public class ECallLocationInfo implements Parcelable {
    private static final int DEF_VALUE = 0;
    private static final String TAG = "ECallLocationInfo";

    private int mLatitude;
    private int mLongitude;
    private byte mDirection; /**< Direction of travel in 2 degrees steps from magnetic north */
    private int mTimestamp; /**< Seconds elapsed since midnight 01.01.1970 UTC */

    public ECallLocationInfo(int latitude, int longitude, byte direction, int timestamp) {
        this.mLatitude = latitude;
        this.mLongitude = longitude;
        this.mDirection = direction;
        this.mTimestamp = timestamp;
    }

    public ECallLocationInfo() {
        mLatitude = DEF_VALUE;
        mLongitude = DEF_VALUE;
        mDirection = DEF_VALUE;
        mTimestamp = DEF_VALUE;
    }

    public ECallLocationInfo(Parcel in) {
        mLatitude = in.readInt();
        mLongitude = in.readInt();
        mDirection = in.readByte();
        mTimestamp = in.readInt();
    }

    public int getLatitude() {
        return mLatitude;
    }

    public void setLatitude(int latitude) {
        this.mLatitude = latitude;
    }

    public int getLongitude() {
        return mLongitude;
    }

    public void setLongitude(int longitude) {
        this.mLongitude = longitude;
    }

    public byte getDirection() {
        return mDirection;
    }

    public void setDirection(byte direction) {
        this.mDirection = direction;
    }

    public int getTimestamp() {
        return mTimestamp;
    }

    public void setTimestamp(int timestamp) {
        this.mTimestamp = timestamp;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(mLatitude);
        out.writeInt(mLongitude);
        out.writeByte(mDirection);
        out.writeInt(mTimestamp);
    }

    public static final Parcelable.Creator<ECallLocationInfo> CREATOR = new Parcelable.Creator() {
        @Override
        public ECallLocationInfo createFromParcel(Parcel in) {
            return new ECallLocationInfo(in);
        }

        @Override
        public ECallLocationInfo[] newArray(int size) {
            return new ECallLocationInfo[size];
        }
    };

    public void readFromParcel(Parcel in) {
        mLatitude = in.readInt();
        mLongitude = in.readInt();
        mDirection = in.readByte();
        mTimestamp = in.readInt();
    }

    @Override
    public String toString() {
        return "ECallLocationInfo{" +
                "mLatitude=" + mLatitude +
                ", mLongitude=" + mLongitude +
                ", mDirection=" + mDirection +
                ", mTimestamp=" + mTimestamp +
                '}';
    }

}

