package com.clevertap.android.sdk;

import android.content.Context;
import com.clevertap.android.sdk.inapp.InAppController;
import com.clevertap.android.sdk.product_config.CTProductConfigController;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ControllerManager.java */
/* JADX INFO: loaded from: classes.dex */
public class r {
    private x a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.db.a f2632b;
    private com.clevertap.android.sdk.displayunits.a c;
    private com.clevertap.android.sdk.k0.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.clevertap.android.sdk.inbox.g f2633e;
    private final j f;
    private CTProductConfigController g;
    private final d h;
    private final n i;
    private final Context j;
    private final u k;
    private InAppController l;
    private com.clevertap.android.sdk.pushnotification.k m;

    /* JADX INFO: compiled from: ControllerManager.java */
    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            r.this.a();
            return null;
        }
    }

    public r(Context context, n nVar, j jVar, d dVar, u uVar, com.clevertap.android.sdk.db.a aVar) {
        this.i = nVar;
        this.f = jVar;
        this.h = dVar;
        this.k = uVar;
        this.j = context;
        this.f2632b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        synchronized (this.f.b()) {
            if (e() != null) {
                this.h.a();
                return;
            }
            if (this.k.z() != null) {
                m(new com.clevertap.android.sdk.inbox.g(this.i, this.k.z(), this.f2632b.c(this.j), this.f, this.h, j0.a));
                this.h.a();
            } else {
                this.i.m().l("CRITICAL : No device ID found!");
            }
        }
    }

    public com.clevertap.android.sdk.displayunits.a c() {
        return this.c;
    }

    public com.clevertap.android.sdk.k0.a d() {
        return this.d;
    }

    public com.clevertap.android.sdk.inbox.g e() {
        return this.f2633e;
    }

    public CTProductConfigController f() {
        return this.g;
    }

    public InAppController g() {
        return this.l;
    }

    public x h() {
        return this.a;
    }

    public com.clevertap.android.sdk.pushnotification.k i() {
        return this.m;
    }

    public void j() {
        if (this.i.o()) {
            this.i.m().f(this.i.d(), "Instance is analytics only, not initializing Notification Inbox");
        } else {
            com.clevertap.android.sdk.task.a.a(this.i).c().d("initializeInbox", new a());
        }
    }

    public void k(com.clevertap.android.sdk.displayunits.a aVar) {
        this.c = aVar;
    }

    public void l(com.clevertap.android.sdk.k0.a aVar) {
        this.d = aVar;
    }

    public void m(com.clevertap.android.sdk.inbox.g gVar) {
        this.f2633e = gVar;
    }

    public void n(CTProductConfigController cTProductConfigController) {
        this.g = cTProductConfigController;
    }

    public void o(InAppController inAppController) {
        this.l = inAppController;
    }

    public void p(x xVar) {
        this.a = xVar;
    }

    public void q(com.clevertap.android.sdk.pushnotification.k kVar) {
        this.m = kVar;
    }
}
