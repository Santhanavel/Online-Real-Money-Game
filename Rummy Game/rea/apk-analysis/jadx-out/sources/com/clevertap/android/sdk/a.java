package com.clevertap.android.sdk;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.clevertap.android.sdk.inapp.InAppController;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ActivityLifeCycleManager.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    private final AnalyticsManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.events.a f2464b;
    private final d c;
    private final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f2465e;
    private final s f;
    private final InAppController g;
    private final com.clevertap.android.sdk.pushnotification.k h;
    private final f0 i;

    /* JADX INFO: renamed from: com.clevertap.android.sdk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActivityLifeCycleManager.java */
    class CallableC0142a implements Callable<Void> {
        CallableC0142a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (a.this.f.B() || !a.this.f.A()) {
                return null;
            }
            a.this.g();
            return null;
        }
    }

    /* JADX INFO: compiled from: ActivityLifeCycleManager.java */
    class b implements InstallReferrerStateListener {
        final /* synthetic */ InstallReferrerClient a;

        b(InstallReferrerClient installReferrerClient) {
            this.a = installReferrerClient;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
            if (a.this.f.B()) {
                return;
            }
            a.this.g();
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i) {
            if (i != 0) {
                if (i == 1) {
                    a.this.d.m().f(a.this.d.d(), "Install Referrer data not set, connection to Play Store unavailable");
                    return;
                } else {
                    if (i != 2) {
                        return;
                    }
                    a.this.d.m().f(a.this.d.d(), "Install Referrer data not set, API not supported by Play Store on device");
                    return;
                }
            }
            try {
                ReferrerDetails installReferrer = this.a.getInstallReferrer();
                String installReferrer2 = installReferrer.getInstallReferrer();
                a.this.f.a0(installReferrer.getReferrerClickTimestampSeconds());
                a.this.f.H(installReferrer.getInstallBeginTimestampSeconds());
                a.this.a.M(installReferrer2);
                a.this.f.T(true);
                a.this.d.m().f(a.this.d.d(), "Install Referrer data set [Referrer URL-" + installReferrer2 + "]");
            } catch (RemoteException e2) {
                a.this.d.m().f(a.this.d.d(), "Remote exception caused by Google Play Install Referrer library - " + e2.getMessage());
                this.a.endConnection();
                a.this.f.T(false);
            } catch (NullPointerException e3) {
                a.this.d.m().f(a.this.d.d(), "Install referrer client null pointer exception caused by Google Play Install Referrer library - " + e3.getMessage());
                this.a.endConnection();
                a.this.f.T(false);
            }
        }
    }

    a(Context context, n nVar, AnalyticsManager analyticsManager, s sVar, f0 f0Var, com.clevertap.android.sdk.pushnotification.k kVar, d dVar, InAppController inAppController, com.clevertap.android.sdk.events.a aVar) {
        this.f2465e = context;
        this.d = nVar;
        this.a = analyticsManager;
        this.f = sVar;
        this.i = f0Var;
        this.h = kVar;
        this.c = dVar;
        this.g = inAppController;
        this.f2464b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.d.m().s(this.d.d(), "Starting to handle install referrer");
        try {
            InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(this.f2465e).build();
            installReferrerClientBuild.startConnection(new b(installReferrerClientBuild));
        } catch (Throwable th) {
            this.d.m().s(this.d.d(), "Google Play Install Referrer's InstallReferrerClient Class not found - " + th.getLocalizedMessage() + " \n Please add implementation 'com.android.installreferrer:installreferrer:2.1' to your build.gradle");
        }
    }

    public void e() {
        s.G(false);
        this.i.f(System.currentTimeMillis());
        this.d.m().s(this.d.d(), "App in background");
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (this.f.t()) {
            try {
                g0.o(this.f2465e, g0.t(this.d, "sexe"), iCurrentTimeMillis);
                this.d.m().s(this.d.d(), "Updated session time: " + iCurrentTimeMillis);
            } catch (Throwable th) {
                this.d.m().s(this.d.d(), "Failed to update session time time: " + th.getMessage());
            }
        }
    }

    public void f(Activity activity) {
        this.d.m().s(this.d.d(), "App in foreground");
        this.i.a();
        if (!this.f.w()) {
            this.a.E();
            this.a.a();
            this.h.N();
            com.clevertap.android.sdk.task.a.a(this.d).c().d("HandlingInstallReferrer", new CallableC0142a());
            try {
                if (this.c.e() != null) {
                    this.c.e().a();
                }
            } catch (IllegalStateException e2) {
                this.d.m().s(this.d.d(), e2.getLocalizedMessage());
            } catch (Exception unused) {
                this.d.m().s(this.d.d(), "Failed to trigger location");
            }
        }
        this.f2464b.e();
        this.g.n(activity);
        this.g.o(activity);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000b A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:4:0x0003, B:12:0x001e, B:14:0x0024, B:16:0x002c, B:6:0x000b), top: B:26:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    public void h(Bundle bundle, Uri uri, String str) {
        boolean z;
        if (str == null) {
            try {
                if (this.d.s()) {
                    z = true;
                } else if (this.d.d().equals(str)) {
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                d0.n("Throwable - " + th.getLocalizedMessage());
                return;
            }
        } else if (this.d.d().equals(str)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (bundle != null && !bundle.isEmpty() && bundle.containsKey("wzrk_pn")) {
                this.a.O(bundle);
            }
            if (uri != null) {
                try {
                    this.a.G(uri, false);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
