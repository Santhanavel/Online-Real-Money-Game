package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.q;
import kotlin.u.d.w;
import kotlin.u.d.x;

/* JADX INFO: compiled from: Http2Connection.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Closeable {
    private static final okhttp3.internal.http2.l C;
    public static final c S = new c(null);
    private final e A;
    private final Set<Integer> B;
    private final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0403d f6636b;
    private final Map<Integer, okhttp3.internal.http2.g> c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6637e;
    private int f;
    private boolean g;
    private final okhttp3.k0.f.e h;
    private final okhttp3.k0.f.d i;
    private final okhttp3.k0.f.d j;
    private final okhttp3.k0.f.d k;
    private final okhttp3.internal.http2.k l;
    private long m;
    private long n;
    private long o;
    private long p;
    private long q;
    private long r;
    private final okhttp3.internal.http2.l s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private okhttp3.internal.http2.l f6638t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f6639u;
    private long v;
    private long w;
    private long x;
    private final Socket y;
    private final okhttp3.internal.http2.h z;

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class a extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6640e;
        final /* synthetic */ long f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, d dVar, long j) {
            super(str2, false, 2, null);
            this.f6640e = dVar;
            this.f = j;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            boolean z;
            synchronized (this.f6640e) {
                if (this.f6640e.n < this.f6640e.m) {
                    z = true;
                } else {
                    this.f6640e.m++;
                    z = false;
                }
            }
            if (z) {
                this.f6640e.L(null);
                return -1L;
            }
            this.f6640e.Y0(false, 1, 0);
            return this.f;
        }
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    public static final class b {
        public Socket a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f6641b;
        public f2.h c;
        public f2.g d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private AbstractC0403d f6642e;
        private okhttp3.internal.http2.k f;
        private int g;
        private boolean h;
        private final okhttp3.k0.f.e i;

        public b(boolean z, okhttp3.k0.f.e eVar) {
            kotlin.u.d.l.e(eVar, "taskRunner");
            this.h = z;
            this.i = eVar;
            this.f6642e = AbstractC0403d.a;
            this.f = okhttp3.internal.http2.k.a;
        }

        public final d a() {
            return new d(this);
        }

        public final boolean b() {
            return this.h;
        }

        public final String c() {
            String str = this.f6641b;
            if (str != null) {
                return str;
            }
            kotlin.u.d.l.q("connectionName");
            throw null;
        }

        public final AbstractC0403d d() {
            return this.f6642e;
        }

        public final int e() {
            return this.g;
        }

        public final okhttp3.internal.http2.k f() {
            return this.f;
        }

        public final f2.g g() {
            f2.g gVar = this.d;
            if (gVar != null) {
                return gVar;
            }
            kotlin.u.d.l.q("sink");
            throw null;
        }

        public final Socket h() {
            Socket socket = this.a;
            if (socket != null) {
                return socket;
            }
            kotlin.u.d.l.q("socket");
            throw null;
        }

        public final f2.h i() {
            f2.h hVar = this.c;
            if (hVar != null) {
                return hVar;
            }
            kotlin.u.d.l.q("source");
            throw null;
        }

        public final okhttp3.k0.f.e j() {
            return this.i;
        }

        public final b k(AbstractC0403d abstractC0403d) {
            kotlin.u.d.l.e(abstractC0403d, "listener");
            this.f6642e = abstractC0403d;
            return this;
        }

        public final b l(int i) {
            this.g = i;
            return this;
        }

        public final b m(Socket socket, String str, f2.h hVar, f2.g gVar) throws IOException {
            String str2;
            kotlin.u.d.l.e(socket, "socket");
            kotlin.u.d.l.e(str, "peerName");
            kotlin.u.d.l.e(hVar, "source");
            kotlin.u.d.l.e(gVar, "sink");
            this.a = socket;
            if (this.h) {
                str2 = okhttp3.k0.c.h + ' ' + str;
            } else {
                str2 = "MockWebServer " + str;
            }
            this.f6641b = str2;
            this.c = hVar;
            this.d = gVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    public static final class c {
        private c() {
        }

        public final okhttp3.internal.http2.l a() {
            return d.C;
        }

        public /* synthetic */ c(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.http2.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http2Connection.kt */
    public static abstract class AbstractC0403d {
        public static final AbstractC0403d a = new a();

        /* JADX INFO: renamed from: okhttp3.internal.http2.d$d$a */
        /* JADX INFO: compiled from: Http2Connection.kt */
        public static final class a extends AbstractC0403d {
            a() {
            }

            @Override // okhttp3.internal.http2.d.AbstractC0403d
            public void b(okhttp3.internal.http2.g gVar) throws IOException {
                kotlin.u.d.l.e(gVar, "stream");
                gVar.d(ErrorCode.REFUSED_STREAM, null);
            }
        }

        public void a(d dVar, okhttp3.internal.http2.l lVar) {
            kotlin.u.d.l.e(dVar, "connection");
            kotlin.u.d.l.e(lVar, "settings");
        }

        public abstract void b(okhttp3.internal.http2.g gVar) throws IOException;
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    public final class e implements okhttp3.internal.http2.f.c, kotlin.u.c.a<q> {
        private final okhttp3.internal.http2.f a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f6643b;

        /* JADX INFO: compiled from: TaskQueue.kt */
        public static final class a extends okhttp3.k0.f.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f6644e;
            final /* synthetic */ x f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z, String str2, boolean z2, e eVar, x xVar, boolean z3, okhttp3.internal.http2.l lVar, w wVar, x xVar2) {
                super(str2, z2);
                this.f6644e = eVar;
                this.f = xVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // okhttp3.k0.f.a
            public long f() {
                this.f6644e.f6643b.Y().a(this.f6644e.f6643b, (okhttp3.internal.http2.l) this.f.a);
                return -1L;
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        public static final class b extends okhttp3.k0.f.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ okhttp3.internal.http2.g f6645e;
            final /* synthetic */ e f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z, String str2, boolean z2, okhttp3.internal.http2.g gVar, e eVar, okhttp3.internal.http2.g gVar2, int i, List list, boolean z3) {
                super(str2, z2);
                this.f6645e = gVar;
                this.f = eVar;
            }

            @Override // okhttp3.k0.f.a
            public long f() {
                try {
                    this.f.f6643b.Y().b(this.f6645e);
                    return -1L;
                } catch (IOException e2) {
                    okhttp3.k0.j.h.c.g().k("Http2Connection.Listener failure for " + this.f.f6643b.T(), 4, e2);
                    try {
                        this.f6645e.d(ErrorCode.PROTOCOL_ERROR, e2);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        public static final class c extends okhttp3.k0.f.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f6646e;
            final /* synthetic */ int f;
            final /* synthetic */ int g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z, String str2, boolean z2, e eVar, int i, int i2) {
                super(str2, z2);
                this.f6646e = eVar;
                this.f = i;
                this.g = i2;
            }

            @Override // okhttp3.k0.f.a
            public long f() {
                this.f6646e.f6643b.Y0(true, this.f, this.g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.d$e$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TaskQueue.kt */
        public static final class C0404d extends okhttp3.k0.f.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f6647e;
            final /* synthetic */ boolean f;
            final /* synthetic */ okhttp3.internal.http2.l g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0404d(String str, boolean z, String str2, boolean z2, e eVar, boolean z3, okhttp3.internal.http2.l lVar) {
                super(str2, z2);
                this.f6647e = eVar;
                this.f = z3;
                this.g = lVar;
            }

            @Override // okhttp3.k0.f.a
            public long f() {
                this.f6647e.o(this.f, this.g);
                return -1L;
            }
        }

        public e(d dVar, okhttp3.internal.http2.f fVar) {
            kotlin.u.d.l.e(fVar, "reader");
            this.f6643b = dVar;
            this.a = fVar;
        }

        @Override // okhttp3.internal.http2.f.c
        public void a() {
        }

        @Override // okhttp3.internal.http2.f.c
        public void b(boolean z, okhttp3.internal.http2.l lVar) {
            kotlin.u.d.l.e(lVar, "settings");
            okhttp3.k0.f.d dVar = this.f6643b.i;
            String str = this.f6643b.T() + " applyAndAckSettings";
            dVar.i(new C0404d(str, true, str, true, this, z, lVar), 0L);
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ q c() throws Throwable {
            p();
            return q.a;
        }

        @Override // okhttp3.internal.http2.f.c
        public void d(boolean z, int i, int i2, List<okhttp3.internal.http2.a> list) {
            kotlin.u.d.l.e(list, "headerBlock");
            if (this.f6643b.N0(i)) {
                this.f6643b.K0(i, list, z);
                return;
            }
            synchronized (this.f6643b) {
                okhttp3.internal.http2.g gVarM0 = this.f6643b.m0(i);
                if (gVarM0 != null) {
                    q qVar = q.a;
                    gVarM0.x(okhttp3.k0.c.L(list), z);
                    return;
                }
                if (this.f6643b.g) {
                    return;
                }
                if (i <= this.f6643b.W()) {
                    return;
                }
                if (i % 2 == this.f6643b.a0() % 2) {
                    return;
                }
                okhttp3.internal.http2.g gVar = new okhttp3.internal.http2.g(i, this.f6643b, false, z, okhttp3.k0.c.L(list));
                this.f6643b.Q0(i);
                this.f6643b.r0().put(Integer.valueOf(i), gVar);
                okhttp3.k0.f.d dVarI = this.f6643b.h.i();
                String str = this.f6643b.T() + '[' + i + "] onStream";
                dVarI.i(new b(str, true, str, true, gVar, this, gVarM0, i, list, z), 0L);
            }
        }

        @Override // okhttp3.internal.http2.f.c
        public void g(int i, long j) {
            if (i != 0) {
                okhttp3.internal.http2.g gVarM0 = this.f6643b.m0(i);
                if (gVarM0 != null) {
                    synchronized (gVarM0) {
                        gVarM0.a(j);
                        q qVar = q.a;
                    }
                    return;
                }
                return;
            }
            synchronized (this.f6643b) {
                d dVar = this.f6643b;
                dVar.x = dVar.x0() + j;
                d dVar2 = this.f6643b;
                if (dVar2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                dVar2.notifyAll();
                q qVar2 = q.a;
            }
        }

        @Override // okhttp3.internal.http2.f.c
        public void h(boolean z, int i, f2.h hVar, int i2) throws IOException {
            kotlin.u.d.l.e(hVar, "source");
            if (this.f6643b.N0(i)) {
                this.f6643b.J0(i, hVar, i2, z);
                return;
            }
            okhttp3.internal.http2.g gVarM0 = this.f6643b.m0(i);
            if (gVarM0 == null) {
                this.f6643b.a1(i, ErrorCode.PROTOCOL_ERROR);
                long j = i2;
                this.f6643b.V0(j);
                hVar.e(j);
                return;
            }
            gVarM0.w(hVar, i2);
            if (z) {
                gVarM0.x(okhttp3.k0.c.f6677b, true);
            }
        }

        @Override // okhttp3.internal.http2.f.c
        public void i(boolean z, int i, int i2) {
            if (!z) {
                okhttp3.k0.f.d dVar = this.f6643b.i;
                String str = this.f6643b.T() + " ping";
                dVar.i(new c(str, true, str, true, this, i, i2), 0L);
                return;
            }
            synchronized (this.f6643b) {
                try {
                    if (i == 1) {
                        this.f6643b.n++;
                    } else if (i != 2) {
                        if (i == 3) {
                            this.f6643b.q++;
                            d dVar2 = this.f6643b;
                            if (dVar2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                            }
                            dVar2.notifyAll();
                        }
                        q qVar = q.a;
                    } else {
                        this.f6643b.p++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // okhttp3.internal.http2.f.c
        public void j(int i, int i2, int i3, boolean z) {
        }

        @Override // okhttp3.internal.http2.f.c
        public void k(int i, ErrorCode errorCode) {
            kotlin.u.d.l.e(errorCode, "errorCode");
            if (this.f6643b.N0(i)) {
                this.f6643b.M0(i, errorCode);
                return;
            }
            okhttp3.internal.http2.g gVarO0 = this.f6643b.O0(i);
            if (gVarO0 != null) {
                gVarO0.y(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.f.c
        public void m(int i, int i2, List<okhttp3.internal.http2.a> list) {
            kotlin.u.d.l.e(list, "requestHeaders");
            this.f6643b.L0(i2, list);
        }

        @Override // okhttp3.internal.http2.f.c
        public void n(int i, ErrorCode errorCode, f2.i iVar) {
            int i2;
            okhttp3.internal.http2.g[] gVarArr;
            kotlin.u.d.l.e(errorCode, "errorCode");
            kotlin.u.d.l.e(iVar, "debugData");
            iVar.v();
            synchronized (this.f6643b) {
                Object[] array = this.f6643b.r0().values().toArray(new okhttp3.internal.http2.g[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                gVarArr = (okhttp3.internal.http2.g[]) array;
                this.f6643b.g = true;
                q qVar = q.a;
            }
            for (okhttp3.internal.http2.g gVar : gVarArr) {
                if (gVar.j() > i && gVar.t()) {
                    gVar.y(ErrorCode.REFUSED_STREAM);
                    this.f6643b.O0(gVar.j());
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void o(boolean z, okhttp3.internal.http2.l lVar) {
            d dVar;
            T t2;
            T t3;
            kotlin.u.d.l.e(lVar, "settings");
            w wVar = new w();
            x xVar = new x();
            x xVar2 = new x();
            synchronized (this.f6643b.y0()) {
                d dVar2 = this.f6643b;
                synchronized (dVar2) {
                    try {
                        okhttp3.internal.http2.l lVarJ0 = this.f6643b.j0();
                        if (z) {
                            t2 = lVar;
                        } else {
                            okhttp3.internal.http2.l lVar2 = new okhttp3.internal.http2.l();
                            lVar2.g(lVarJ0);
                            lVar2.g(lVar);
                            q qVar = q.a;
                            t2 = lVar2;
                        }
                        xVar2.a = t2;
                        long jC = ((long) ((okhttp3.internal.http2.l) t2).c()) - ((long) lVarJ0.c());
                        wVar.a = jC;
                        if (jC == 0 || this.f6643b.r0().isEmpty()) {
                            t3 = 0;
                        } else {
                            Object[] array = this.f6643b.r0().values().toArray(new okhttp3.internal.http2.g[0]);
                            if (array == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                            t3 = (okhttp3.internal.http2.g[]) array;
                        }
                        xVar.a = t3;
                        this.f6643b.R0((okhttp3.internal.http2.l) xVar2.a);
                        okhttp3.k0.f.d dVar3 = this.f6643b.k;
                        String str = this.f6643b.T() + " onSettings";
                        dVar = dVar2;
                        try {
                            dVar3.i(new a(str, true, str, true, this, xVar2, z, lVar, wVar, xVar), 0L);
                            q qVar2 = q.a;
                            try {
                                this.f6643b.y0().a((okhttp3.internal.http2.l) xVar2.a);
                            } catch (IOException e2) {
                                this.f6643b.L(e2);
                            }
                            q qVar3 = q.a;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        dVar = dVar2;
                    }
                }
            }
            T t4 = xVar.a;
            if (((okhttp3.internal.http2.g[]) t4) != null) {
                okhttp3.internal.http2.g[] gVarArr = (okhttp3.internal.http2.g[]) t4;
                kotlin.u.d.l.c(gVarArr);
                for (okhttp3.internal.http2.g gVar : gVarArr) {
                    synchronized (gVar) {
                        gVar.a(wVar.a);
                        q qVar4 = q.a;
                    }
                }
            }
        }

        public void p() throws Throwable {
            ErrorCode errorCode;
            ErrorCode errorCode2;
            ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
            IOException e2 = null;
            try {
                this.a.c(this);
                while (this.a.b(false, this)) {
                }
                errorCode = ErrorCode.NO_ERROR;
                try {
                    try {
                        errorCode2 = ErrorCode.CANCEL;
                    } catch (IOException e3) {
                        e2 = e3;
                        errorCode = ErrorCode.PROTOCOL_ERROR;
                        errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f6643b.J(errorCode, errorCode3, e2);
                    okhttp3.k0.c.j(this.a);
                    throw th;
                }
            } catch (IOException e4) {
                e2 = e4;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode3;
                this.f6643b.J(errorCode, errorCode3, e2);
                okhttp3.k0.c.j(this.a);
                throw th;
            }
            this.f6643b.J(errorCode, errorCode2, e2);
            okhttp3.k0.c.j(this.a);
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class f extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6648e;
        final /* synthetic */ int f;
        final /* synthetic */ f2.f g;
        final /* synthetic */ int h;
        final /* synthetic */ boolean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z, String str2, boolean z2, d dVar, int i, f2.f fVar, int i2, boolean z3) {
            super(str2, z2);
            this.f6648e = dVar;
            this.f = i;
            this.g = fVar;
            this.h = i2;
            this.i = z3;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            try {
                boolean zD = this.f6648e.l.d(this.f, this.g, this.h, this.i);
                if (zD) {
                    this.f6648e.y0().x(this.f, ErrorCode.CANCEL);
                }
                if (!zD && !this.i) {
                    return -1L;
                }
                synchronized (this.f6648e) {
                    this.f6648e.B.remove(Integer.valueOf(this.f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class g extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6649e;
        final /* synthetic */ int f;
        final /* synthetic */ List g;
        final /* synthetic */ boolean h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z, String str2, boolean z2, d dVar, int i, List list, boolean z3) {
            super(str2, z2);
            this.f6649e = dVar;
            this.f = i;
            this.g = list;
            this.h = z3;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            boolean zB = this.f6649e.l.b(this.f, this.g, this.h);
            if (zB) {
                try {
                    this.f6649e.y0().x(this.f, ErrorCode.CANCEL);
                } catch (IOException unused) {
                    return -1L;
                }
            }
            if (!zB && !this.h) {
                return -1L;
            }
            synchronized (this.f6649e) {
                this.f6649e.B.remove(Integer.valueOf(this.f));
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class h extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6650e;
        final /* synthetic */ int f;
        final /* synthetic */ List g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z, String str2, boolean z2, d dVar, int i, List list) {
            super(str2, z2);
            this.f6650e = dVar;
            this.f = i;
            this.g = list;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            if (!this.f6650e.l.a(this.f, this.g)) {
                return -1L;
            }
            try {
                this.f6650e.y0().x(this.f, ErrorCode.CANCEL);
                synchronized (this.f6650e) {
                    this.f6650e.B.remove(Integer.valueOf(this.f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class i extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6651e;
        final /* synthetic */ int f;
        final /* synthetic */ ErrorCode g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z, String str2, boolean z2, d dVar, int i, ErrorCode errorCode) {
            super(str2, z2);
            this.f6651e = dVar;
            this.f = i;
            this.g = errorCode;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            this.f6651e.l.c(this.f, this.g);
            synchronized (this.f6651e) {
                this.f6651e.B.remove(Integer.valueOf(this.f));
                q qVar = q.a;
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class j extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6652e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, boolean z, String str2, boolean z2, d dVar) {
            super(str2, z2);
            this.f6652e = dVar;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            this.f6652e.Y0(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class k extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6653e;
        final /* synthetic */ int f;
        final /* synthetic */ ErrorCode g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z, String str2, boolean z2, d dVar, int i, ErrorCode errorCode) {
            super(str2, z2);
            this.f6653e = dVar;
            this.f = i;
            this.g = errorCode;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            try {
                this.f6653e.Z0(this.f, this.g);
                return -1L;
            } catch (IOException e2) {
                this.f6653e.L(e2);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class l extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6654e;
        final /* synthetic */ int f;
        final /* synthetic */ long g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z, String str2, boolean z2, d dVar, int i, long j) {
            super(str2, z2);
            this.f6654e = dVar;
            this.f = i;
            this.g = j;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            try {
                this.f6654e.y0().z(this.f, this.g);
                return -1L;
            } catch (IOException e2) {
                this.f6654e.L(e2);
                return -1L;
            }
        }
    }

    static {
        okhttp3.internal.http2.l lVar = new okhttp3.internal.http2.l();
        lVar.h(7, 65535);
        lVar.h(5, 16384);
        C = lVar;
    }

    public d(b bVar) {
        kotlin.u.d.l.e(bVar, "builder");
        this.a = bVar.b();
        this.f6636b = bVar.d();
        this.c = new LinkedHashMap();
        this.d = bVar.c();
        this.f = bVar.b() ? 3 : 2;
        okhttp3.k0.f.e eVarJ = bVar.j();
        this.h = eVarJ;
        this.i = eVarJ.i();
        this.j = this.h.i();
        this.k = this.h.i();
        this.l = bVar.f();
        okhttp3.internal.http2.l lVar = new okhttp3.internal.http2.l();
        if (bVar.b()) {
            lVar.h(7, 16777216);
        }
        q qVar = q.a;
        this.s = lVar;
        okhttp3.internal.http2.l lVar2 = C;
        this.f6638t = lVar2;
        this.x = lVar2.c();
        this.y = bVar.h();
        this.z = new okhttp3.internal.http2.h(bVar.g(), this.a);
        this.A = new e(this, new okhttp3.internal.http2.f(bVar.i(), this.a));
        this.B = new LinkedHashSet();
        if (bVar.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(bVar.e());
            okhttp3.k0.f.d dVar = this.i;
            String str = this.d + " ping";
            dVar.i(new a(str, str, this, nanos), nanos);
        }
    }

    private final okhttp3.internal.http2.g A0(int i2, List<okhttp3.internal.http2.a> list, boolean z) throws IOException {
        int i3;
        okhttp3.internal.http2.g gVar;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.z) {
            synchronized (this) {
                if (this.f > 1073741823) {
                    S0(ErrorCode.REFUSED_STREAM);
                }
                if (this.g) {
                    throw new ConnectionShutdownException();
                }
                i3 = this.f;
                this.f += 2;
                gVar = new okhttp3.internal.http2.g(i3, this, z3, false, null);
                z2 = !z || this.w >= this.x || gVar.r() >= gVar.q();
                if (gVar.u()) {
                    this.c.put(Integer.valueOf(i3), gVar);
                }
                q qVar = q.a;
            }
            if (i2 == 0) {
                this.z.m(z3, i3, list);
            } else {
                if (!(true ^ this.a)) {
                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());
                }
                this.z.w(i2, i3, list);
            }
            q qVar2 = q.a;
        }
        if (z2) {
            this.z.flush();
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        J(errorCode, errorCode, iOException);
    }

    public static /* synthetic */ void U0(d dVar, boolean z, okhttp3.k0.f.e eVar, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if ((i2 & 2) != 0) {
            eVar = okhttp3.k0.f.e.h;
        }
        dVar.T0(z, eVar);
    }

    public final okhttp3.internal.http2.g F0(List<okhttp3.internal.http2.a> list, boolean z) throws IOException {
        kotlin.u.d.l.e(list, "requestHeaders");
        return A0(0, list, z);
    }

    public final void J(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        int i2;
        kotlin.u.d.l.e(errorCode, "connectionCode");
        kotlin.u.d.l.e(errorCode2, "streamCode");
        if (okhttp3.k0.c.g && Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST NOT hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        try {
            S0(errorCode);
        } catch (IOException unused) {
        }
        okhttp3.internal.http2.g[] gVarArr = null;
        synchronized (this) {
            if (!this.c.isEmpty()) {
                Object[] array = this.c.values().toArray(new okhttp3.internal.http2.g[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                gVarArr = (okhttp3.internal.http2.g[]) array;
                this.c.clear();
            }
            q qVar = q.a;
        }
        if (gVarArr != null) {
            for (okhttp3.internal.http2.g gVar : gVarArr) {
                try {
                    gVar.d(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.z.close();
        } catch (IOException unused3) {
        }
        try {
            this.y.close();
        } catch (IOException unused4) {
        }
        this.i.n();
        this.j.n();
        this.k.n();
    }

    public final void J0(int i2, f2.h hVar, int i3, boolean z) throws IOException {
        kotlin.u.d.l.e(hVar, "source");
        f2.f fVar = new f2.f();
        long j2 = i3;
        hVar.C0(j2);
        hVar.u0(fVar, j2);
        okhttp3.k0.f.d dVar = this.j;
        String str = this.d + '[' + i2 + "] onData";
        dVar.i(new f(str, true, str, true, this, i2, fVar, i3, z), 0L);
    }

    public final void K0(int i2, List<okhttp3.internal.http2.a> list, boolean z) {
        kotlin.u.d.l.e(list, "requestHeaders");
        okhttp3.k0.f.d dVar = this.j;
        String str = this.d + '[' + i2 + "] onHeaders";
        dVar.i(new g(str, true, str, true, this, i2, list, z), 0L);
    }

    public final void L0(int i2, List<okhttp3.internal.http2.a> list) {
        kotlin.u.d.l.e(list, "requestHeaders");
        synchronized (this) {
            if (this.B.contains(Integer.valueOf(i2))) {
                a1(i2, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.B.add(Integer.valueOf(i2));
            okhttp3.k0.f.d dVar = this.j;
            String str = this.d + '[' + i2 + "] onRequest";
            dVar.i(new h(str, true, str, true, this, i2, list), 0L);
        }
    }

    public final void M0(int i2, ErrorCode errorCode) {
        kotlin.u.d.l.e(errorCode, "errorCode");
        okhttp3.k0.f.d dVar = this.j;
        String str = this.d + '[' + i2 + "] onReset";
        dVar.i(new i(str, true, str, true, this, i2, errorCode), 0L);
    }

    public final boolean N() {
        return this.a;
    }

    public final boolean N0(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    public final synchronized okhttp3.internal.http2.g O0(int i2) {
        okhttp3.internal.http2.g gVarRemove;
        gVarRemove = this.c.remove(Integer.valueOf(i2));
        notifyAll();
        return gVarRemove;
    }

    public final void P0() {
        synchronized (this) {
            if (this.p < this.o) {
                return;
            }
            this.o++;
            this.r = System.nanoTime() + ((long) 1000000000);
            q qVar = q.a;
            okhttp3.k0.f.d dVar = this.i;
            String str = this.d + " ping";
            dVar.i(new j(str, true, str, true, this), 0L);
        }
    }

    public final void Q0(int i2) {
        this.f6637e = i2;
    }

    public final void R0(okhttp3.internal.http2.l lVar) {
        kotlin.u.d.l.e(lVar, "<set-?>");
        this.f6638t = lVar;
    }

    public final void S0(ErrorCode errorCode) throws IOException {
        kotlin.u.d.l.e(errorCode, "statusCode");
        synchronized (this.z) {
            synchronized (this) {
                if (this.g) {
                    return;
                }
                this.g = true;
                int i2 = this.f6637e;
                q qVar = q.a;
                this.z.l(i2, errorCode, okhttp3.k0.c.a);
                q qVar2 = q.a;
            }
        }
    }

    public final String T() {
        return this.d;
    }

    public final void T0(boolean z, okhttp3.k0.f.e eVar) throws IOException {
        kotlin.u.d.l.e(eVar, "taskRunner");
        if (z) {
            this.z.b();
            this.z.y(this.s);
            int iC = this.s.c();
            if (iC != 65535) {
                this.z.z(0, iC - 65535);
            }
        }
        okhttp3.k0.f.d dVarI = eVar.i();
        String str = this.d;
        dVarI.i(new okhttp3.k0.f.c(this.A, str, true, str, true), 0L);
    }

    public final synchronized void V0(long j2) {
        long j3 = this.f6639u + j2;
        this.f6639u = j3;
        long j4 = j3 - this.v;
        if (j4 >= this.s.c() / 2) {
            b1(0, j4);
            this.v += j4;
        }
    }

    public final int W() {
        return this.f6637e;
    }

    public final void W0(int i2, boolean z, f2.f fVar, long j2) throws IOException {
        int iMin;
        long j3;
        if (j2 == 0) {
            this.z.c(z, i2, fVar, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (this.w >= this.x) {
                    try {
                        if (!this.c.containsKey(Integer.valueOf(i2))) {
                            throw new IOException("stream closed");
                        }
                        wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                    throw th;
                }
                iMin = Math.min((int) Math.min(j2, this.x - this.w), this.z.p());
                j3 = iMin;
                this.w += j3;
                q qVar = q.a;
            }
            j2 -= j3;
            this.z.c(z && j2 == 0, i2, fVar, iMin);
        }
    }

    public final void X0(int i2, boolean z, List<okhttp3.internal.http2.a> list) throws IOException {
        kotlin.u.d.l.e(list, "alternating");
        this.z.m(z, i2, list);
    }

    public final AbstractC0403d Y() {
        return this.f6636b;
    }

    public final void Y0(boolean z, int i2, int i3) {
        try {
            this.z.s(z, i2, i3);
        } catch (IOException e2) {
            L(e2);
        }
    }

    public final void Z0(int i2, ErrorCode errorCode) throws IOException {
        kotlin.u.d.l.e(errorCode, "statusCode");
        this.z.x(i2, errorCode);
    }

    public final int a0() {
        return this.f;
    }

    public final void a1(int i2, ErrorCode errorCode) {
        kotlin.u.d.l.e(errorCode, "errorCode");
        okhttp3.k0.f.d dVar = this.i;
        String str = this.d + '[' + i2 + "] writeSynReset";
        dVar.i(new k(str, true, str, true, this, i2, errorCode), 0L);
    }

    public final void b1(int i2, long j2) {
        okhttp3.k0.f.d dVar = this.i;
        String str = this.d + '[' + i2 + "] windowUpdate";
        dVar.i(new l(str, true, str, true, this, i2, j2), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        J(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void flush() throws IOException {
        this.z.flush();
    }

    public final okhttp3.internal.http2.l i0() {
        return this.s;
    }

    public final okhttp3.internal.http2.l j0() {
        return this.f6638t;
    }

    public final synchronized okhttp3.internal.http2.g m0(int i2) {
        return this.c.get(Integer.valueOf(i2));
    }

    public final Map<Integer, okhttp3.internal.http2.g> r0() {
        return this.c;
    }

    public final long x0() {
        return this.x;
    }

    public final okhttp3.internal.http2.h y0() {
        return this.z;
    }

    public final synchronized boolean z0(long j2) {
        if (this.g) {
            return false;
        }
        return this.p >= this.o || j2 < this.r;
    }
}
