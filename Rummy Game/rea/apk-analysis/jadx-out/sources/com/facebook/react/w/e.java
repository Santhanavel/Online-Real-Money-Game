package com.facebook.react.w;

/* JADX INFO: compiled from: NoRetryPolicy.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements d {
    public static final e a = new e();

    private e() {
    }

    @Override // com.facebook.react.w.d
    public d a() {
        throw new IllegalStateException("Should not update as canRetry is: " + b());
    }

    @Override // com.facebook.react.w.d
    public boolean b() {
        return false;
    }

    @Override // com.facebook.react.w.d
    public d copy() {
        return this;
    }
}
