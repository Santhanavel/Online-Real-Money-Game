package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.t;
import kotlin.q;
import kotlin.u.d.l;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.r;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: compiled from: RealCall.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements okhttp3.f {
    private final h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f6614b;
    private final c c;
    private final AtomicBoolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f6615e;
    private d f;
    private g g;
    private boolean h;
    private okhttp3.internal.connection.c i;
    private boolean j;
    private boolean k;
    private boolean l;
    private volatile boolean m;
    private volatile okhttp3.internal.connection.c n;
    private volatile g o;
    private final c0 p;
    private final d0 q;
    private final boolean r;

    /* JADX INFO: compiled from: RealCall.kt */
    public final class a implements Runnable {
        private volatile AtomicInteger a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final okhttp3.g f6616b;
        final /* synthetic */ e c;

        public a(e eVar, okhttp3.g gVar) {
            l.e(gVar, "responseCallback");
            this.c = eVar;
            this.f6616b = gVar;
            this.a = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            l.e(executorService, "executorService");
            r rVarN = this.c.j().n();
            if (okhttp3.k0.c.g && Thread.holdsLock(rVarN)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                l.d(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST NOT hold lock on ");
                sb.append(rVarN);
                throw new AssertionError(sb.toString());
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e2) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e2);
                    this.c.s(interruptedIOException);
                    this.f6616b.d(this.c, interruptedIOException);
                    this.c.j().n().g(this);
                }
            } catch (Throwable th) {
                this.c.j().n().g(this);
                throw th;
            }
        }

        public final e b() {
            return this.c;
        }

        public final AtomicInteger c() {
            return this.a;
        }

        public final String d() {
            return this.c.o().l().h();
        }

        public final void e(a aVar) {
            l.e(aVar, "other");
            this.a = aVar.a;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            boolean z;
            IOException e2;
            r rVarN;
            String str = "OkHttp " + this.c.t();
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "currentThread");
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                try {
                    this.c.c.r();
                    try {
                        z = true;
                        try {
                            this.f6616b.c(this.c, this.c.p());
                            rVarN = this.c.j().n();
                        } catch (IOException e3) {
                            e2 = e3;
                            if (z) {
                                okhttp3.k0.j.h.c.g().k("Callback failure for " + this.c.A(), 4, e2);
                            } else {
                                this.f6616b.d(this.c, e2);
                            }
                            rVarN = this.c.j().n();
                        } catch (Throwable th2) {
                            th = th2;
                            this.c.cancel();
                            if (!z) {
                                IOException iOException = new IOException("canceled due to " + th);
                                kotlin.b.a(iOException, th);
                                this.f6616b.d(this.c, iOException);
                            }
                            throw th;
                        }
                    } catch (IOException e4) {
                        e2 = e4;
                        z = false;
                    } catch (Throwable th3) {
                        th = th3;
                        z = false;
                    }
                    rVarN.g(this);
                    threadCurrentThread.setName(name);
                } catch (Throwable th4) {
                    this.c.j().n().g(this);
                    throw th4;
                }
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    public static final class b extends WeakReference<e> {
        private final Object a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, Object obj) {
            super(eVar);
            l.e(eVar, "referent");
            this.a = obj;
        }

        public final Object a() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    public static final class c extends f2.d {
        c() {
        }

        @Override // f2.d
        protected void x() {
            e.this.cancel();
        }
    }

    public e(c0 c0Var, d0 d0Var, boolean z) {
        l.e(c0Var, "client");
        l.e(d0Var, "originalRequest");
        this.p = c0Var;
        this.q = d0Var;
        this.r = z;
        this.a = c0Var.k().a();
        this.f6614b = this.p.p().a(this);
        c cVar = new c();
        cVar.g(this.p.g(), TimeUnit.MILLISECONDS);
        q qVar = q.a;
        this.c = cVar;
        this.d = new AtomicBoolean();
        this.l = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String A() {
        StringBuilder sb = new StringBuilder();
        sb.append(a0() ? "canceled " : "");
        sb.append(this.r ? "web socket" : "call");
        sb.append(" to ");
        sb.append(t());
        return sb.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final <E extends IOException> E d(E e2) {
        Socket socketU;
        if (okhttp3.k0.c.g && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        g gVar = this.g;
        if (gVar != null) {
            if (okhttp3.k0.c.g && Thread.holdsLock(gVar)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread threadCurrentThread2 = Thread.currentThread();
                l.d(threadCurrentThread2, "Thread.currentThread()");
                sb2.append(threadCurrentThread2.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(gVar);
                throw new AssertionError(sb2.toString());
            }
            synchronized (gVar) {
                socketU = u();
            }
            if (this.g == null) {
                if (socketU != null) {
                    okhttp3.k0.c.k(socketU);
                }
                this.f6614b.l(this, gVar);
            } else {
                if (!(socketU == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        E e3 = (E) z(e2);
        if (e2 != null) {
            u uVar = this.f6614b;
            l.c(e3);
            uVar.e(this, e3);
        } else {
            this.f6614b.d(this);
        }
        return e3;
    }

    private final void e() {
        this.f6615e = okhttp3.k0.j.h.c.g().i("response.body().close()");
        this.f6614b.f(this);
    }

    private final okhttp3.a g(x xVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifierT;
        okhttp3.h hVarI;
        if (xVar.i()) {
            SSLSocketFactory sSLSocketFactoryM = this.p.M();
            hostnameVerifierT = this.p.t();
            sSLSocketFactory = sSLSocketFactoryM;
            hVarI = this.p.i();
        } else {
            sSLSocketFactory = null;
            hostnameVerifierT = null;
            hVarI = null;
        }
        return new okhttp3.a(xVar.h(), xVar.m(), this.p.o(), this.p.K(), sSLSocketFactory, hostnameVerifierT, hVarI, this.p.D(), this.p.C(), this.p.B(), this.p.l(), this.p.E());
    }

    private final <E extends IOException> E z(E e2) {
        if (this.h || !this.c.s()) {
            return e2;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (e2 != null) {
            interruptedIOException.initCause(e2);
        }
        return interruptedIOException;
    }

    @Override // okhttp3.f
    public f0 G() {
        if (!this.d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        this.c.r();
        e();
        try {
            this.p.n().c(this);
            return p();
        } finally {
            this.p.n().h(this);
        }
    }

    @Override // okhttp3.f
    public d0 H() {
        return this.q;
    }

    @Override // okhttp3.f
    public void L(okhttp3.g gVar) {
        l.e(gVar, "responseCallback");
        if (!this.d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        e();
        this.p.n().b(new a(this, gVar));
    }

    @Override // okhttp3.f
    public boolean a0() {
        return this.m;
    }

    public final void c(g gVar) {
        l.e(gVar, "connection");
        if (!okhttp3.k0.c.g || Thread.holdsLock(gVar)) {
            if (!(this.g == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.g = gVar;
            gVar.n().add(new b(this, this.f6615e));
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        l.d(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(gVar);
        throw new AssertionError(sb.toString());
    }

    @Override // okhttp3.f
    public void cancel() {
        if (this.m) {
            return;
        }
        this.m = true;
        okhttp3.internal.connection.c cVar = this.n;
        if (cVar != null) {
            cVar.b();
        }
        g gVar = this.o;
        if (gVar != null) {
            gVar.d();
        }
        this.f6614b.g(this);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.p, this.q, this.r);
    }

    public final void h(d0 d0Var, boolean z) {
        l.e(d0Var, "request");
        if (!(this.i == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        synchronized (this) {
            if (!(!this.k)) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
            }
            if (!(!this.j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            q qVar = q.a;
        }
        if (z) {
            this.f = new d(this.a, g(d0Var.l()), this, this.f6614b);
        }
    }

    public final void i(boolean z) {
        okhttp3.internal.connection.c cVar;
        synchronized (this) {
            if (!this.l) {
                throw new IllegalStateException("released".toString());
            }
            q qVar = q.a;
        }
        if (z && (cVar = this.n) != null) {
            cVar.d();
        }
        this.i = null;
    }

    public final c0 j() {
        return this.p;
    }

    public final g k() {
        return this.g;
    }

    public final u l() {
        return this.f6614b;
    }

    public final boolean m() {
        return this.r;
    }

    public final okhttp3.internal.connection.c n() {
        return this.i;
    }

    public final d0 o() {
        return this.q;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
    public final f0 p() throws Throwable {
        ArrayList arrayList = new ArrayList();
        t.u(arrayList, this.p.u());
        arrayList.add(new okhttp3.k0.g.j(this.p));
        arrayList.add(new okhttp3.k0.g.a(this.p.m()));
        arrayList.add(new okhttp3.k0.e.a(this.p.f()));
        arrayList.add(okhttp3.internal.connection.a.a);
        if (!this.r) {
            t.u(arrayList, this.p.x());
        }
        arrayList.add(new okhttp3.k0.g.b(this.r));
        boolean z = false;
        try {
            f0 f0VarA = new okhttp3.k0.g.g(this, arrayList, 0, null, this.q, this.p.j(), this.p.I(), this.p.O()).a(this.q);
            if (a0()) {
                okhttp3.k0.c.j(f0VarA);
                throw new IOException("Canceled");
            }
            s(null);
            return f0VarA;
        } catch (IOException e2) {
            try {
                IOException iOExceptionS = s(e2);
                if (iOExceptionS == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionS;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    s(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
                s(null);
            }
            throw th;
        }
    }

    public final okhttp3.internal.connection.c q(okhttp3.k0.g.g gVar) throws IOException {
        l.e(gVar, "chain");
        synchronized (this) {
            if (!this.l) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!this.k)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!this.j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            q qVar = q.a;
        }
        d dVar = this.f;
        l.c(dVar);
        okhttp3.internal.connection.c cVar = new okhttp3.internal.connection.c(this, this.f6614b, dVar, dVar.a(this.p, gVar));
        this.i = cVar;
        this.n = cVar;
        synchronized (this) {
            this.j = true;
            this.k = true;
            q qVar2 = q.a;
        }
        if (this.m) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0021 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0023 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:8:0x0014, B:17:0x0023, B:19:0x0027, B:20:0x0029, B:22:0x002d, B:26:0x0034, B:28:0x0038, B:30:0x003c, B:36:0x0045, B:14:0x001d), top: B:48:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0027 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:8:0x0014, B:17:0x0023, B:19:0x0027, B:20:0x0029, B:22:0x002d, B:26:0x0034, B:28:0x0038, B:30:0x003c, B:36:0x0045, B:14:0x001d), top: B:48:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0033  */
    /* JADX WARN: Code duplicated, block: B:33:0x0041  */
    public final <E extends IOException> E r(okhttp3.internal.connection.c cVar, boolean z, boolean z2, E e2) {
        boolean z3;
        boolean z4;
        l.e(cVar, "exchange");
        boolean z5 = true;
        if (!l.a(cVar, this.n)) {
            return e2;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (this.j) {
                        if (z) {
                            this.j = false;
                        }
                        if (z2) {
                            this.k = false;
                        }
                        if (this.j) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        if (this.j) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        z3 = z4;
                    } else if (z2 || !this.k) {
                        z5 = false;
                    } else {
                        if (z) {
                            this.j = false;
                        }
                        if (z2) {
                            this.k = false;
                        }
                        if (this.j || this.k) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (this.j || this.k || this.l) {
                            z5 = false;
                        }
                        z3 = z4;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z2) {
                }
                z5 = false;
            }
            q qVar = q.a;
        }
        if (z3) {
            this.n = null;
            g gVar = this.g;
            if (gVar != null) {
                gVar.s();
            }
        }
        return z5 ? (E) d(e2) : e2;
    }

    public final IOException s(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.l) {
                this.l = false;
                if (!this.j && !this.k) {
                    z = true;
                }
            }
            q qVar = q.a;
        }
        return z ? d(iOException) : iOException;
    }

    public final String t() {
        return this.q.l().o();
    }

    public final Socket u() {
        g gVar = this.g;
        l.c(gVar);
        if (okhttp3.k0.c.g && !Thread.holdsLock(gVar)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(gVar);
            throw new AssertionError(sb.toString());
        }
        List<Reference<e>> listN = gVar.n();
        Iterator<Reference<e>> it = listN.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (l.a(it.next().get(), this)) {
                break;
            }
            i++;
        }
        if (!(i != -1)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        listN.remove(i);
        this.g = null;
        if (listN.isEmpty()) {
            gVar.C(System.nanoTime());
            if (this.a.c(gVar)) {
                return gVar.E();
            }
        }
        return null;
    }

    public final boolean v() {
        d dVar = this.f;
        l.c(dVar);
        return dVar.e();
    }

    public final void x(g gVar) {
        this.o = gVar;
    }

    public final void y() {
        if (!(!this.h)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.h = true;
        this.c.s();
    }
}
