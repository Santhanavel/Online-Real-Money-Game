package androidx.work;

import android.os.Build;

/* JADX INFO: compiled from: OneTimeWorkRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends u {

    /* JADX INFO: compiled from: OneTimeWorkRequest.java */
    public static final class a extends u.a<a, n> {
        public a(Class<? extends ListenableWorker> cls) {
            super(cls);
            this.c.d = OverwritingInputMerger.class.getName();
        }

        @Override // androidx.work.u.a
        /* bridge */ /* synthetic */ u.a d() {
            i();
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.u.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public n c() {
            if (this.a && Build.VERSION.SDK_INT >= 23 && this.c.j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new n(this);
        }

        a i() {
            return this;
        }

        public a j(Class<? extends h> cls) {
            this.c.d = cls.getName();
            return this;
        }
    }

    n(a aVar) {
        super(aVar.f1880b, aVar.c, aVar.d);
    }

    public static n d(Class<? extends ListenableWorker> cls) {
        return new a(cls).b();
    }
}
