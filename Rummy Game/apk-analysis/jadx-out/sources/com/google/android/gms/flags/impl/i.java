package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class i implements Callable<String> {
    private final /* synthetic */ SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f3636b;
    private final /* synthetic */ String c;

    i(SharedPreferences sharedPreferences, String str, String str2) {
        this.a = sharedPreferences;
        this.f3636b = str;
        this.c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return this.a.getString(this.f3636b, this.c);
    }
}
