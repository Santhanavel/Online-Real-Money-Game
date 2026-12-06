package okhttp3;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: MultipartBody.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends e0 {
    public static final a0 g = a0.f.a("multipart/mixed");
    private static final byte[] h;
    private static final byte[] i;
    private static final byte[] j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f6561b;
    private long c;
    private final f2.i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f6562e;
    private final List<b> f;

    /* JADX INFO: compiled from: MultipartBody.kt */
    public static final class b {
        public static final a c = new a(null);
        private final w a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e0 f6564b;

        /* JADX INFO: compiled from: MultipartBody.kt */
        public static final class a {
            private a() {
            }

            public final b a(w wVar, e0 e0Var) {
                kotlin.u.d.l.e(e0Var, "body");
                kotlin.u.d.g gVar = null;
                if (!((wVar != null ? wVar.a("Content-Type") : null) == null)) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
                }
                if ((wVar != null ? wVar.a("Content-Length") : null) == null) {
                    return new b(wVar, e0Var, gVar);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
            }

            public /* synthetic */ a(kotlin.u.d.g gVar) {
                this();
            }
        }

        private b(w wVar, e0 e0Var) {
            this.a = wVar;
            this.f6564b = e0Var;
        }

        public final e0 a() {
            return this.f6564b;
        }

        public final w b() {
            return this.a;
        }

        public /* synthetic */ b(w wVar, e0 e0Var, kotlin.u.d.g gVar) {
            this(wVar, e0Var);
        }
    }

    static {
        a0.f.a("multipart/alternative");
        a0.f.a("multipart/digest");
        a0.f.a("multipart/parallel");
        a0.f.a("multipart/form-data");
        h = new byte[]{(byte) 58, (byte) 32};
        i = new byte[]{(byte) 13, (byte) 10};
        byte b2 = (byte) 45;
        j = new byte[]{b2, b2};
    }

    public b0(f2.i iVar, a0 a0Var, List<b> list) {
        kotlin.u.d.l.e(iVar, "boundaryByteString");
        kotlin.u.d.l.e(a0Var, "type");
        kotlin.u.d.l.e(list, "parts");
        this.d = iVar;
        this.f6562e = a0Var;
        this.f = list;
        this.f6561b = a0.f.a(this.f6562e + "; boundary=" + i());
        this.c = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long j(f2.g gVar, boolean z) throws IOException {
        f2.f fVar;
        if (z) {
            gVar = new f2.f();
            fVar = gVar;
        } else {
            fVar = 0;
        }
        int size = this.f.size();
        long j2 = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f.get(i2);
            w wVarB = bVar.b();
            e0 e0VarA = bVar.a();
            kotlin.u.d.l.c(gVar);
            gVar.q0(j);
            gVar.s0(this.d);
            gVar.q0(i);
            if (wVarB != null) {
                int size2 = wVarB.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    gVar.X(wVarB.b(i3)).q0(h).X(wVarB.h(i3)).q0(i);
                }
            }
            a0 a0VarB = e0VarA.b();
            if (a0VarB != null) {
                gVar.X("Content-Type: ").X(a0VarB.toString()).q0(i);
            }
            long jA = e0VarA.a();
            if (jA != -1) {
                gVar.X("Content-Length: ").D0(jA).q0(i);
            } else if (z) {
                kotlin.u.d.l.c(fVar);
                fVar.a();
                return -1L;
            }
            gVar.q0(i);
            if (z) {
                j2 += jA;
            } else {
                e0VarA.h(gVar);
            }
            gVar.q0(i);
        }
        kotlin.u.d.l.c(gVar);
        gVar.q0(j);
        gVar.s0(this.d);
        gVar.q0(j);
        gVar.q0(i);
        if (!z) {
            return j2;
        }
        kotlin.u.d.l.c(fVar);
        long jJ0 = j2 + fVar.J0();
        fVar.a();
        return jJ0;
    }

    @Override // okhttp3.e0
    public long a() throws IOException {
        long j2 = this.c;
        if (j2 != -1) {
            return j2;
        }
        long j3 = j(null, true);
        this.c = j3;
        return j3;
    }

    @Override // okhttp3.e0
    public a0 b() {
        return this.f6561b;
    }

    @Override // okhttp3.e0
    public void h(f2.g gVar) throws IOException {
        kotlin.u.d.l.e(gVar, "sink");
        j(gVar, false);
    }

    public final String i() {
        return this.d.z();
    }

    /* JADX INFO: compiled from: MultipartBody.kt */
    public static final class a {
        private final f2.i a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a0 f6563b;
        private final List<b> c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(String str) {
            kotlin.u.d.l.e(str, "boundary");
            this.a = f2.i.f5612e.d(str);
            this.f6563b = b0.g;
            this.c = new ArrayList();
        }

        public final a a(w wVar, e0 e0Var) {
            kotlin.u.d.l.e(e0Var, "body");
            b(b.c.a(wVar, e0Var));
            return this;
        }

        public final a b(b bVar) {
            kotlin.u.d.l.e(bVar, "part");
            this.c.add(bVar);
            return this;
        }

        public final b0 c() {
            if (!this.c.isEmpty()) {
                return new b0(this.a, this.f6563b, okhttp3.k0.c.Q(this.c));
            }
            throw new IllegalStateException("Multipart body must have at least one part.".toString());
        }

        public final a d(a0 a0Var) {
            kotlin.u.d.l.e(a0Var, "type");
            if (kotlin.u.d.l.a(a0Var.h(), "multipart")) {
                this.f6563b = a0Var;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + a0Var).toString());
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(String str, int i, kotlin.u.d.g gVar) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                kotlin.u.d.l.d(str, "UUID.randomUUID().toString()");
            }
            this(str);
        }
    }
}
