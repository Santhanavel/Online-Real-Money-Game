package okhttp3.k0.m;

import com.reactnativecommunity.webview.RNCWebViewManager;
import f2.i;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.collections.n;
import kotlin.q;
import kotlin.text.p;
import kotlin.u.d.l;
import kotlin.u.d.v;
import kotlin.u.d.x;
import okhttp3.Protocol;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.j0;
import okhttp3.u;

/* JADX INFO: compiled from: RealWebSocket.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements i0, okhttp3.k0.m.g.a {
    private static final List<Protocol> z = n.d(Protocol.HTTP_1_1);
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private okhttp3.f f6738b;
    private okhttp3.k0.f.a c;
    private okhttp3.k0.m.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f6739e;
    private okhttp3.k0.f.d f;
    private String g;
    private c h;
    private final ArrayDeque<i> i;
    private final ArrayDeque<Object> j;
    private long k;
    private boolean l;
    private int m;
    private String n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final d0 f6740t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final j0 f6741u;
    private final Random v;
    private final long w;
    private okhttp3.k0.m.e x;
    private long y;

    /* JADX INFO: compiled from: RealWebSocket.kt */
    public static final class a {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f6742b;
        private final long c;

        public a(int i, i iVar, long j) {
            this.a = i;
            this.f6742b = iVar;
            this.c = j;
        }

        public final long a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final i c() {
            return this.f6742b;
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    public static final class b {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f6743b;

        public b(int i, i iVar) {
            l.e(iVar, Labels.Device.DATA);
            this.a = i;
            this.f6743b = iVar;
        }

        public final i a() {
            return this.f6743b;
        }

        public final int b() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    public static abstract class c implements Closeable {
        private final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f2.h f6744b;
        private final f2.g c;

        public c(boolean z, f2.h hVar, f2.g gVar) {
            l.e(hVar, "source");
            l.e(gVar, "sink");
            this.a = z;
            this.f6744b = hVar;
            this.c = gVar;
        }

        public final boolean a() {
            return this.a;
        }

        public final f2.g b() {
            return this.c;
        }

        public final f2.h c() {
            return this.f6744b;
        }
    }

    /* JADX INFO: renamed from: okhttp3.k0.m.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RealWebSocket.kt */
    private final class C0413d extends okhttp3.k0.f.a {
        public C0413d() {
            super(d.this.g + " writer", false, 2, null);
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            try {
                return d.this.x() ? 0L : -1L;
            } catch (IOException e2) {
                d.this.q(e2, null);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    public static final class e implements okhttp3.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f6746b;

        e(d0 d0Var) {
            this.f6746b = d0Var;
        }

        @Override // okhttp3.g
        public void c(okhttp3.f fVar, f0 f0Var) throws IOException {
            l.e(fVar, "call");
            l.e(f0Var, "response");
            okhttp3.internal.connection.c cVarL = f0Var.l();
            try {
                d.this.n(f0Var, cVarL);
                l.c(cVarL);
                c cVarM = cVarL.m();
                okhttp3.k0.m.e eVarA = okhttp3.k0.m.e.g.a(f0Var.x());
                d.this.x = eVarA;
                if (!d.this.t(eVarA)) {
                    synchronized (d.this) {
                        d.this.j.clear();
                        d.this.f(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    d.this.s(okhttp3.k0.c.h + " WebSocket " + this.f6746b.l().o(), cVarM);
                    d.this.r().A(d.this, f0Var);
                    d.this.u();
                } catch (Exception e2) {
                    d.this.q(e2, null);
                }
            } catch (IOException e3) {
                if (cVarL != null) {
                    cVarL.u();
                }
                d.this.q(e3, f0Var);
                okhttp3.k0.c.j(f0Var);
            }
        }

        @Override // okhttp3.g
        public void d(okhttp3.f fVar, IOException iOException) {
            l.e(fVar, "call");
            l.e(iOException, "e");
            d.this.q(iOException, null);
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class f extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f6747e;
        final /* synthetic */ d f;
        final /* synthetic */ c g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, String str2, long j, d dVar, String str3, c cVar, okhttp3.k0.m.e eVar) {
            super(str2, false, 2, null);
            this.f6747e = j;
            this.f = dVar;
            this.g = cVar;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            this.f.y();
            return this.f6747e;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    public static final class g extends okhttp3.k0.f.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6748e;
        final /* synthetic */ h f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z, String str2, boolean z2, d dVar, h hVar, i iVar, x xVar, v vVar, x xVar2, x xVar3, x xVar4, x xVar5) {
            super(str2, z2);
            this.f6748e = dVar;
            this.f = hVar;
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            this.f6748e.m();
            return -1L;
        }
    }

    public d(okhttp3.k0.f.e eVar, d0 d0Var, j0 j0Var, Random random, long j, okhttp3.k0.m.e eVar2, long j2) {
        l.e(eVar, "taskRunner");
        l.e(d0Var, "originalRequest");
        l.e(j0Var, "listener");
        l.e(random, "random");
        this.f6740t = d0Var;
        this.f6741u = j0Var;
        this.v = random;
        this.w = j;
        this.x = eVar2;
        this.y = j2;
        this.f = eVar.i();
        this.i = new ArrayDeque<>();
        this.j = new ArrayDeque<>();
        this.m = -1;
        if (!l.a("GET", this.f6740t.h())) {
            throw new IllegalArgumentException(("Request must be GET: " + this.f6740t.h()).toString());
        }
        i.a aVar = i.f5612e;
        byte[] bArr = new byte[16];
        this.v.nextBytes(bArr);
        q qVar = q.a;
        this.a = i.a.g(aVar, bArr, 0, 0, 3, null).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t(okhttp3.k0.m.e eVar) {
        if (eVar.f || eVar.f6749b != null) {
            return false;
        }
        Integer num = eVar.d;
        if (num == null) {
            return true;
        }
        int iIntValue = num.intValue();
        return 8 <= iIntValue && 15 >= iIntValue;
    }

    private final void v() {
        if (!okhttp3.k0.c.g || Thread.holdsLock(this)) {
            okhttp3.k0.f.a aVar = this.c;
            if (aVar != null) {
                okhttp3.k0.f.d.j(this.f, aVar, 0L, 2, null);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        l.d(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(this);
        throw new AssertionError(sb.toString());
    }

    private final synchronized boolean w(i iVar, int i) {
        if (!this.o && !this.l) {
            if (this.k + ((long) iVar.v()) > 16777216) {
                f(RNCWebViewManager.COMMAND_CLEAR_CACHE, null);
                return false;
            }
            this.k += (long) iVar.v();
            this.j.add(new b(i, iVar));
            v();
            return true;
        }
        return false;
    }

    @Override // okhttp3.i0
    public d0 H() {
        return this.f6740t;
    }

    @Override // okhttp3.i0
    public boolean a(i iVar) {
        l.e(iVar, "bytes");
        return w(iVar, 2);
    }

    @Override // okhttp3.i0
    public boolean b(String str) {
        l.e(str, "text");
        return w(i.f5612e.d(str), 1);
    }

    @Override // okhttp3.k0.m.g.a
    public void c(i iVar) throws IOException {
        l.e(iVar, "bytes");
        this.f6741u.z(this, iVar);
    }

    @Override // okhttp3.k0.m.g.a
    public void d(String str) throws IOException {
        l.e(str, "text");
        this.f6741u.y(this, str);
    }

    @Override // okhttp3.k0.m.g.a
    public synchronized void e(i iVar) {
        l.e(iVar, PaymentConstants.PAYLOAD);
        if (!this.o && (!this.l || !this.j.isEmpty())) {
            this.i.add(iVar);
            v();
            this.q++;
        }
    }

    @Override // okhttp3.i0
    public boolean f(int i, String str) {
        return o(i, str, 60000L);
    }

    @Override // okhttp3.k0.m.g.a
    public synchronized void g(i iVar) {
        l.e(iVar, PaymentConstants.PAYLOAD);
        this.r++;
        this.s = false;
    }

    @Override // okhttp3.k0.m.g.a
    public void h(int i, String str) {
        c cVar;
        okhttp3.k0.m.g gVar;
        h hVar;
        l.e(str, "reason");
        boolean z2 = true;
        if (!(i != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        synchronized (this) {
            if (this.m != -1) {
                z2 = false;
            }
            if (!z2) {
                throw new IllegalStateException("already closed".toString());
            }
            this.m = i;
            this.n = str;
            cVar = null;
            if (this.l && this.j.isEmpty()) {
                c cVar2 = this.h;
                this.h = null;
                gVar = this.d;
                this.d = null;
                hVar = this.f6739e;
                this.f6739e = null;
                this.f.n();
                cVar = cVar2;
            } else {
                gVar = null;
                hVar = null;
            }
            q qVar = q.a;
        }
        try {
            this.f6741u.w(this, i, str);
            if (cVar != null) {
                this.f6741u.v(this, i, str);
            }
        } finally {
            if (cVar != null) {
                okhttp3.k0.c.j(cVar);
            }
            if (gVar != null) {
                okhttp3.k0.c.j(gVar);
            }
            if (hVar != null) {
                okhttp3.k0.c.j(hVar);
            }
        }
    }

    public void m() {
        okhttp3.f fVar = this.f6738b;
        l.c(fVar);
        fVar.cancel();
    }

    public final void n(f0 f0Var, okhttp3.internal.connection.c cVar) throws IOException {
        l.e(f0Var, "response");
        if (f0Var.g() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + f0Var.g() + ' ' + f0Var.z() + '\'');
        }
        String strW = f0.w(f0Var, "Connection", null, 2, null);
        if (!p.o("Upgrade", strW, true)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + strW + '\'');
        }
        String strW2 = f0.w(f0Var, "Upgrade", null, 2, null);
        if (!p.o("websocket", strW2, true)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + strW2 + '\'');
        }
        String strW3 = f0.w(f0Var, "Sec-WebSocket-Accept", null, 2, null);
        String strA = i.f5612e.d(this.a + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").t().a();
        if (!(!l.a(strA, strW3))) {
            if (cVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strA + "' but was '" + strW3 + '\'');
    }

    public final synchronized boolean o(int i, String str, long j) {
        okhttp3.k0.m.f.a.c(i);
        i iVarD = null;
        if (str != null) {
            iVarD = i.f5612e.d(str);
            if (!(((long) iVarD.v()) <= 123)) {
                throw new IllegalArgumentException(("reason.size() > 123: " + str).toString());
            }
        }
        if (!this.o && !this.l) {
            this.l = true;
            this.j.add(new a(i, iVarD, j));
            v();
            return true;
        }
        return false;
    }

    public final void p(c0 c0Var) {
        l.e(c0Var, "client");
        if (this.f6740t.d("Sec-WebSocket-Extensions") != null) {
            q(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        c0.a aVarY = c0Var.y();
        aVarY.i(u.a);
        aVarY.R(z);
        c0 c0VarC = aVarY.c();
        d0.a aVarI = this.f6740t.i();
        aVarI.e("Upgrade", "websocket");
        aVarI.e("Connection", "Upgrade");
        aVarI.e("Sec-WebSocket-Key", this.a);
        aVarI.e("Sec-WebSocket-Version", "13");
        aVarI.e("Sec-WebSocket-Extensions", "permessage-deflate");
        d0 d0VarB = aVarI.b();
        okhttp3.internal.connection.e eVar = new okhttp3.internal.connection.e(c0VarC, d0VarB, true);
        this.f6738b = eVar;
        l.c(eVar);
        eVar.L(new e(d0VarB));
    }

    public final void q(Exception exc, f0 f0Var) {
        l.e(exc, "e");
        synchronized (this) {
            if (this.o) {
                return;
            }
            this.o = true;
            c cVar = this.h;
            this.h = null;
            okhttp3.k0.m.g gVar = this.d;
            this.d = null;
            h hVar = this.f6739e;
            this.f6739e = null;
            this.f.n();
            q qVar = q.a;
            try {
                this.f6741u.x(this, exc, f0Var);
            } finally {
                if (cVar != null) {
                    okhttp3.k0.c.j(cVar);
                }
                if (gVar != null) {
                    okhttp3.k0.c.j(gVar);
                }
                if (hVar != null) {
                    okhttp3.k0.c.j(hVar);
                }
            }
        }
    }

    public final j0 r() {
        return this.f6741u;
    }

    public final void s(String str, c cVar) throws IOException {
        l.e(str, "name");
        l.e(cVar, "streams");
        okhttp3.k0.m.e eVar = this.x;
        l.c(eVar);
        synchronized (this) {
            this.g = str;
            this.h = cVar;
            this.f6739e = new h(cVar.a(), cVar.b(), this.v, eVar.a, eVar.a(cVar.a()), this.y);
            this.c = new C0413d();
            if (this.w != 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(this.w);
                String str2 = str + " ping";
                this.f.i(new f(str2, str2, nanos, this, str, cVar, eVar), nanos);
            }
            if (!this.j.isEmpty()) {
                v();
            }
            q qVar = q.a;
        }
        this.d = new okhttp3.k0.m.g(cVar.a(), cVar.c(), this, eVar.a, eVar.a(!cVar.a()));
    }

    public final void u() throws IOException {
        while (this.m == -1) {
            okhttp3.k0.m.g gVar = this.d;
            l.c(gVar);
            gVar.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x017b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0186  */
    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, okhttp3.k0.m.h] */
    /* JADX WARN: Type inference failed for: r1v13, types: [kotlin.u.d.x] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v17, types: [T, okhttp3.k0.m.d$c] */
    /* JADX WARN: Type inference failed for: r2v18, types: [T, okhttp3.k0.m.g] */
    /* JADX WARN: Type inference failed for: r2v19, types: [T, okhttp3.k0.m.h] */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [f2.i] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.String] */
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
    public final boolean x() throws Throwable {
        x xVar;
        x xVar2;
        x xVar3;
        x xVar4;
        c cVar;
        okhttp3.k0.m.g gVar;
        h hVar;
        x xVar5;
        c cVar2;
        okhttp3.k0.m.g gVar2;
        h hVar2;
        x xVar6 = new x();
        xVar6.a = null;
        v vVar = new v();
        vVar.a = -1;
        x xVar7 = new x();
        xVar7.a = null;
        x xVar8 = new x();
        xVar8.a = null;
        x xVar9 = new x();
        xVar9.a = null;
        x xVar10 = new x();
        xVar10.a = null;
        synchronized (this) {
            if (this.o) {
                return false;
            }
            h hVar3 = this.f6739e;
            i iVarPoll = this.i.poll();
            if (iVarPoll == null) {
                ?? Poll = this.j.poll();
                xVar6.a = Poll;
                if (Poll instanceof a) {
                    int i = this.m;
                    vVar.a = i;
                    xVar7.a = this.n;
                    if (i != -1) {
                        xVar8.a = this.h;
                        this.h = null;
                        xVar9.a = this.d;
                        this.d = null;
                        xVar10.a = this.f6739e;
                        this.f6739e = null;
                        this.f.n();
                        xVar = xVar10;
                        xVar2 = xVar9;
                    } else {
                        T t2 = xVar6.a;
                        if (t2 == 0) {
                            throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close");
                        }
                        long jA = ((a) t2).a();
                        okhttp3.k0.f.d dVar = this.f;
                        String str = this.g + " cancel";
                        xVar = xVar10;
                        xVar2 = xVar9;
                        dVar.i(new g(str, true, str, true, this, hVar3, iVarPoll, xVar6, vVar, xVar7, xVar8, xVar2, xVar), TimeUnit.MILLISECONDS.toNanos(jA));
                    }
                } else {
                    xVar = xVar10;
                    xVar2 = xVar9;
                    if (Poll == 0) {
                        return false;
                    }
                }
            } else {
                xVar = xVar10;
                xVar2 = xVar9;
            }
            q qVar = q.a;
            x xVar11 = iVarPoll;
            try {
                if (xVar11 == 0) {
                    xVar4 = hVar3;
                    if (xVar6.a instanceof b) {
                        T t3 = xVar6.a;
                        if (t3 == 0) {
                            throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Message");
                        }
                        b bVar = (b) t3;
                        l.c(xVar4);
                        xVar4.c(bVar.b(), bVar.a());
                        synchronized (this) {
                            this.k -= (long) bVar.a().v();
                            q qVar2 = q.a;
                        }
                    } else {
                        xVar3 = xVar6.a instanceof a;
                        try {
                            if (xVar3 == 0) {
                                throw new AssertionError();
                            }
                            T t4 = xVar6.a;
                            if (t4 == 0) {
                                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.ws.RealWebSocket.Close");
                            }
                            a aVar = (a) t4;
                            l.c(xVar4);
                            xVar4.a(aVar.b(), aVar.c());
                            xVar4 = xVar8;
                            try {
                                c cVar3 = (c) xVar4.a;
                                xVar5 = xVar4;
                                if (cVar3 != null) {
                                    j0 j0Var = this.f6741u;
                                    int i2 = vVar.a;
                                    String str2 = (String) xVar7.a;
                                    l.c(str2);
                                    j0Var.v(this, i2, str2);
                                    xVar5 = xVar4;
                                }
                            } catch (Throwable th) {
                                th = th;
                                xVar11 = xVar;
                                xVar3 = xVar2;
                                cVar = (c) xVar4.a;
                                if (cVar != null) {
                                    okhttp3.k0.c.j(cVar);
                                }
                                gVar = (okhttp3.k0.m.g) xVar3.a;
                                if (gVar != null) {
                                    okhttp3.k0.c.j(gVar);
                                }
                                hVar = (h) xVar11.a;
                                if (hVar != null) {
                                    okhttp3.k0.c.j(hVar);
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    cVar2 = (c) xVar5.a;
                    if (cVar2 != null) {
                        okhttp3.k0.c.j(cVar2);
                    }
                    gVar2 = (okhttp3.k0.m.g) xVar2.a;
                    if (gVar2 != null) {
                        okhttp3.k0.c.j(gVar2);
                    }
                    hVar2 = (h) xVar.a;
                    if (hVar2 != null) {
                        okhttp3.k0.c.j(hVar2);
                    }
                    return true;
                }
                l.c(hVar3);
                hVar3.g(xVar11);
                xVar5 = xVar8;
                cVar2 = (c) xVar5.a;
                if (cVar2 != null) {
                    okhttp3.k0.c.j(cVar2);
                }
                gVar2 = (okhttp3.k0.m.g) xVar2.a;
                if (gVar2 != null) {
                    okhttp3.k0.c.j(gVar2);
                }
                hVar2 = (h) xVar.a;
                if (hVar2 != null) {
                    okhttp3.k0.c.j(hVar2);
                }
                return true;
            } catch (Throwable th3) {
                th = th3;
                xVar11 = xVar;
                xVar3 = xVar2;
                xVar4 = xVar8;
                cVar = (c) xVar4.a;
                if (cVar != null) {
                    okhttp3.k0.c.j(cVar);
                }
                gVar = (okhttp3.k0.m.g) xVar3.a;
                if (gVar != null) {
                    okhttp3.k0.c.j(gVar);
                }
                hVar = (h) xVar11.a;
                if (hVar != null) {
                    okhttp3.k0.c.j(hVar);
                }
                throw th;
            }
        }
    }

    public final void y() {
        synchronized (this) {
            if (this.o) {
                return;
            }
            h hVar = this.f6739e;
            if (hVar != null) {
                int i = this.s ? this.p : -1;
                this.p++;
                this.s = true;
                q qVar = q.a;
                if (i == -1) {
                    try {
                        hVar.f(i.d);
                        return;
                    } catch (IOException e2) {
                        q(e2, null);
                        return;
                    }
                }
                q(new SocketTimeoutException("sent ping but didn't receive pong within " + this.w + "ms (after " + (i - 1) + " successful ping/pongs)"), null);
            }
        }
    }
}
