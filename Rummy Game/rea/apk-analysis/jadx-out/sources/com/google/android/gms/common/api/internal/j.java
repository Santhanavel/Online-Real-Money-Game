package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class j<L> {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile L f3495b;
    private volatile a<L> c;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static final class a<L> {
        private final L a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3496b;

        a(L l, String str) {
            this.a = l;
            this.f3496b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.f3496b.equals(aVar.f3496b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 31) + this.f3496b.hashCode();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface b<L> {
        void a(L l);

        void b();
    }

    j(Looper looper, L l, String str) {
        this.a = new com.google.android.gms.common.util.r.a(looper);
        com.google.android.gms.common.internal.r.l(l, "Listener must not be null");
        this.f3495b = l;
        com.google.android.gms.common.internal.r.g(str);
        this.c = new a<>(l, str);
    }

    public void a() {
        this.f3495b = null;
        this.c = null;
    }

    public a<L> b() {
        return this.c;
    }

    public void c(final b<? super L> bVar) {
        com.google.android.gms.common.internal.r.l(bVar, "Notifier must not be null");
        this.a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.t1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.d(bVar);
            }
        });
    }

    final void d(b<? super L> bVar) {
        L l = this.f3495b;
        if (l == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(l);
        } catch (RuntimeException e2) {
            bVar.b();
            throw e2;
        }
    }
}
