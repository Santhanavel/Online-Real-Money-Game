package com.google.android.play.core.assetpacks;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class u extends p1.c.a.d.a.a.c<AssetPackState> {
    private final k1 g;
    private final t0 h;
    private final com.google.android.play.core.internal.c1<j3> i;
    private final k0 j;
    private final w0 k;
    private final com.google.android.play.core.internal.c1<Executor> l;
    private final com.google.android.play.core.internal.c1<Executor> m;
    private final Handler n;

    u(Context context, k1 k1Var, t0 t0Var, com.google.android.play.core.internal.c1<j3> c1Var, w0 w0Var, k0 k0Var, com.google.android.play.core.internal.c1<Executor> c1Var2, com.google.android.play.core.internal.c1<Executor> c1Var3) {
        super(new com.google.android.play.core.internal.g("AssetPackServiceListenerRegistry"), new IntentFilter("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE"), context);
        this.n = new Handler(Looper.getMainLooper());
        this.g = k1Var;
        this.h = t0Var;
        this.i = c1Var;
        this.k = w0Var;
        this.j = k0Var;
        this.l = c1Var2;
        this.m = c1Var3;
    }

    @Override // p1.c.a.d.a.a.c
    protected final void a(Context context, Intent intent) {
        final Bundle bundleExtra = intent.getBundleExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE");
        if (bundleExtra == null) {
            this.a.b("Empty bundle received from broadcast.", new Object[0]);
            return;
        }
        ArrayList<String> stringArrayList = bundleExtra.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.size() != 1) {
            this.a.b("Corrupt bundle received from broadcast.", new Object[0]);
            return;
        }
        final AssetPackState assetPackStateD = AssetPackState.d(bundleExtra, stringArrayList.get(0), this.k, w.a);
        this.a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", assetPackStateD);
        PendingIntent pendingIntent = (PendingIntent) bundleExtra.getParcelable("confirmation_intent");
        if (pendingIntent != null) {
            this.j.a(pendingIntent);
        }
        this.m.a().execute(new Runnable(this, bundleExtra, assetPackStateD) { // from class: com.google.android.play.core.assetpacks.s
            private final u a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Bundle f4353b;
            private final AssetPackState c;

            {
                this.a = this;
                this.f4353b = bundleExtra;
                this.c = assetPackStateD;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.h(this.f4353b, this.c);
            }
        });
        this.l.a().execute(new Runnable(this, bundleExtra) { // from class: com.google.android.play.core.assetpacks.t
            private final u a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Bundle f4356b;

            {
                this.a = this;
                this.f4356b = bundleExtra;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.g(this.f4356b);
            }
        });
    }

    final void f(final AssetPackState assetPackState) {
        this.n.post(new Runnable(this, assetPackState) { // from class: com.google.android.play.core.assetpacks.r
            private final u a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AssetPackState f4348b;

            {
                this.a = this;
                this.f4348b = assetPackState;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(this.f4348b);
            }
        });
    }

    final /* synthetic */ void g(Bundle bundle) {
        if (this.g.d(bundle)) {
            this.h.a();
        }
    }

    final /* synthetic */ void h(Bundle bundle, AssetPackState assetPackState) {
        if (this.g.e(bundle)) {
            f(assetPackState);
            this.i.a().a();
        }
    }
}
