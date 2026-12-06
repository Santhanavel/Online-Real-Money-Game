package com.google.firebase.crashlytics.h.j;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.n;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: UserMetadata.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {
    private final f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f4493b;
    private final String c;
    private final a d = new a(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f4494e = new a(true);
    private final AtomicMarkableReference<String> f = new AtomicMarkableReference<>(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UserMetadata.java */
    class a {
        final AtomicMarkableReference<d> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicReference<Callable<Void>> f4495b = new AtomicReference<>(null);
        private final boolean c;

        public a(boolean z) {
            this.c = z;
            this.a = new AtomicMarkableReference<>(new d(64, z ? 8192 : 1024), false);
        }

        private void c() {
            Callable<Void> callable = new Callable() { // from class: com.google.firebase.crashlytics.h.j.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.b();
                }
            };
            if (this.f4495b.compareAndSet(null, callable)) {
                i.this.f4493b.h(callable);
            }
        }

        private void d() throws Throwable {
            Map<String, String> mapA;
            synchronized (this) {
                if (this.a.isMarked()) {
                    mapA = this.a.getReference().a();
                    this.a.set(this.a.getReference(), false);
                } else {
                    mapA = null;
                }
            }
            if (mapA != null) {
                i.this.a.l(i.this.c, mapA, this.c);
            }
        }

        public Map<String, String> a() {
            return this.a.getReference().a();
        }

        public /* synthetic */ Void b() throws Exception {
            this.f4495b.set(null);
            d();
            return null;
        }

        public boolean e(String str, String str2) {
            synchronized (this) {
                if (!this.a.getReference().d(str, str2)) {
                    return false;
                }
                this.a.set(this.a.getReference(), true);
                c();
                return true;
            }
        }

        public void f(Map<String, String> map) {
            synchronized (this) {
                this.a.getReference().e(map);
                this.a.set(this.a.getReference(), true);
            }
            c();
        }
    }

    public i(String str, com.google.firebase.crashlytics.h.l.f fVar, n nVar) {
        this.c = str;
        this.a = new f(fVar);
        this.f4493b = nVar;
    }

    public static i h(String str, com.google.firebase.crashlytics.h.l.f fVar, n nVar) {
        f fVar2 = new f(fVar);
        i iVar = new i(str, fVar, nVar);
        iVar.d.a.getReference().e(fVar2.g(str, false));
        iVar.f4494e.a.getReference().e(fVar2.g(str, true));
        iVar.f.set(fVar2.h(str), false);
        return iVar;
    }

    public static String i(String str, com.google.firebase.crashlytics.h.l.f fVar) {
        return new f(fVar).h(str);
    }

    private void j() throws Throwable {
        boolean z;
        String strF;
        synchronized (this.f) {
            z = false;
            if (this.f.isMarked()) {
                strF = f();
                this.f.set(strF, false);
                z = true;
            } else {
                strF = null;
            }
        }
        if (z) {
            this.a.m(this.c, strF);
        }
    }

    public Map<String, String> d() {
        return this.d.a();
    }

    public Map<String, String> e() {
        return this.f4494e.a();
    }

    public String f() {
        return this.f.getReference();
    }

    public /* synthetic */ Object g() throws Exception {
        j();
        return null;
    }

    public boolean k(String str, String str2) {
        return this.d.e(str, str2);
    }

    public void l(Map<String, String> map) {
        this.d.f(map);
    }

    public void m(String str) {
        String strC = d.c(str, 1024);
        synchronized (this.f) {
            if (CommonUtils.A(strC, this.f.getReference())) {
                return;
            }
            this.f.set(strC, true);
            this.f4493b.h(new Callable() { // from class: com.google.firebase.crashlytics.h.j.b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.g();
                }
            });
        }
    }
}
