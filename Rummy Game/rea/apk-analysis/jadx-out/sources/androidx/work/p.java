package androidx.work;

import android.os.Build;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: PeriodicWorkRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class p extends u {

    /* JADX INFO: compiled from: PeriodicWorkRequest.java */
    public static final class a extends u.a<a, p> {
        public a(Class<? extends ListenableWorker> cls, long j, TimeUnit timeUnit) {
            super(cls);
            this.c.e(timeUnit.toMillis(j));
        }

        @Override // androidx.work.u.a
        /* bridge */ /* synthetic */ u.a d() {
            i();
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.u.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public p c() {
            if (this.a && Build.VERSION.SDK_INT >= 23 && this.c.j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (this.c.q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new p(this);
        }

        a i() {
            return this;
        }
    }

    p(a aVar) {
        super(aVar.f1880b, aVar.c, aVar.d);
    }
}
