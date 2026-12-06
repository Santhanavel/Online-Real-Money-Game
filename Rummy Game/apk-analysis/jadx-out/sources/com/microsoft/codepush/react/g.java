package com.microsoft.codepush.react;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;

/* JADX INFO: compiled from: DownloadProgress.java */
/* JADX INFO: loaded from: classes2.dex */
class g {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5036b;

    public g(long j, long j2) {
        this.a = j;
        this.f5036b = j2;
    }

    public WritableMap a() {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        long j = this.a;
        if (j < 2147483647L) {
            writableNativeMap.putInt("totalBytes", (int) j);
            writableNativeMap.putInt("receivedBytes", (int) this.f5036b);
        } else {
            writableNativeMap.putDouble("totalBytes", j);
            writableNativeMap.putDouble("receivedBytes", this.f5036b);
        }
        return writableNativeMap;
    }

    public boolean b() {
        return this.a == this.f5036b;
    }
}
