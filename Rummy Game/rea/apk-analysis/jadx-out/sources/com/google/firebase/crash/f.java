package com.google.firebase.crash;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.crash.k;
import com.google.android.gms.internal.crash.m;
import com.google.android.gms.internal.crash.p;
import com.google.android.gms.internal.crash.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private final com.google.firebase.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4470b;

    f(com.google.firebase.h hVar) {
        this.f4470b = hVar.j();
        this.a = hVar;
    }

    public final k c() {
        p.a(this.f4470b);
        k kVarC = null;
        if (!p.a.e().booleanValue()) {
            Log.w("FirebaseCrash", "Crash reporting is disabled");
            return null;
        }
        try {
            m.b().a(this.f4470b);
            kVarC = m.b().c();
            String strValueOf = String.valueOf(m.b());
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 33);
            sb.append("FirebaseCrash reporting loaded - ");
            sb.append(strValueOf);
            Log.i("FirebaseCrash", sb.toString());
            return kVarC;
        } catch (zzp e2) {
            Log.e("FirebaseCrash", "Failed to load crash reporting", e2);
            com.google.android.gms.common.util.h.a(this.f4470b, e2);
            return kVarC;
        }
    }
}
