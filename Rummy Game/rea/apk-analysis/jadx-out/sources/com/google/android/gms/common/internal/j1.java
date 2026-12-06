package com.google.android.gms.common.internal;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j1<TListener> {
    private TListener a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3583b = false;
    final /* synthetic */ c c;

    public j1(c cVar, TListener tlistener) {
        this.c = cVar;
        this.a = tlistener;
    }

    protected abstract void a(TListener tlistener);

    protected abstract void b();

    public final void c() {
        TListener tlistener;
        synchronized (this) {
            tlistener = this.a;
            if (this.f3583b) {
                String string = toString();
                StringBuilder sb = new StringBuilder(string.length() + 47);
                sb.append("Callback proxy ");
                sb.append(string);
                sb.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb.toString());
            }
        }
        if (tlistener != null) {
            try {
                a(tlistener);
            } catch (RuntimeException e2) {
                throw e2;
            }
        }
        synchronized (this) {
            this.f3583b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.c.q) {
            this.c.q.remove(this);
        }
    }
}
