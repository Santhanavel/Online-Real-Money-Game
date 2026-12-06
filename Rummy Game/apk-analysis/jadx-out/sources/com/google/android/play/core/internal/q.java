package com.google.android.play.core.internal;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class q<T extends IInterface> {
    private static final Map<String, Handler> l = new HashMap();
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f4391b;
    private final String c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4392e;
    private final Intent f;
    private final m<T> g;
    private ServiceConnection j;
    private T k;
    private final List<h> d = new ArrayList();
    private final IBinder.DeathRecipient i = new IBinder.DeathRecipient(this) { // from class: com.google.android.play.core.internal.i
        private final q a;

        {
            this.a = this;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            this.a.n();
        }
    };
    private final WeakReference<l> h = new WeakReference<>(null);

    public q(Context context, g gVar, String str, Intent intent, m<T> mVar) {
        this.a = context;
        this.f4391b = gVar;
        this.c = str;
        this.f = intent;
        this.g = mVar;
    }

    static /* synthetic */ void d(q qVar, h hVar) {
        if (qVar.k != null || qVar.f4392e) {
            if (!qVar.f4392e) {
                hVar.run();
                return;
            } else {
                qVar.f4391b.d("Waiting to bind to the service.", new Object[0]);
                qVar.d.add(hVar);
                return;
            }
        }
        qVar.f4391b.d("Initiate binding to the service.", new Object[0]);
        qVar.d.add(hVar);
        p pVar = new p(qVar);
        qVar.j = pVar;
        qVar.f4392e = true;
        if (qVar.a.bindService(qVar.f, pVar, 1)) {
            return;
        }
        qVar.f4391b.d("Failed to bind to the service.", new Object[0]);
        qVar.f4392e = false;
        Iterator<h> it = qVar.d.iterator();
        while (it.hasNext()) {
            com.google.android.play.core.tasks.p<?> pVarB = it.next().b();
            if (pVarB != null) {
                pVarB.d(new ar());
            }
        }
        qVar.d.clear();
    }

    static /* synthetic */ void j(q qVar) {
        qVar.f4391b.d("linkToDeath", new Object[0]);
        try {
            qVar.k.asBinder().linkToDeath(qVar.i, 0);
        } catch (RemoteException e2) {
            qVar.f4391b.c(e2, "linkToDeath failed", new Object[0]);
        }
    }

    static /* synthetic */ void m(q qVar) {
        qVar.f4391b.d("unlinkToDeath", new Object[0]);
        qVar.k.asBinder().unlinkToDeath(qVar.i, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(h hVar) {
        Handler handler;
        synchronized (l) {
            if (!l.containsKey(this.c)) {
                HandlerThread handlerThread = new HandlerThread(this.c, 10);
                handlerThread.start();
                l.put(this.c, new Handler(handlerThread.getLooper()));
            }
            handler = l.get(this.c);
        }
        handler.post(hVar);
    }

    public final void a(h hVar) {
        r(new j(this, hVar.b(), hVar));
    }

    public final void b() {
        r(new k(this));
    }

    public final T c() {
        return this.k;
    }

    final /* bridge */ /* synthetic */ void n() {
        this.f4391b.d("reportBinderDeath", new Object[0]);
        l lVar = this.h.get();
        if (lVar != null) {
            this.f4391b.d("calling onBinderDied", new Object[0]);
            lVar.a();
            return;
        }
        this.f4391b.d("%s : Binder has died.", this.c);
        Iterator<h> it = this.d.iterator();
        while (it.hasNext()) {
            com.google.android.play.core.tasks.p<?> pVarB = it.next().b();
            if (pVarB != null) {
                pVarB.d(Build.VERSION.SDK_INT < 15 ? new RemoteException() : new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
            }
        }
        this.d.clear();
    }
}
