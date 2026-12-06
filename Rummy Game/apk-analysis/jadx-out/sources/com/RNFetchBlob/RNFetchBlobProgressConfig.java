package com.RNFetchBlob;

/* JADX INFO: loaded from: classes.dex */
public class RNFetchBlobProgressConfig {
    private long a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1964b = 0;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1965e;

    enum ReportType {
        Upload,
        Download
    }

    RNFetchBlobProgressConfig(boolean z, int i, int i2, ReportType reportType) {
        this.c = -1;
        this.d = -1;
        this.f1965e = false;
        ReportType reportType2 = ReportType.Download;
        this.f1965e = z;
        this.d = i;
        this.c = i2;
    }

    public boolean a(float f) {
        int i = this.c;
        boolean z = false;
        boolean z2 = i <= 0 || f <= 0.0f || Math.floor((double) (f * ((float) i))) > ((double) this.f1964b);
        if (System.currentTimeMillis() - this.a > this.d && this.f1965e && z2) {
            z = true;
        }
        if (z) {
            this.f1964b++;
            this.a = System.currentTimeMillis();
        }
        return z;
    }
}
