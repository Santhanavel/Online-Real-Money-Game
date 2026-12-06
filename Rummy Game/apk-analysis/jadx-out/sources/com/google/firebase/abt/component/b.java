package com.google.firebase.abt.component;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AbtComponent.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final Map<String, com.google.firebase.abt.b> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4432b;
    private final com.google.firebase.m.b<com.google.firebase.analytics.a.a> c;

    protected b(Context context, com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar) {
        this.f4432b = context;
        this.c = bVar;
    }

    protected com.google.firebase.abt.b a(String str) {
        return new com.google.firebase.abt.b(this.f4432b, this.c, str);
    }

    public synchronized com.google.firebase.abt.b b(String str) {
        if (!this.a.containsKey(str)) {
            this.a.put(str, a(str));
        }
        return this.a.get(str);
    }
}
