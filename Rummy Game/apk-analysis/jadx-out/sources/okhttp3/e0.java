package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: RequestBody.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e0 {
    public static final a a = new a(null);

    /* JADX INFO: compiled from: RequestBody.kt */
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestBody.kt */
        public static final class C0400a extends e0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f2.i f6591b;
            final /* synthetic */ a0 c;

            C0400a(f2.i iVar, a0 a0Var) {
                this.f6591b = iVar;
                this.c = a0Var;
            }

            @Override // okhttp3.e0
            public long a() {
                return this.f6591b.v();
            }

            @Override // okhttp3.e0
            public a0 b() {
                return this.c;
            }

            @Override // okhttp3.e0
            public void h(f2.g gVar) throws IOException {
                kotlin.u.d.l.e(gVar, "sink");
                gVar.s0(this.f6591b);
            }
        }

        /* JADX INFO: compiled from: RequestBody.kt */
        public static final class b extends e0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ byte[] f6592b;
            final /* synthetic */ a0 c;
            final /* synthetic */ int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f6593e;

            b(byte[] bArr, a0 a0Var, int i, int i2) {
                this.f6592b = bArr;
                this.c = a0Var;
                this.d = i;
                this.f6593e = i2;
            }

            @Override // okhttp3.e0
            public long a() {
                return this.d;
            }

            @Override // okhttp3.e0
            public a0 b() {
                return this.c;
            }

            @Override // okhttp3.e0
            public void h(f2.g gVar) throws IOException {
                kotlin.u.d.l.e(gVar, "sink");
                gVar.d0(this.f6592b, this.f6593e, this.d);
            }
        }

        private a() {
        }

        public static /* synthetic */ e0 g(a aVar, a0 a0Var, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = bArr.length;
            }
            return aVar.d(a0Var, bArr, i, i2);
        }

        public static /* synthetic */ e0 h(a aVar, byte[] bArr, a0 a0Var, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                a0Var = null;
            }
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return aVar.f(bArr, a0Var, i, i2);
        }

        public final e0 a(String str, a0 a0Var) {
            kotlin.u.d.l.e(str, "$this$toRequestBody");
            Charset charsetD = kotlin.text.d.f5844b;
            if (a0Var != null && (charsetD = a0.d(a0Var, null, 1, null)) == null) {
                charsetD = kotlin.text.d.f5844b;
                a0Var = a0.f.b(a0Var + "; charset=utf-8");
            }
            byte[] bytes = str.getBytes(charsetD);
            kotlin.u.d.l.d(bytes, "(this as java.lang.String).getBytes(charset)");
            return f(bytes, a0Var, 0, bytes.length);
        }

        public final e0 b(a0 a0Var, String str) {
            kotlin.u.d.l.e(str, "content");
            return a(str, a0Var);
        }

        public final e0 c(a0 a0Var, f2.i iVar) {
            kotlin.u.d.l.e(iVar, "content");
            return e(iVar, a0Var);
        }

        public final e0 d(a0 a0Var, byte[] bArr, int i, int i2) {
            kotlin.u.d.l.e(bArr, "content");
            return f(bArr, a0Var, i, i2);
        }

        public final e0 e(f2.i iVar, a0 a0Var) {
            kotlin.u.d.l.e(iVar, "$this$toRequestBody");
            return new C0400a(iVar, a0Var);
        }

        public final e0 f(byte[] bArr, a0 a0Var, int i, int i2) {
            kotlin.u.d.l.e(bArr, "$this$toRequestBody");
            okhttp3.k0.c.i(bArr.length, i, i2);
            return new b(bArr, a0Var, i2, i);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public static final e0 c(a0 a0Var, String str) {
        return a.b(a0Var, str);
    }

    public static final e0 d(a0 a0Var, f2.i iVar) {
        return a.c(a0Var, iVar);
    }

    public static final e0 e(a0 a0Var, byte[] bArr) {
        return a.g(a, a0Var, bArr, 0, 0, 12, null);
    }

    public abstract long a() throws IOException;

    public abstract a0 b();

    public boolean f() {
        return false;
    }

    public boolean g() {
        return false;
    }

    public abstract void h(f2.g gVar) throws IOException;
}
