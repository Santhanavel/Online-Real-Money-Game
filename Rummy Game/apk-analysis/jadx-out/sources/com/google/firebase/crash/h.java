package com.google.firebase.crash;

import android.app.Application;
import android.util.Log;
import com.google.android.gms.internal.crash.k;
import com.google.android.gms.internal.crash.m;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
final class h implements Runnable {
    private final /* synthetic */ Future a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ long f4471b = 10000;
    private final /* synthetic */ j c;
    private final /* synthetic */ f d;

    h(f fVar, Future future, long j, j jVar) {
        this.d = fVar;
        this.a = future;
        this.c = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar;
        boolean z = true;
        try {
            kVar = (k) this.a.get(this.f4471b, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e2) {
            Log.e("FirebaseCrash", "Failed to load crash reporting in time", e2);
            this.a.cancel(true);
            kVar = null;
        }
        if (kVar == null) {
            this.c.h();
            return;
        }
        try {
            com.google.firebase.j jVarO = this.d.a.o();
            kVar.O1(com.google.android.gms.dynamic.b.x(this.d.f4470b), new com.google.android.gms.internal.crash.i(jVarO.c(), jVarO.b()));
            kVar.m0(new ArrayList());
            com.google.android.gms.common.api.internal.c.c((Application) this.d.f4470b.getApplicationContext());
            if (com.google.android.gms.common.api.internal.c.b().d()) {
                z = false;
            }
            kVar.l1(z);
            com.google.android.gms.common.api.internal.c.b().a(new i(this));
            String strValueOf = String.valueOf(m.b());
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 36);
            sb.append("FirebaseCrash reporting initialized ");
            sb.append(strValueOf);
            Log.i("FirebaseCrash", sb.toString());
            this.c.a(kVar);
        } catch (Exception e3) {
            Log.e("FirebaseCrash", "Failed to initialize crash reporting", e3);
            com.google.android.gms.common.util.h.a(this.d.f4470b, e3);
            this.c.h();
        }
    }
}
