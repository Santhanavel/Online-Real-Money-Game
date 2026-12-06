package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.facebook.common.util.TriState;
import com.facebook.imagepipeline.common.Priority;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: MultiplexProducer.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0<K, T extends Closeable> implements n0<T> {
    final Map<K, h0<K, T>.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n0<T> f2903b;
    private final boolean c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2904e;

    /* JADX INFO: compiled from: MultiplexProducer.java */
    class b {
        private final K a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CopyOnWriteArraySet<Pair<l<T>, o0>> f2905b = p1.b.d.c.m.a();
        private T c;
        private float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2906e;
        private d f;
        private h0<K, T>.b.C0177b g;

        /* JADX INFO: compiled from: MultiplexProducer.java */
        class a extends e {
            final /* synthetic */ Pair a;

            a(Pair pair) {
                this.a = pair;
            }

            @Override // com.facebook.imagepipeline.producers.p0
            public void a() {
                boolean zRemove;
                List list;
                d dVar;
                List listT;
                List listR;
                synchronized (b.this) {
                    zRemove = b.this.f2905b.remove(this.a);
                    list = null;
                    if (!zRemove) {
                        dVar = null;
                        listT = null;
                    } else if (b.this.f2905b.isEmpty()) {
                        dVar = b.this.f;
                        listT = null;
                    } else {
                        List listS = b.this.s();
                        listT = b.this.t();
                        listR = b.this.r();
                        dVar = null;
                        list = listS;
                    }
                    listR = listT;
                }
                d.t(list);
                d.u(listT);
                d.s(listR);
                if (dVar != null) {
                    if (!h0.this.c || dVar.k()) {
                        dVar.v();
                    } else {
                        d.u(dVar.z(Priority.LOW));
                    }
                }
                if (zRemove) {
                    ((l) this.a.first).a();
                }
            }

            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.p0
            public void b() {
                d.s(b.this.r());
            }

            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.p0
            public void c() {
                d.u(b.this.t());
            }

            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.p0
            public void d() {
                d.t(b.this.s());
            }
        }

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.h0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MultiplexProducer.java */
        private class C0177b extends com.facebook.imagepipeline.producers.b<T> {
            private C0177b() {
            }

            @Override // com.facebook.imagepipeline.producers.b
            protected void f() {
                try {
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.a("MultiplexProducer#onCancellation");
                    }
                    b.this.m(this);
                } finally {
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.b
            protected void g(Throwable th) {
                try {
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.a("MultiplexProducer#onFailure");
                    }
                    b.this.n(this, th);
                } finally {
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                }
            }

            @Override // com.facebook.imagepipeline.producers.b
            protected void i(float f) {
                try {
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.a("MultiplexProducer#onProgressUpdate");
                    }
                    b.this.p(this, f);
                } finally {
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.imagepipeline.producers.b
            /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
            public void h(T t2, int i) {
                try {
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.a("MultiplexProducer#onNewResult");
                    }
                    b.this.o(this, t2, i);
                } finally {
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                }
            }
        }

        public b(K k) {
            this.a = k;
        }

        private void g(Pair<l<T>, o0> pair, o0 o0Var) {
            o0Var.f(new a(pair));
        }

        private void i(Closeable closeable) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }

        private synchronized boolean j() {
            Iterator<Pair<l<T>, o0>> it = this.f2905b.iterator();
            while (it.hasNext()) {
                if (((o0) it.next().second).p()) {
                    return true;
                }
            }
            return false;
        }

        private synchronized boolean k() {
            Iterator<Pair<l<T>, o0>> it = this.f2905b.iterator();
            while (it.hasNext()) {
                if (!((o0) it.next().second).k()) {
                    return false;
                }
            }
            return true;
        }

        private synchronized Priority l() {
            Priority higherPriority;
            higherPriority = Priority.LOW;
            Iterator<Pair<l<T>, o0>> it = this.f2905b.iterator();
            while (it.hasNext()) {
                higherPriority = Priority.getHigherPriority(higherPriority, ((o0) it.next().second).c());
            }
            return higherPriority;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(TriState triState) {
            synchronized (this) {
                boolean z = true;
                p1.b.d.c.k.b(Boolean.valueOf(this.f == null));
                if (this.g != null) {
                    z = false;
                }
                p1.b.d.c.k.b(Boolean.valueOf(z));
                if (this.f2905b.isEmpty()) {
                    h0.this.k(this.a, this);
                    return;
                }
                o0 o0Var = (o0) this.f2905b.iterator().next().second;
                d dVar = new d(o0Var.e(), o0Var.a(), o0Var.o(), o0Var.b(), o0Var.q(), k(), j(), l(), o0Var.g());
                this.f = dVar;
                dVar.j(o0Var.getExtras());
                if (triState.isSet()) {
                    this.f.d("started_as_prefetch", Boolean.valueOf(triState.asBoolean()));
                }
                h0<K, T>.b.C0177b c0177b = new C0177b();
                this.g = c0177b;
                h0.this.f2903b.b(c0177b, this.f);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List<p0> r() {
            if (this.f == null) {
                return null;
            }
            return this.f.x(j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List<p0> s() {
            if (this.f == null) {
                return null;
            }
            return this.f.y(k());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized List<p0> t() {
            if (this.f == null) {
                return null;
            }
            return this.f.z(l());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public boolean h(l<T> lVar, o0 o0Var) {
            Pair<l<T>, o0> pairCreate = Pair.create(lVar, o0Var);
            synchronized (this) {
                if (h0.this.i(this.a) != this) {
                    return false;
                }
                this.f2905b.add(pairCreate);
                List<p0> listS = s();
                List<p0> listT = t();
                List<p0> listR = r();
                Closeable closeableG = this.c;
                float f = this.d;
                int i = this.f2906e;
                d.t(listS);
                d.u(listT);
                d.s(listR);
                synchronized (pairCreate) {
                    synchronized (this) {
                        if (closeableG != this.c) {
                            closeableG = null;
                        } else if (closeableG != null) {
                            closeableG = h0.this.g(closeableG);
                        }
                    }
                    if (closeableG != null) {
                        if (f > 0.0f) {
                            lVar.b(f);
                        }
                        lVar.c(closeableG, i);
                        i(closeableG);
                    }
                }
                g(pairCreate, o0Var);
                return true;
            }
        }

        public void m(h0<K, T>.b.C0177b c0177b) {
            synchronized (this) {
                if (this.g != c0177b) {
                    return;
                }
                this.g = null;
                this.f = null;
                i(this.c);
                this.c = null;
                q(TriState.UNSET);
            }
        }

        public void n(h0<K, T>.b.C0177b c0177b, Throwable th) {
            synchronized (this) {
                if (this.g != c0177b) {
                    return;
                }
                this.f2905b.clear();
                h0.this.k(this.a, this);
                i(this.c);
                this.c = null;
                for (Pair<l<T>, o0> pair : this.f2905b) {
                    synchronized (pair) {
                        ((o0) pair.second).o().k((o0) pair.second, h0.this.d, th, null);
                        ((l) pair.first).onFailure(th);
                    }
                }
            }
        }

        public void o(h0<K, T>.b.C0177b c0177b, T t2, int i) {
            synchronized (this) {
                if (this.g != c0177b) {
                    return;
                }
                i(this.c);
                this.c = null;
                int size = this.f2905b.size();
                if (com.facebook.imagepipeline.producers.b.e(i)) {
                    this.c = (T) h0.this.g(t2);
                    this.f2906e = i;
                } else {
                    this.f2905b.clear();
                    h0.this.k(this.a, this);
                }
                for (Pair<l<T>, o0> pair : this.f2905b) {
                    synchronized (pair) {
                        if (com.facebook.imagepipeline.producers.b.d(i)) {
                            ((o0) pair.second).o().j((o0) pair.second, h0.this.d, null);
                            if (this.f != null) {
                                ((o0) pair.second).j(this.f.getExtras());
                            }
                            ((o0) pair.second).d(h0.this.f2904e, Integer.valueOf(size));
                        }
                        ((l) pair.first).c(t2, i);
                    }
                }
            }
        }

        public void p(h0<K, T>.b.C0177b c0177b, float f) {
            synchronized (this) {
                if (this.g != c0177b) {
                    return;
                }
                this.d = f;
                for (Pair<l<T>, o0> pair : this.f2905b) {
                    synchronized (pair) {
                        ((l) pair.first).b(f);
                    }
                }
            }
        }
    }

    protected h0(n0<T> n0Var, String str, String str2) {
        this(n0Var, str, str2, false);
    }

    private synchronized h0<K, T>.b h(K k) {
        h0<K, T>.b bVar;
        bVar = new b(k);
        this.a.put(k, bVar);
        return bVar;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<T> lVar, o0 o0Var) {
        boolean z;
        h0<K, T>.b bVarI;
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("MultiplexProducer#produceResults");
            }
            o0Var.o().e(o0Var, this.d);
            K kJ = j(o0Var);
            do {
                z = false;
                synchronized (this) {
                    bVarI = i(kJ);
                    if (bVarI == null) {
                        bVarI = h(kJ);
                        z = true;
                    }
                }
            } while (!bVarI.h(lVar, o0Var));
            if (z) {
                bVarI.q(TriState.valueOf(o0Var.k()));
            }
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
        } catch (Throwable th) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
            throw th;
        }
    }

    protected abstract T g(T t2);

    protected synchronized h0<K, T>.b i(K k) {
        return this.a.get(k);
    }

    protected abstract K j(o0 o0Var);

    protected synchronized void k(K k, h0<K, T>.b bVar) {
        if (this.a.get(k) == bVar) {
            this.a.remove(k);
        }
    }

    protected h0(n0<T> n0Var, String str, String str2, boolean z) {
        this.f2903b = n0Var;
        this.a = new HashMap();
        this.c = z;
        this.d = str;
        this.f2904e = str2;
    }
}
