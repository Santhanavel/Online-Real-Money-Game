package com.google.firebase.crashlytics;

import android.os.Bundle;
import java.util.Locale;

/* JADX INFO: compiled from: CrashlyticsAnalyticsListener.java */
/* JADX INFO: loaded from: classes2.dex */
class f implements com.google.firebase.analytics.a.a.b {
    private com.google.firebase.crashlytics.h.h.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.firebase.crashlytics.h.h.b f4474b;

    f() {
    }

    private static void b(com.google.firebase.crashlytics.h.h.b bVar, String str, Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.l(str, bundle);
    }

    private void c(String str, Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.a : this.f4474b, str, bundle);
    }

    @Override // com.google.firebase.analytics.a.a.b
    public void a(int i, Bundle bundle) {
        String string;
        com.google.firebase.crashlytics.h.f.f().i(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public void d(com.google.firebase.crashlytics.h.h.b bVar) {
        this.f4474b = bVar;
    }

    public void e(com.google.firebase.crashlytics.h.h.b bVar) {
        this.a = bVar;
    }
}
