package androidx.work.impl.m.f;

import android.content.Context;
import androidx.work.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: ConstraintTracker.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T> {
    private static final String f = m.f("ConstraintTracker");
    protected final androidx.work.impl.utils.p.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f1815b;
    private final Object c = new Object();
    private final Set<androidx.work.impl.m.a<T>> d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    T f1816e;

    /* JADX INFO: compiled from: ConstraintTracker.java */
    class a implements Runnable {
        final /* synthetic */ List a;

        a(List list) {
            this.a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                ((androidx.work.impl.m.a) it.next()).a(d.this.f1816e);
            }
        }
    }

    d(Context context, androidx.work.impl.utils.p.a aVar) {
        this.f1815b = context.getApplicationContext();
        this.a = aVar;
    }

    public void a(androidx.work.impl.m.a<T> aVar) {
        synchronized (this.c) {
            if (this.d.add(aVar)) {
                if (this.d.size() == 1) {
                    this.f1816e = b();
                    m.c().a(f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f1816e), new Throwable[0]);
                    e();
                }
                aVar.a(this.f1816e);
            }
        }
    }

    public abstract T b();

    public void c(androidx.work.impl.m.a<T> aVar) {
        synchronized (this.c) {
            if (this.d.remove(aVar) && this.d.isEmpty()) {
                f();
            }
        }
    }

    public void d(T t2) {
        synchronized (this.c) {
            if (this.f1816e != t2 && (this.f1816e == null || !this.f1816e.equals(t2))) {
                this.f1816e = t2;
                this.a.a().execute(new a(new ArrayList(this.d)));
            }
        }
    }

    public abstract void e();

    public abstract void f();
}
