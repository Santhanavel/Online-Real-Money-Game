package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
final class g implements Callable<Long> {
    private final /* synthetic */ SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f3635b;
    private final /* synthetic */ Long c;

    g(SharedPreferences sharedPreferences, String str, Long l) {
        this.a = sharedPreferences;
        this.f3635b = str;
        this.c = l;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Long call() throws Exception {
        return Long.valueOf(this.a.getLong(this.f3635b, this.c.longValue()));
    }
}
