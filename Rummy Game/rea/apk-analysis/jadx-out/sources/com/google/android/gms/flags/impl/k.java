package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class k implements Callable<SharedPreferences> {
    private final /* synthetic */ Context a;

    k(Context context) {
        this.a = context;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ SharedPreferences call() throws Exception {
        return this.a.getSharedPreferences("google_sdk_flags", 0);
    }
}
