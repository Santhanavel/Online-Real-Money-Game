package com.google.firebase.perf;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.f;
import com.google.firebase.h;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.h.k;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.remoteconfig.s;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: FirebasePerformance.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f4809e = com.google.firebase.perf.g.a.e();
    private final Map<String, String> a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.config.d f4810b;
    private final com.google.firebase.perf.util.b c;
    private Boolean d;

    b(h hVar, com.google.firebase.m.b<s> bVar, com.google.firebase.installations.h hVar2, com.google.firebase.m.b<f> bVar2, RemoteConfigManager remoteConfigManager, com.google.firebase.perf.config.d dVar, SessionManager sessionManager) {
        this.d = null;
        if (hVar == null) {
            this.d = Boolean.FALSE;
            this.f4810b = dVar;
            this.c = new com.google.firebase.perf.util.b(new Bundle());
            return;
        }
        k.e().l(hVar, hVar2, bVar2);
        Context contextJ = hVar.j();
        this.c = a(contextJ);
        remoteConfigManager.setFirebaseRemoteConfigProvider(bVar);
        this.f4810b = dVar;
        dVar.P(this.c);
        this.f4810b.N(contextJ);
        sessionManager.setApplicationContext(contextJ);
        this.d = dVar.i();
        if (f4809e.h() && d()) {
            f4809e.f(String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", com.google.firebase.perf.g.b.b(hVar.o().g(), contextJ.getPackageName())));
        }
    }

    private static com.google.firebase.perf.util.b a(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e2) {
            Log.d("isEnabled", "No perf enable meta data found " + e2.getMessage());
            bundle = null;
        }
        return bundle != null ? new com.google.firebase.perf.util.b(bundle) : new com.google.firebase.perf.util.b();
    }

    public static b c() {
        return (b) h.l().h(b.class);
    }

    public Map<String, String> b() {
        return new HashMap(this.a);
    }

    public boolean d() {
        Boolean bool = this.d;
        return bool != null ? bool.booleanValue() : h.l().u();
    }
}
