package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: compiled from: CreationContextFactory.java */
/* JADX INFO: loaded from: classes2.dex */
class h {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.a0.a f3318b;
    private final com.google.android.datatransport.runtime.a0.a c;

    h(Context context, com.google.android.datatransport.runtime.a0.a aVar, com.google.android.datatransport.runtime.a0.a aVar2) {
        this.a = context;
        this.f3318b = aVar;
        this.c = aVar2;
    }

    g a(String str) {
        return g.a(this.a, this.f3318b, this.c, str);
    }
}
