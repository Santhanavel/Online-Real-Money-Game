package androidx.work;

import android.os.Build;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: WorkRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {
    private UUID a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.impl.n.p f1879b;
    private Set<String> c;

    /* JADX INFO: compiled from: WorkRequest.java */
    public static abstract class a<B extends a<?, ?>, W extends u> {
        androidx.work.impl.n.p c;
        boolean a = false;
        Set<String> d = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        UUID f1880b = UUID.randomUUID();

        a(Class<? extends ListenableWorker> cls) {
            this.c = new androidx.work.impl.n.p(this.f1880b.toString(), cls.getName());
            a(cls.getName());
        }

        public final B a(String str) {
            this.d.add(str);
            return (B) d();
        }

        public final W b() {
            W w = (W) c();
            b bVar = this.c.j;
            boolean z = (Build.VERSION.SDK_INT >= 24 && bVar.e()) || bVar.f() || bVar.g() || (Build.VERSION.SDK_INT >= 23 && bVar.h());
            androidx.work.impl.n.p pVar = this.c;
            if (pVar.q) {
                if (z) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (pVar.g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            this.f1880b = UUID.randomUUID();
            androidx.work.impl.n.p pVar2 = new androidx.work.impl.n.p(this.c);
            this.c = pVar2;
            pVar2.a = this.f1880b.toString();
            return w;
        }

        abstract W c();

        abstract B d();

        public final B e(b bVar) {
            this.c.j = bVar;
            return (B) d();
        }

        public B f(long j, TimeUnit timeUnit) {
            this.c.g = timeUnit.toMillis(j);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.c.g) {
                return (B) d();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final B g(d dVar) {
            this.c.f1831e = dVar;
            return (B) d();
        }
    }

    protected u(UUID uuid, androidx.work.impl.n.p pVar, Set<String> set) {
        this.a = uuid;
        this.f1879b = pVar;
        this.c = set;
    }

    public String a() {
        return this.a.toString();
    }

    public Set<String> b() {
        return this.c;
    }

    public androidx.work.impl.n.p c() {
        return this.f1879b;
    }
}
