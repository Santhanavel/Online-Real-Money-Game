package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {
    static final Object k = new Object();
    private boolean d;
    private boolean h;
    private boolean i;
    final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u.a.a.b.b<r<? super T>, LiveData<T>.c> f1407b = new u.a.a.b.b<>();
    int c = 0;
    volatile Object f = k;
    private final Runnable j = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f1408e = k;
    private int g = -1;

    class LifecycleBoundObserver extends LiveData<T>.c implements j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final l f1409e;

        LifecycleBoundObserver(l lVar, r<? super T> rVar) {
            super(rVar);
            this.f1409e = lVar;
        }

        @Override // androidx.lifecycle.j
        public void a(l lVar, Lifecycle.Event event) {
            Lifecycle.State stateB = this.f1409e.getLifecycle().b();
            if (stateB == Lifecycle.State.DESTROYED) {
                LiveData.this.m(this.a);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateB) {
                b(e());
                state = stateB;
                stateB = this.f1409e.getLifecycle().b();
            }
        }

        @Override // androidx.lifecycle.LiveData.c
        void c() {
            this.f1409e.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean d(l lVar) {
            return this.f1409e == lVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e() {
            return this.f1409e.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED);
        }
    }

    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.a) {
                obj = LiveData.this.f;
                LiveData.this.f = LiveData.k;
            }
            LiveData.this.n(obj);
        }
    }

    private class b extends LiveData<T>.c {
        b(LiveData liveData, r<? super T> rVar) {
            super(rVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e() {
            return true;
        }
    }

    private abstract class c {
        final r<? super T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1410b;
        int c = -1;

        c(r<? super T> rVar) {
            this.a = rVar;
        }

        void b(boolean z) {
            if (z == this.f1410b) {
                return;
            }
            this.f1410b = z;
            LiveData.this.c(z ? 1 : -1);
            if (this.f1410b) {
                LiveData.this.e(this);
            }
        }

        void c() {
        }

        boolean d(l lVar) {
            return false;
        }

        abstract boolean e();
    }

    static void b(String str) {
        if (u.a.a.a.a.e().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(LiveData<T>.c cVar) {
        if (cVar.f1410b) {
            if (!cVar.e()) {
                cVar.b(false);
                return;
            }
            int i = cVar.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            cVar.c = i2;
            cVar.a.a((Object) this.f1408e);
        }
    }

    void c(int i) {
        int i2 = this.c;
        this.c = i + i2;
        if (this.d) {
            return;
        }
        this.d = true;
        while (i2 != this.c) {
            try {
                boolean z = i2 == 0 && this.c > 0;
                boolean z2 = i2 > 0 && this.c == 0;
                int i3 = this.c;
                if (z) {
                    j();
                } else if (z2) {
                    k();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
        this.d = false;
    }

    void e(LiveData<T>.c cVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (cVar != null) {
                d(cVar);
                cVar = null;
            } else {
                u.a.a.b.b<r<? super T>, LiveData<T>.c>.d dVarE = this.f1407b.e();
                while (dVarE.hasNext()) {
                    d((c) dVarE.next().getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public T f() {
        T t2 = (T) this.f1408e;
        if (t2 != k) {
            return t2;
        }
        return null;
    }

    public boolean g() {
        return this.c > 0;
    }

    public void h(l lVar, r<? super T> rVar) {
        b("observe");
        if (lVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(lVar, rVar);
        LiveData<T>.c cVarJ = this.f1407b.j(rVar, lifecycleBoundObserver);
        if (cVarJ != null && !cVarJ.d(lVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarJ != null) {
            return;
        }
        lVar.getLifecycle().a(lifecycleBoundObserver);
    }

    public void i(r<? super T> rVar) {
        b("observeForever");
        b bVar = new b(this, rVar);
        LiveData<T>.c cVarJ = this.f1407b.j(rVar, bVar);
        if (cVarJ instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVarJ != null) {
            return;
        }
        bVar.b(true);
    }

    protected void j() {
    }

    protected void k() {
    }

    protected void l(T t2) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = t2;
        }
        if (z) {
            u.a.a.a.a.e().c(this.j);
        }
    }

    public void m(r<? super T> rVar) {
        b("removeObserver");
        LiveData<T>.c cVarK = this.f1407b.k(rVar);
        if (cVarK == null) {
            return;
        }
        cVarK.c();
        cVarK.b(false);
    }

    protected void n(T t2) {
        b("setValue");
        this.g++;
        this.f1408e = t2;
        e(null);
    }
}
