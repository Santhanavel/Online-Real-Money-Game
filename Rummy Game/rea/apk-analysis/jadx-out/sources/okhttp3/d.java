package okhttp3;

import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import kotlin.collections.l0;

/* JADX INFO: compiled from: Cache.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Closeable, Flushable {
    public static final b g = new b(null);
    private final okhttp3.k0.e.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6573b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6574e;
    private int f;

    /* JADX INFO: compiled from: Cache.kt */
    private static final class a extends g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f2.h f6575b;
        private final okhttp3.k0.e.d.c c;
        private final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f6576e;

        /* JADX INFO: renamed from: okhttp3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cache.kt */
        public static final class C0398a extends f2.l {
            C0398a(f2.c0 c0Var, f2.c0 c0Var2) {
                super(c0Var2);
            }

            @Override // f2.l, f2.c0, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                a.this.s().close();
                super.close();
            }
        }

        public a(okhttp3.k0.e.d.c cVar, String str, String str2) {
            kotlin.u.d.l.e(cVar, "snapshot");
            this.c = cVar;
            this.d = str;
            this.f6576e = str2;
            f2.c0 c0VarB = cVar.b(1);
            this.f6575b = f2.q.d(new C0398a(c0VarB, c0VarB));
        }

        @Override // okhttp3.g0
        public long f() {
            String str = this.f6576e;
            if (str != null) {
                return okhttp3.k0.c.S(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.g0
        public a0 g() {
            String str = this.d;
            if (str != null) {
                return a0.f.b(str);
            }
            return null;
        }

        @Override // okhttp3.g0
        public f2.h m() {
            return this.f6575b;
        }

        public final okhttp3.k0.e.d.c s() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: Cache.kt */
    public static final class b {
        private b() {
        }

        private final Set<String> d(w wVar) {
            int size = wVar.size();
            TreeSet treeSet = null;
            for (int i = 0; i < size; i++) {
                if (kotlin.text.p.o("Vary", wVar.b(i), true)) {
                    String strH = wVar.h(i);
                    if (treeSet == null) {
                        treeSet = new TreeSet(kotlin.text.p.p(kotlin.u.d.a0.a));
                    }
                    for (String str : kotlin.text.q.n0(strH, new char[]{','}, false, 0, 6, null)) {
                        if (str == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                        treeSet.add(kotlin.text.q.E0(str).toString());
                    }
                }
            }
            return treeSet != null ? treeSet : l0.b();
        }

        private final w e(w wVar, w wVar2) {
            Set<String> setD = d(wVar2);
            if (setD.isEmpty()) {
                return okhttp3.k0.c.f6677b;
            }
            w.a aVar = new w.a();
            int size = wVar.size();
            for (int i = 0; i < size; i++) {
                String strB = wVar.b(i);
                if (setD.contains(strB)) {
                    aVar.a(strB, wVar.h(i));
                }
            }
            return aVar.d();
        }

        public final boolean a(f0 f0Var) {
            kotlin.u.d.l.e(f0Var, "$this$hasVaryAll");
            return d(f0Var.x()).contains("*");
        }

        public final String b(x xVar) {
            kotlin.u.d.l.e(xVar, PaymentConstants.URL);
            return f2.i.f5612e.d(xVar.toString()).n().k();
        }

        public final int c(f2.h hVar) throws IOException {
            kotlin.u.d.l.e(hVar, "source");
            try {
                long jS = hVar.S();
                String strN0 = hVar.n0();
                if (jS >= 0 && jS <= Integer.MAX_VALUE) {
                    if (!(strN0.length() > 0)) {
                        return (int) jS;
                    }
                }
                throw new IOException("expected an int but was \"" + jS + strN0 + '\"');
            } catch (NumberFormatException e2) {
                throw new IOException(e2.getMessage());
            }
        }

        public final w f(f0 f0Var) {
            kotlin.u.d.l.e(f0Var, "$this$varyHeaders");
            f0 f0VarD = f0Var.D();
            kotlin.u.d.l.c(f0VarD);
            return e(f0VarD.J().f(), f0Var.x());
        }

        public final boolean g(f0 f0Var, w wVar, d0 d0Var) {
            kotlin.u.d.l.e(f0Var, "cachedResponse");
            kotlin.u.d.l.e(wVar, "cachedRequest");
            kotlin.u.d.l.e(d0Var, "newRequest");
            Set<String> setD = d(f0Var.x());
            if ((setD instanceof Collection) && setD.isEmpty()) {
                return true;
            }
            for (String str : setD) {
                if (!kotlin.u.d.l.a(wVar.i(str), d0Var.e(str))) {
                    return false;
                }
            }
            return true;
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: okhttp3.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cache.kt */
    private final class C0399d implements okhttp3.k0.e.b {
        private final f2.a0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f2.a0 f6580b;
        private boolean c;
        private final okhttp3.k0.e.d.a d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f6581e;

        /* JADX INFO: renamed from: okhttp3.d$d$a */
        /* JADX INFO: compiled from: Cache.kt */
        public static final class a extends f2.k {
            a(f2.a0 a0Var) {
                super(a0Var);
            }

            @Override // f2.k, f2.a0, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (C0399d.this.f6581e) {
                    if (C0399d.this.d()) {
                        return;
                    }
                    C0399d.this.e(true);
                    d dVar = C0399d.this.f6581e;
                    dVar.p(dVar.f() + 1);
                    super.close();
                    C0399d.this.d.b();
                }
            }
        }

        public C0399d(d dVar, okhttp3.k0.e.d.a aVar) {
            kotlin.u.d.l.e(aVar, "editor");
            this.f6581e = dVar;
            this.d = aVar;
            f2.a0 a0VarF = aVar.f(1);
            this.a = a0VarF;
            this.f6580b = new a(a0VarF);
        }

        @Override // okhttp3.k0.e.b
        public void a() {
            synchronized (this.f6581e) {
                if (this.c) {
                    return;
                }
                this.c = true;
                d dVar = this.f6581e;
                dVar.m(dVar.c() + 1);
                okhttp3.k0.c.j(this.a);
                try {
                    this.d.a();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.k0.e.b
        public f2.a0 b() {
            return this.f6580b;
        }

        public final boolean d() {
            return this.c;
        }

        public final void e(boolean z) {
            this.c = z;
        }
    }

    public d(File file, long j, okhttp3.k0.i.b bVar) {
        kotlin.u.d.l.e(file, "directory");
        kotlin.u.d.l.e(bVar, "fileSystem");
        this.a = new okhttp3.k0.e.d(bVar, file, 201105, 2, j, okhttp3.k0.f.e.h);
    }

    private final void a(okhttp3.k0.e.d.a aVar) {
        if (aVar != null) {
            try {
                aVar.a();
            } catch (IOException unused) {
            }
        }
    }

    public final f0 b(d0 d0Var) {
        kotlin.u.d.l.e(d0Var, "request");
        try {
            okhttp3.k0.e.d.c cVarD = this.a.D(g.b(d0Var.l()));
            if (cVarD != null) {
                try {
                    c cVar = new c(cVarD.b(0));
                    f0 f0VarD = cVar.d(cVarD);
                    if (cVar.b(d0Var, f0VarD)) {
                        return f0VarD;
                    }
                    g0 g0VarA = f0VarD.a();
                    if (g0VarA != null) {
                        okhttp3.k0.c.j(g0VarA);
                    }
                    return null;
                } catch (IOException unused) {
                    okhttp3.k0.c.j(cVarD);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    public final int c() {
        return this.c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public final int f() {
        return this.f6573b;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    public final okhttp3.k0.e.b g(f0 f0Var) {
        okhttp3.k0.e.d.a aVarZ;
        kotlin.u.d.l.e(f0Var, "response");
        String strH = f0Var.J().h();
        if (okhttp3.k0.g.f.a.a(f0Var.J().h())) {
            try {
                l(f0Var.J());
            } catch (IOException unused) {
            }
            return null;
        }
        if ((!kotlin.u.d.l.a(strH, "GET")) || g.a(f0Var)) {
            return null;
        }
        c cVar = new c(f0Var);
        try {
            aVarZ = okhttp3.k0.e.d.z(this.a, g.b(f0Var.J().l()), 0L, 2, null);
            if (aVarZ == null) {
                return null;
            }
            try {
                cVar.f(aVarZ);
                return new C0399d(this, aVarZ);
            } catch (IOException unused2) {
                a(aVarZ);
                return null;
            }
        } catch (IOException unused3) {
            aVarZ = null;
        }
    }

    public final void l(d0 d0Var) throws IOException {
        kotlin.u.d.l.e(d0Var, "request");
        this.a.i0(g.b(d0Var.l()));
    }

    public final void m(int i) {
        this.c = i;
    }

    public final void p(int i) {
        this.f6573b = i;
    }

    public final synchronized void s() {
        this.f6574e++;
    }

    public final synchronized void w(okhttp3.k0.e.c cVar) {
        kotlin.u.d.l.e(cVar, "cacheStrategy");
        this.f++;
        if (cVar.b() != null) {
            this.d++;
        } else if (cVar.a() != null) {
            this.f6574e++;
        }
    }

    public final void x(f0 f0Var, f0 f0Var2) {
        kotlin.u.d.l.e(f0Var, "cached");
        kotlin.u.d.l.e(f0Var2, PaymentConstants.SubCategory.ApiCall.NETWORK);
        c cVar = new c(f0Var2);
        g0 g0VarA = f0Var.a();
        if (g0VarA == null) {
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        }
        okhttp3.k0.e.d.a aVarA = null;
        try {
            aVarA = ((a) g0VarA).s().a();
            if (aVarA != null) {
                cVar.f(aVarA);
                aVarA.b();
            }
        } catch (IOException unused) {
            a(aVarA);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(File file, long j) {
        this(file, j, okhttp3.k0.i.b.a);
        kotlin.u.d.l.e(file, "directory");
    }

    /* JADX INFO: compiled from: Cache.kt */
    private static final class c {
        private static final String k = okhttp3.k0.j.h.c.g().g() + "-Sent-Millis";
        private static final String l = okhttp3.k0.j.h.c.g().g() + "-Received-Millis";
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final w f6578b;
        private final String c;
        private final Protocol d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f6579e;
        private final String f;
        private final w g;
        private final v h;
        private final long i;
        private final long j;

        public c(f2.c0 c0Var) throws IOException {
            kotlin.u.d.l.e(c0Var, "rawSource");
            try {
                f2.h hVarD = f2.q.d(c0Var);
                this.a = hVarD.n0();
                this.c = hVarD.n0();
                w.a aVar = new w.a();
                int iC = d.g.c(hVarD);
                for (int i = 0; i < iC; i++) {
                    aVar.b(hVarD.n0());
                }
                this.f6578b = aVar.d();
                okhttp3.k0.g.k kVarA = okhttp3.k0.g.k.d.a(hVarD.n0());
                this.d = kVarA.a;
                this.f6579e = kVarA.f6708b;
                this.f = kVarA.c;
                w.a aVar2 = new w.a();
                int iC2 = d.g.c(hVarD);
                for (int i2 = 0; i2 < iC2; i2++) {
                    aVar2.b(hVarD.n0());
                }
                String strE = aVar2.e(k);
                String strE2 = aVar2.e(l);
                aVar2.g(k);
                aVar2.g(l);
                this.i = strE != null ? Long.parseLong(strE) : 0L;
                this.j = strE2 != null ? Long.parseLong(strE2) : 0L;
                this.g = aVar2.d();
                if (a()) {
                    String strN0 = hVarD.n0();
                    if (strN0.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strN0 + '\"');
                    }
                    this.h = v.f6764e.b(!hVarD.I() ? TlsVersion.Companion.a(hVarD.n0()) : TlsVersion.SSL_3_0, j.f6676t.b(hVarD.n0()), c(hVarD), c(hVarD));
                } else {
                    this.h = null;
                }
                c0Var.close();
            } catch (Throwable th) {
                c0Var.close();
                throw th;
            }
        }

        private final boolean a() {
            return kotlin.text.p.B(this.a, "https://", false, 2, null);
        }

        private final List<Certificate> c(f2.h hVar) throws IOException {
            int iC = d.g.c(hVar);
            if (iC == -1) {
                return kotlin.collections.o.i();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iC);
                for (int i = 0; i < iC; i++) {
                    String strN0 = hVar.n0();
                    f2.f fVar = new f2.f();
                    f2.i iVarA = f2.i.f5612e.a(strN0);
                    kotlin.u.d.l.c(iVarA);
                    fVar.N0(iVarA);
                    arrayList.add(certificateFactory.generateCertificate(fVar.H0()));
                }
                return arrayList;
            } catch (CertificateException e2) {
                throw new IOException(e2.getMessage());
            }
        }

        private final void e(f2.g gVar, List<? extends Certificate> list) throws IOException {
            try {
                gVar.D0(list.size()).K(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    byte[] encoded = list.get(i).getEncoded();
                    f2.i.a aVar = f2.i.f5612e;
                    kotlin.u.d.l.d(encoded, "bytes");
                    gVar.X(f2.i.a.g(aVar, encoded, 0, 0, 3, null).a()).K(10);
                }
            } catch (CertificateEncodingException e2) {
                throw new IOException(e2.getMessage());
            }
        }

        public final boolean b(d0 d0Var, f0 f0Var) {
            kotlin.u.d.l.e(d0Var, "request");
            kotlin.u.d.l.e(f0Var, "response");
            return kotlin.u.d.l.a(this.a, d0Var.l().toString()) && kotlin.u.d.l.a(this.c, d0Var.h()) && d.g.g(f0Var, this.f6578b, d0Var);
        }

        public final f0 d(okhttp3.k0.e.d.c cVar) {
            kotlin.u.d.l.e(cVar, "snapshot");
            String strA = this.g.a("Content-Type");
            String strA2 = this.g.a("Content-Length");
            d0.a aVar = new d0.a();
            aVar.l(this.a);
            aVar.g(this.c, null);
            aVar.f(this.f6578b);
            d0 d0VarB = aVar.b();
            f0.a aVar2 = new f0.a();
            aVar2.r(d0VarB);
            aVar2.p(this.d);
            aVar2.g(this.f6579e);
            aVar2.m(this.f);
            aVar2.k(this.g);
            aVar2.b(new a(cVar, strA, strA2));
            aVar2.i(this.h);
            aVar2.s(this.i);
            aVar2.q(this.j);
            return aVar2.c();
        }

        public final void f(okhttp3.k0.e.d.a aVar) throws IOException {
            kotlin.u.d.l.e(aVar, "editor");
            f2.g gVarC = f2.q.c(aVar.f(0));
            try {
                gVarC.X(this.a).K(10);
                gVarC.X(this.c).K(10);
                gVarC.D0(this.f6578b.size()).K(10);
                int size = this.f6578b.size();
                for (int i = 0; i < size; i++) {
                    gVarC.X(this.f6578b.b(i)).X(": ").X(this.f6578b.h(i)).K(10);
                }
                gVarC.X(new okhttp3.k0.g.k(this.d, this.f6579e, this.f).toString()).K(10);
                gVarC.D0(this.g.size() + 2).K(10);
                int size2 = this.g.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    gVarC.X(this.g.b(i2)).X(": ").X(this.g.h(i2)).K(10);
                }
                gVarC.X(k).X(": ").D0(this.i).K(10);
                gVarC.X(l).X(": ").D0(this.j).K(10);
                if (a()) {
                    gVarC.K(10);
                    v vVar = this.h;
                    kotlin.u.d.l.c(vVar);
                    gVarC.X(vVar.a().c()).K(10);
                    e(gVarC, this.h.d());
                    e(gVarC, this.h.c());
                    gVarC.X(this.h.e().javaName()).K(10);
                }
                kotlin.q qVar = kotlin.q.a;
                kotlin.io.a.a(gVarC, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.a.a(gVarC, th);
                    throw th2;
                }
            }
        }

        public c(f0 f0Var) {
            kotlin.u.d.l.e(f0Var, "response");
            this.a = f0Var.J().l().toString();
            this.f6578b = d.g.f(f0Var);
            this.c = f0Var.J().h();
            this.d = f0Var.G();
            this.f6579e = f0Var.g();
            this.f = f0Var.z();
            this.g = f0Var.x();
            this.h = f0Var.m();
            this.i = f0Var.L();
            this.j = f0Var.H();
        }
    }
}
