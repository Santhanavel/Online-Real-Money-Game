package com.google.firebase.perf.f.b;

import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.remoteconfig.s;

/* JADX INFO: compiled from: FirebasePerformanceModule.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final com.google.firebase.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.installations.h f4826b;
    private final com.google.firebase.m.b<s> c;
    private final com.google.firebase.m.b<com.google.android.datatransport.f> d;

    public a(com.google.firebase.h hVar, com.google.firebase.installations.h hVar2, com.google.firebase.m.b<s> bVar, com.google.firebase.m.b<com.google.android.datatransport.f> bVar2) {
        this.a = hVar;
        this.f4826b = hVar2;
        this.c = bVar;
        this.d = bVar2;
    }

    com.google.firebase.perf.config.d a() {
        return com.google.firebase.perf.config.d.g();
    }

    com.google.firebase.h b() {
        return this.a;
    }

    com.google.firebase.installations.h c() {
        return this.f4826b;
    }

    com.google.firebase.m.b<s> d() {
        return this.c;
    }

    RemoteConfigManager e() {
        return RemoteConfigManager.getInstance();
    }

    SessionManager f() {
        return SessionManager.getInstance();
    }

    com.google.firebase.m.b<com.google.android.datatransport.f> g() {
        return this.d;
    }
}
