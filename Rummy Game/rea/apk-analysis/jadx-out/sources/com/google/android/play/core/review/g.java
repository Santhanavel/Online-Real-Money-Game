package com.google.android.play.core.review;

import android.os.RemoteException;
import com.google.android.play.core.tasks.p;

/* JADX INFO: loaded from: classes2.dex */
final class g extends com.google.android.play.core.internal.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p f4402b;
    final /* synthetic */ j c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(j jVar, p pVar, p pVar2) {
        super(pVar);
        this.c = jVar;
        this.f4402b = pVar2;
    }

    @Override // com.google.android.play.core.internal.h
    protected final void a() {
        try {
            ((com.google.android.play.core.internal.c) this.c.a.c()).h1(this.c.f4404b, com.google.android.play.core.common.a.b("review"), new i(this.c, this.f4402b));
        } catch (RemoteException e2) {
            j.c.c(e2, "error requesting in-app review for %s", this.c.f4404b);
            this.f4402b.d(new RuntimeException(e2));
        }
    }
}
