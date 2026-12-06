package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends androidx.loader.content.a implements com.google.android.gms.common.api.internal.q {
    private final Semaphore p;
    private final Set q;

    public g(Context context, Set set) {
        super(context);
        this.p = new Semaphore(0);
        this.q = set;
    }

    @Override // androidx.loader.content.a
    public final /* bridge */ /* synthetic */ Object G() {
        Iterator it = this.q.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((com.google.android.gms.common.api.d) it.next()).n(this)) {
                i++;
            }
        }
        try {
            this.p.tryAcquire(i, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e2) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e2);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // com.google.android.gms.common.api.internal.q
    public final void a() {
        this.p.release();
    }

    @Override // androidx.loader.content.c
    protected final void s() {
        this.p.drainPermits();
        i();
    }
}
