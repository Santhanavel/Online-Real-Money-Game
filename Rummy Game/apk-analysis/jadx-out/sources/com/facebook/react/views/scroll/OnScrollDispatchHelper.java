package com.facebook.react.views.scroll;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class OnScrollDispatchHelper {
    private static final int MIN_EVENT_SEPARATION_MS = 10;
    private int mPrevX = RecyclerView.UNDEFINED_DURATION;
    private int mPrevY = RecyclerView.UNDEFINED_DURATION;
    private float mXFlingVelocity = 0.0f;
    private float mYFlingVelocity = 0.0f;
    private long mLastScrollEventTimeMs = -11;

    public float getXFlingVelocity() {
        return this.mXFlingVelocity;
    }

    public float getYFlingVelocity() {
        return this.mYFlingVelocity;
    }

    public boolean onScrollChanged(int i, int i2) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z = (jUptimeMillis - this.mLastScrollEventTimeMs <= 10 && this.mPrevX == i && this.mPrevY == i2) ? false : true;
        long j = this.mLastScrollEventTimeMs;
        if (jUptimeMillis - j != 0) {
            this.mXFlingVelocity = (i - this.mPrevX) / (jUptimeMillis - j);
            this.mYFlingVelocity = (i2 - this.mPrevY) / (jUptimeMillis - j);
        }
        this.mLastScrollEventTimeMs = jUptimeMillis;
        this.mPrevX = i;
        this.mPrevY = i2;
        return z;
    }
}
