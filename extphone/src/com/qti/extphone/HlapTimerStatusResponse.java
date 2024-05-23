/*
 * Copyright (c) 2024 Qualcomm Innovation Center, Inc. All rights reserved.
 * SPDX-License-Identifier: BSD-3-Clause-Clear
 */

package com.qti.extphone;

import android.os.Parcel;
import android.os.Parcelable;

public class HlapTimerStatusResponse implements Parcelable {
    private static final int DEF_VALUE = -1;
    private static final String TAG = "HlapTimerStatusResponse";

    int mHlapT2Timer;
    int mHlapT5Timer;
    int mHlapT6Timer;
    int mHlapT7Timer;
    int mHlapT9Timer;
    int mHlapT10Timer;

    public HlapTimerStatusResponse(int hlapT2Timer, int hlapT5Timer, int hlapT6Timer,
            int hlapT7Timer, int hlapT9Timer, int hlapT10Timer) {
        mHlapT2Timer = hlapT2Timer;
        mHlapT5Timer = hlapT5Timer;
        mHlapT6Timer = hlapT6Timer;
        mHlapT7Timer = hlapT7Timer;
        mHlapT9Timer = hlapT9Timer;
        mHlapT10Timer = hlapT10Timer;
    }

    public HlapTimerStatusResponse() {
        mHlapT2Timer = DEF_VALUE;
        mHlapT5Timer = DEF_VALUE;
        mHlapT6Timer = DEF_VALUE;
        mHlapT7Timer = DEF_VALUE;
        mHlapT9Timer = DEF_VALUE;
        mHlapT10Timer = DEF_VALUE;
    }

    public HlapTimerStatusResponse(Parcel in) {

        mHlapT2Timer = in.readInt();
        mHlapT5Timer = in.readInt();
        mHlapT6Timer = in.readInt();
        mHlapT7Timer = in.readInt();
        mHlapT9Timer = in.readInt();
        mHlapT10Timer = in.readInt();
    }

    public void setHlapT2Timer(int hlapT2Timer) {
        mHlapT2Timer = hlapT2Timer;
    }

    public int getHlapT2Timer() {
        return mHlapT2Timer;
    }

    public void setHlapT5Timer(int hlapT5Timer) {
        mHlapT5Timer = hlapT5Timer;
    }

    public int getHlapT5Timer() {
        return mHlapT5Timer;
    }

    public void setHlapT6Timer(int hlapT6Timer) {
        mHlapT6Timer = hlapT6Timer;
    }

    public int getHlapT6Timer() {
        return mHlapT6Timer;
    }

    public void setHlapT7Timer(int hlapT7Timer) {
        mHlapT7Timer = hlapT7Timer;
    }

    public int getHlapT7Timer() {
        return mHlapT7Timer;
    }

    public void setHlapT9Timer(int hlapT9Timer) {
        mHlapT9Timer = hlapT9Timer;
    }

    public int getHlapT9Timer() {
        return mHlapT9Timer;
    }

    public void setHlapT10Timer(int hlapT10Timer) {
        mHlapT10Timer = hlapT10Timer;
    }

    public int getHlapT10Timer() {
        return mHlapT10Timer;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(mHlapT2Timer);
        out.writeInt(mHlapT5Timer);
        out.writeInt(mHlapT6Timer);
        out.writeInt(mHlapT7Timer);
        out.writeInt(mHlapT9Timer);
        out.writeInt(mHlapT10Timer);
    }

    public static final Parcelable.Creator<HlapTimerStatusResponse> CREATOR = new Parcelable.Creator() {
        @Override
        public HlapTimerStatusResponse createFromParcel(Parcel in) {
            return new HlapTimerStatusResponse(in);
        }

        @Override
        public HlapTimerStatusResponse[] newArray(int size) {
            return new HlapTimerStatusResponse[size];
        }
    };

    public void readFromParcel(Parcel in) {
        mHlapT2Timer = in.readInt();
        mHlapT5Timer = in.readInt();
        mHlapT6Timer = in.readInt();
        mHlapT7Timer = in.readInt();
        mHlapT9Timer = in.readInt();
        mHlapT10Timer = in.readInt();
    }

    @Override
    public String toString() {
        return TAG + " : " + " HLAP T2 timer: " + mHlapT2Timer + "  HLAP T5 timer " + mHlapT5Timer +
                "  HLAP T6 timer " + mHlapT6Timer + "  HLAP T7 timer " + mHlapT7Timer +
                "  HLAP T9 timer " + mHlapT9Timer + "  HLAP T10 timer " + mHlapT10Timer;
    }
}