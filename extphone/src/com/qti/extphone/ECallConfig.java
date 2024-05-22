/*
 * Copyright (c) 2024 Qualcomm Innovation Center, Inc. All rights reserved.
 * SPDX-License-Identifier: BSD-3-Clause-Clear
 */
package com.qti.extphone;

import android.os.Parcel;
import android.os.Parcelable;

public class ECallConfig implements Parcelable {
    private static final int DEF_VALUE = -1;
    private static final String TAG = "ECallConfig";

    int mMuteRxAudio;    /*  Mute the local audio device during MSD transmission */
    int mNumType;    /* Decides which number needs to be dialed when an eCall is initiated */
    String mOverriddenNum;    /* User configured/overridden number that will be dialed for eCall */
    int mUseCannedMsd;    /* Use the pre-defined MSD in modem for eCall */
    int mGnssUpdateInterval;    /* Time interval at which modem updates the GNSS information */
    int mT2Timer;    /* Cleardown timer */
    int mT7Timer;    /* Session timer */
    int mT9Timer;    /* Callback timer */
    int mEcallUsimSlotId;    /* Ecall sim slot id */
    int mMsdVersion;    /* MSD version to be used by modem when it internally generates MSD */

    public ECallConfig(int muteRxAudio, int numType, int cannedMsd,
                               String overriddenNum, int gnssUpdateInterval,
                               int t2Timer, int t7Timer,
                               int t9Timer, int ecallUsimSlotId,
                               int msdVersion) {
        this.mMuteRxAudio = muteRxAudio;
        this.mNumType = numType;
        this.mUseCannedMsd = cannedMsd;
        this.mOverriddenNum = overriddenNum;
        this.mGnssUpdateInterval = gnssUpdateInterval;
        this.mT2Timer = t2Timer;
        this.mT7Timer = t7Timer;
        this.mT9Timer = t9Timer;
        this.mEcallUsimSlotId = ecallUsimSlotId;
        this.mMsdVersion = msdVersion;
    }

    public ECallConfig() {
        mMuteRxAudio = DEF_VALUE;
        mNumType = DEF_VALUE;
        mUseCannedMsd = DEF_VALUE;
        mOverriddenNum = "";
        mGnssUpdateInterval = DEF_VALUE;
        mT2Timer = DEF_VALUE;
        mT7Timer = DEF_VALUE;
        mT9Timer = DEF_VALUE;
        mEcallUsimSlotId = DEF_VALUE;
        mMsdVersion = DEF_VALUE;
    }

    public ECallConfig(Parcel in) {
        mMuteRxAudio = in.readInt();
        mNumType = in.readInt();
        mUseCannedMsd = in.readInt();
        mOverriddenNum = in.readString();
        mGnssUpdateInterval = in.readInt();
        mT2Timer = in.readInt();
        mT7Timer = in.readInt();
        mT9Timer = in.readInt();
        mEcallUsimSlotId = in.readInt();
        mMsdVersion = in.readInt();
    }

    public int getMuteRxAudio() {
        return mMuteRxAudio;
    }

    public void setMuteRxAudio(int muteRxAudio) {
        this.mMuteRxAudio = muteRxAudio;
    }

    public int getNumType() {
        return mNumType;
    }

    public void setNumType(int numType) {
        this.mNumType = numType;
    }

    public int getUseCannedMsd() {
        return mUseCannedMsd;
    }

    public void setUseCannedMsd(int cannedMsd) {
        this.mUseCannedMsd = cannedMsd;
    }

    public String getOverriddenNum() {
        return mOverriddenNum;
    }

    public void setOverriddenNum(String overriddenNum) {
        this.mOverriddenNum = overriddenNum;
    }

    public int getGnssUpdateInterval() {
        return mGnssUpdateInterval;
    }

    public void setGnssUpdateInterval(int gnssUpdateInterval) {
        this.mGnssUpdateInterval = gnssUpdateInterval;
    }

    public int getT2TimerVal() {
        return mT2Timer;
    }

    public void setT2TimerVal(int t2Timer) {
        this.mT2Timer = t2Timer;
    }

    public int getT7TimerVal() {
        return mT7Timer;
    }

    public void setT7TimerVal(int t7Timer) {
        this.mT7Timer = t7Timer;
    }

    public int getT9TimerVal() {
        return mT9Timer;
    }

    public void setT9TimerVal(int T7Timer) {
        this.mT9Timer = T7Timer;
    }

    public int getEcallUsimSlotId() {
        return mEcallUsimSlotId;
    }

    public void setEcallUsimSlotId(int ecallUsimSlotId) {
        this.mEcallUsimSlotId = ecallUsimSlotId;
    }

    public int getMsdVersion() {
        return mMsdVersion;
    }

    public void setMsdVersion(int msdVersion) {
        this.mMsdVersion = msdVersion;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(mMuteRxAudio);
        out.writeInt(mNumType);
        out.writeInt(mUseCannedMsd);
        out.writeString(mOverriddenNum);
        out.writeInt(mGnssUpdateInterval);
        out.writeInt(mT2Timer);
        out.writeInt(mT7Timer);
        out.writeInt(mT9Timer);
        out.writeInt(mEcallUsimSlotId);
        out.writeInt(mMsdVersion);
    }

    public static final Parcelable.Creator<ECallConfig> CREATOR = new Parcelable.Creator() {

        @Override
        public ECallConfig createFromParcel(Parcel in) {
            return new ECallConfig(in);
        }

        @Override
        public ECallConfig[] newArray(int size) {
            return new ECallConfig[size];
        }
    };

    public void readFromParcel(Parcel in) {
        mMuteRxAudio = in.readInt();
        mNumType = in.readInt();
        mUseCannedMsd = in.readInt();
        mOverriddenNum = in.readString();
        mGnssUpdateInterval = in.readInt();
        mT2Timer = in.readInt();
        mT7Timer = in.readInt();
        mT9Timer = in.readInt();
        mEcallUsimSlotId = in.readInt();
        mMsdVersion = in.readInt();
    }

    @Override
    public String toString() {
        return "ECallConfig{" +
                "mMuteRxAudio=" + mMuteRxAudio +
                ", mNumType=" + mNumType +
                ", mUseCannedMsd=" + mUseCannedMsd +
                ", mOverriddenNum='" + mOverriddenNum + '\'' +
                ", mGnssUpdateInterval=" + mGnssUpdateInterval +
                ", mTestOnlyCallbackTimerMs=" + mT9Timer +
                ", mTestOnlyCallCleardownTimerMs=" + mT2Timer +
                ", mTestOnlySessionTimerMs=" + mT7Timer +
                ", mEcallUsimSlotId=" + mEcallUsimSlotId +
                ", mMsdVersion=" + mMsdVersion +
                '}';
    }
}
