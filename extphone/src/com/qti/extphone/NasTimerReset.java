/*
 * Copyright (c) 2024 Qualcomm Innovation Center, Inc. All rights reserved.
 * SPDX-License-Identifier: BSD-3-Clause-Clear
 */

package com.qti.extphone;

import android.os.Parcel;
import android.os.Parcelable;

/**
 *  Class to store param for NasTimerReset API
 *  mNasTimerForReset : Contains which timer to be reset
 *  mTimerDuration : Duration to which the timer must be reset
 */

public class NasTimerReset implements Parcelable {
    private static final int DEF_VALUE = -1;
    private static final String TAG = "NasTimerReset";

    int mNasTimerForReset;
    int mTimerDuration;

    public NasTimerReset(int nasTimerForReset, int timerDuration) {
        mNasTimerForReset = nasTimerForReset;
        mTimerDuration = timerDuration;
    }

    public NasTimerReset() {
        mNasTimerForReset = DEF_VALUE;
        mTimerDuration = DEF_VALUE;
    }

    public NasTimerReset(Parcel in) {
        mNasTimerForReset = in.readInt();
        mTimerDuration = in.readInt();
    }

    /** Set the NAS timer to be reset. */
    public void setNasTimerForReset(int nasTimerForReset) {
        mNasTimerForReset = nasTimerForReset;
    }

    /** Returns the NAS timer to be reset. */
    public int getNasTimerForReset() {
        return mNasTimerForReset;
    }

    /** Set the NAS timers duration value. */
    public void setNasTimerDuration(int timerDuration) {
        mTimerDuration = timerDuration;
    }

    /** Returns the NAS timers duration. */
    public int getNasTimerDuration() {
        return mTimerDuration;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(mNasTimerForReset);
        out.writeInt(mTimerDuration);
    }

    /**
     * @see Parcelable.Creator
     */
    public static final Parcelable.Creator<NasTimerReset> CREATOR = new Parcelable.Creator() {
        @Override
        public NasTimerReset createFromParcel(Parcel in) {
            return new NasTimerReset(in);
        }

        @Override
        public NasTimerReset[] newArray(int size) {
            return new NasTimerReset[size];
        }
    };

    public void readFromParcel(Parcel in) {
        mNasTimerForReset = in.readInt();
        mTimerDuration = in.readInt();
    }

    /** Returns the timer and its duration in String format. */
    @Override
    public String toString() {
        return TAG + " : " + " Timer: " + mNasTimerForReset + " Duration:" + mTimerDuration;
    }
}
