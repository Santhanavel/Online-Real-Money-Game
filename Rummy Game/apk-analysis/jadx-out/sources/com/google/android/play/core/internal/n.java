package com.google.android.play.core.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class n extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f4388b;
    final /* synthetic */ p c;

    n(p pVar, IBinder iBinder) {
        this.c = pVar;
        this.f4388b = iBinder;
    }

    @Override // com.google.android.play.core.internal.h
    public final void a() {
        q qVar = this.c.a;
        qVar.k = (IInterface) qVar.g.a(this.f4388b);
        q.j(this.c.a);
        this.c.a.f4392e = false;
        Iterator it = this.c.a.d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.c.a.d.clear();
    }
}
