package com.mixpanel.android.mpmetrics;

import android.content.Context;

/* JADX INFO: compiled from: DecideMessages.java */
/* JADX INFO: loaded from: classes2.dex */
class d {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5051b;
    private Boolean c;
    private final Context d;

    public d(Context context, String str) {
        this.d = context;
        this.f5051b = str;
    }

    public synchronized String a() {
        return this.a;
    }

    public String b() {
        return this.f5051b;
    }

    public Boolean c() {
        return this.c;
    }

    public synchronized void d(boolean z) {
        if (this.c == null && !z) {
            MPDbAdapter.s(this.d).m(this.f5051b);
        }
        this.c = Boolean.valueOf(z);
    }

    public synchronized void e(String str) {
        this.a = str;
    }

    public boolean f() {
        if (c() == null) {
            return true;
        }
        return c().booleanValue();
    }
}
