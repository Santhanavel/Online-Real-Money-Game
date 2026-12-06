package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class DecodeJob<R> implements com.bumptech.glide.load.engine.f.a, Runnable, Comparable<DecodeJob<?>>, com.bumptech.glide.p.l.a.f {
    private DataSource A;
    private com.bumptech.glide.load.data.d<?> B;
    private volatile com.bumptech.glide.load.engine.f C;
    private volatile boolean S;
    private volatile boolean T;
    private boolean U;
    private final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.core.util.e<DecodeJob<?>> f2233e;
    private com.bumptech.glide.e h;
    private com.bumptech.glide.load.c i;
    private Priority j;
    private m k;
    private int l;
    private int m;
    private i n;
    private com.bumptech.glide.load.f o;
    private b<R> p;
    private int q;
    private Stage r;
    private RunReason s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f2234t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2235u;
    private Object v;
    private Thread w;
    private com.bumptech.glide.load.c x;
    private com.bumptech.glide.load.c y;
    private Object z;
    private final g<R> a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Throwable> f2232b = new ArrayList();
    private final com.bumptech.glide.p.l.c c = com.bumptech.glide.p.l.c.a();
    private final d<?> f = new d<>();
    private final f g = new f();

    private enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2236b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f2236b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2236b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2236b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2236b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2236b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    interface b<R> {
        void a(GlideException glideException);

        void c(t<R> tVar, DataSource dataSource, boolean z);

        void d(DecodeJob<?> decodeJob);
    }

    private final class c<Z> implements h.a<Z> {
        private final DataSource a;

        c(DataSource dataSource) {
            this.a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.h.a
        public t<Z> a(t<Z> tVar) {
            return DecodeJob.this.v(this.a, tVar);
        }
    }

    private static class d<Z> {
        private com.bumptech.glide.load.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.bumptech.glide.load.h<Z> f2238b;
        private s<Z> c;

        d() {
        }

        void a() {
            this.a = null;
            this.f2238b = null;
            this.c = null;
        }

        void b(e eVar, com.bumptech.glide.load.f fVar) {
            com.bumptech.glide.p.l.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.a, new com.bumptech.glide.load.engine.e(this.f2238b, this.c, fVar));
            } finally {
                this.c.g();
                com.bumptech.glide.p.l.b.d();
            }
        }

        boolean c() {
            return this.c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(com.bumptech.glide.load.c cVar, com.bumptech.glide.load.h<X> hVar, s<X> sVar) {
            this.a = cVar;
            this.f2238b = hVar;
            this.c = sVar;
        }
    }

    interface e {
        com.bumptech.glide.load.engine.z.a a();
    }

    private static class f {
        private boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2239b;
        private boolean c;

        f() {
        }

        private boolean a(boolean z) {
            return (this.c || z || this.f2239b) && this.a;
        }

        synchronized boolean b() {
            this.f2239b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.c = true;
            return a(false);
        }

        synchronized boolean d(boolean z) {
            this.a = true;
            return a(z);
        }

        synchronized void e() {
            this.f2239b = false;
            this.a = false;
            this.c = false;
        }
    }

    DecodeJob(e eVar, androidx.core.util.e<DecodeJob<?>> eVar2) {
        this.d = eVar;
        this.f2233e = eVar2;
    }

    private void A() {
        int i = a.a[this.s.ordinal()];
        if (i == 1) {
            this.r = k(Stage.INITIALIZE);
            this.C = j();
            y();
        } else if (i == 2) {
            y();
        } else {
            if (i == 3) {
                i();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    private void B() {
        Throwable th;
        this.c.c();
        if (!this.S) {
            this.S = true;
            return;
        }
        if (this.f2232b.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.f2232b;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private <Data> t<R> g(com.bumptech.glide.load.data.d<?> dVar, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = com.bumptech.glide.p.f.b();
            t<R> tVarH = h(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                o("Decoded result " + tVarH, jB);
            }
            return tVarH;
        } finally {
            dVar.b();
        }
    }

    private <Data> t<R> h(Data data, DataSource dataSource) throws GlideException {
        return z(data, dataSource, this.a.h(data.getClass()));
    }

    private void i() {
        if (Log.isLoggable("DecodeJob", 2)) {
            p("Retrieved data", this.f2234t, "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        t<R> tVarG = null;
        try {
            tVarG = g(this.B, this.z, this.A);
        } catch (GlideException e2) {
            e2.i(this.y, this.A);
            this.f2232b.add(e2);
        }
        if (tVarG != null) {
            r(tVarG, this.A, this.U);
        } else {
            y();
        }
    }

    private com.bumptech.glide.load.engine.f j() {
        int i = a.f2236b[this.r.ordinal()];
        if (i == 1) {
            return new u(this.a, this);
        }
        if (i == 2) {
            return new com.bumptech.glide.load.engine.c(this.a, this);
        }
        if (i == 3) {
            return new x(this.a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    private Stage k(Stage stage) {
        int i = a.f2236b[stage.ordinal()];
        if (i == 1) {
            return this.n.a() ? Stage.DATA_CACHE : k(Stage.DATA_CACHE);
        }
        if (i == 2) {
            return this.f2235u ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i == 3 || i == 4) {
            return Stage.FINISHED;
        }
        if (i == 5) {
            return this.n.b() ? Stage.RESOURCE_CACHE : k(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    private com.bumptech.glide.load.f l(DataSource dataSource) {
        com.bumptech.glide.load.f fVar = this.o;
        if (Build.VERSION.SDK_INT < 26) {
            return fVar;
        }
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.a.w();
        Boolean bool = (Boolean) fVar.c(com.bumptech.glide.load.resource.bitmap.l.i);
        if (bool != null && (!bool.booleanValue() || z)) {
            return fVar;
        }
        com.bumptech.glide.load.f fVar2 = new com.bumptech.glide.load.f();
        fVar2.d(this.o);
        fVar2.e(com.bumptech.glide.load.resource.bitmap.l.i, Boolean.valueOf(z));
        return fVar2;
    }

    private int m() {
        return this.j.ordinal();
    }

    private void o(String str, long j) {
        p(str, j, null);
    }

    private void p(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(com.bumptech.glide.p.f.a(j));
        sb.append(", load key: ");
        sb.append(this.k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    private void q(t<R> tVar, DataSource dataSource, boolean z) {
        B();
        this.p.c(tVar, dataSource, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(t<R> tVar, DataSource dataSource, boolean z) {
        if (tVar instanceof p) {
            ((p) tVar).initialize();
        }
        s sVar = 0;
        if (this.f.c()) {
            tVar = s.d(tVar);
            sVar = tVar;
        }
        q(tVar, dataSource, z);
        this.r = Stage.ENCODE;
        try {
            if (this.f.c()) {
                this.f.b(this.d, this.o);
            }
            if (sVar != 0) {
                sVar.g();
            }
            t();
        } catch (Throwable th) {
            if (sVar != 0) {
                sVar.g();
            }
            throw th;
        }
    }

    private void s() {
        B();
        this.p.a(new GlideException("Failed to load resource", new ArrayList(this.f2232b)));
        u();
    }

    private void t() {
        if (this.g.b()) {
            x();
        }
    }

    private void u() {
        if (this.g.c()) {
            x();
        }
    }

    private void x() {
        this.g.e();
        this.f.a();
        this.a.a();
        this.S = false;
        this.h = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.k = null;
        this.p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.f2234t = 0L;
        this.T = false;
        this.v = null;
        this.f2232b.clear();
        this.f2233e.a(this);
    }

    private void y() {
        this.w = Thread.currentThread();
        this.f2234t = com.bumptech.glide.p.f.b();
        boolean zB = false;
        while (!this.T && this.C != null && !(zB = this.C.b())) {
            this.r = k(this.r);
            this.C = j();
            if (this.r == Stage.SOURCE) {
                c();
                return;
            }
        }
        if ((this.r == Stage.FINISHED || this.T) && !zB) {
            s();
        }
    }

    private <Data, ResourceType> t<R> z(Data data, DataSource dataSource, r<Data, ResourceType, R> rVar) throws GlideException {
        com.bumptech.glide.load.f fVarL = l(dataSource);
        com.bumptech.glide.load.data.e<Data> eVarL = this.h.i().l(data);
        try {
            return rVar.a(eVarL, fVarL, this.l, this.m, new c(dataSource));
        } finally {
            eVarL.b();
        }
    }

    boolean C() {
        Stage stageK = k(Stage.INITIALIZE);
        return stageK == Stage.RESOURCE_CACHE || stageK == Stage.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void a(com.bumptech.glide.load.c cVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.j(cVar, dataSource, dVar.a());
        this.f2232b.add(glideException);
        if (Thread.currentThread() == this.w) {
            y();
        } else {
            this.s = RunReason.SWITCH_TO_SOURCE_SERVICE;
            this.p.d(this);
        }
    }

    public void b() {
        this.T = true;
        com.bumptech.glide.load.engine.f fVar = this.C;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void c() {
        this.s = RunReason.SWITCH_TO_SOURCE_SERVICE;
        this.p.d(this);
    }

    @Override // com.bumptech.glide.load.engine.f.a
    public void d(com.bumptech.glide.load.c cVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, com.bumptech.glide.load.c cVar2) {
        this.x = cVar;
        this.z = obj;
        this.B = dVar;
        this.A = dataSource;
        this.y = cVar2;
        this.U = cVar != this.a.c().get(0);
        if (Thread.currentThread() != this.w) {
            this.s = RunReason.DECODE_DATA;
            this.p.d(this);
        } else {
            com.bumptech.glide.p.l.b.a("DecodeJob.decodeFromRetrievedData");
            try {
                i();
            } finally {
                com.bumptech.glide.p.l.b.d();
            }
        }
    }

    @Override // com.bumptech.glide.p.l.a.f
    public com.bumptech.glide.p.l.c e() {
        return this.c;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(DecodeJob<?> decodeJob) {
        int iM = m() - decodeJob.m();
        return iM == 0 ? this.q - decodeJob.q : iM;
    }

    DecodeJob<R> n(com.bumptech.glide.e eVar, Object obj, m mVar, com.bumptech.glide.load.c cVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, i iVar, Map<Class<?>, com.bumptech.glide.load.i<?>> map, boolean z, boolean z2, boolean z3, com.bumptech.glide.load.f fVar, b<R> bVar, int i3) {
        this.a.u(eVar, obj, cVar, i, i2, iVar, cls, cls2, priority, fVar, map, z, z2, this.d);
        this.h = eVar;
        this.i = cVar;
        this.j = priority;
        this.k = mVar;
        this.l = i;
        this.m = i2;
        this.n = iVar;
        this.f2235u = z3;
        this.o = fVar;
        this.p = bVar;
        this.q = i3;
        this.s = RunReason.INITIALIZE;
        this.v = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bumptech.glide.p.l.b.b("DecodeJob#run(model=%s)", this.v);
        com.bumptech.glide.load.data.d<?> dVar = this.B;
        try {
            try {
                try {
                    if (this.T) {
                        s();
                        if (dVar != null) {
                            dVar.b();
                        }
                        com.bumptech.glide.p.l.b.d();
                        return;
                    }
                    A();
                    if (dVar != null) {
                        dVar.b();
                    }
                    com.bumptech.glide.p.l.b.d();
                } catch (com.bumptech.glide.load.engine.b e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.T + ", stage: " + this.r, th);
                }
                if (this.r != Stage.ENCODE) {
                    this.f2232b.add(th);
                    s();
                }
                if (!this.T) {
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.b();
            }
            com.bumptech.glide.p.l.b.d();
            throw th2;
        }
    }

    <Z> t<Z> v(DataSource dataSource, t<Z> tVar) {
        t<Z> tVarB;
        com.bumptech.glide.load.i<Z> iVar;
        EncodeStrategy encodeStrategyB;
        com.bumptech.glide.load.c dVar;
        Class<?> cls = tVar.get().getClass();
        com.bumptech.glide.load.h<Z> hVarN = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            com.bumptech.glide.load.i<Z> iVarR = this.a.r(cls);
            iVar = iVarR;
            tVarB = iVarR.b(this.h, tVar, this.l, this.m);
        } else {
            tVarB = tVar;
            iVar = null;
        }
        if (!tVar.equals(tVarB)) {
            tVar.recycle();
        }
        if (this.a.v(tVarB)) {
            hVarN = this.a.n(tVarB);
            encodeStrategyB = hVarN.b(this.o);
        } else {
            encodeStrategyB = EncodeStrategy.NONE;
        }
        com.bumptech.glide.load.h hVar = hVarN;
        if (!this.n.d(!this.a.x(this.x), dataSource, encodeStrategyB)) {
            return tVarB;
        }
        if (hVar == null) {
            throw new Registry.NoResultEncoderAvailableException(tVarB.get().getClass());
        }
        int i = a.c[encodeStrategyB.ordinal()];
        if (i == 1) {
            dVar = new com.bumptech.glide.load.engine.d(this.x, this.i);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyB);
            }
            dVar = new v(this.a.b(), this.x, this.i, this.l, this.m, iVar, cls, this.o);
        }
        s sVarD = s.d(tVarB);
        this.f.d(dVar, hVar, sVarD);
        return sVarD;
    }

    void w(boolean z) {
        if (this.g.d(z)) {
            x();
        }
    }
}
