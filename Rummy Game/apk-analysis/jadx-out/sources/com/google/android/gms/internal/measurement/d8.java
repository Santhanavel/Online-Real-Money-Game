package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d8 extends o7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f3681b = Logger.getLogger(d8.class.getName());
    private static final boolean c = jb.C();
    e8 a;

    private d8() {
    }

    /* synthetic */ d8(c8 c8Var) {
    }

    public static int A(c9 c9Var) {
        int iA = c9Var.a();
        return a(iA) + iA;
    }

    static int B(x9 x9Var, ia iaVar) {
        i7 i7Var = (i7) x9Var;
        int iG = i7Var.g();
        if (iG == -1) {
            iG = iaVar.e(i7Var);
            i7Var.i(iG);
        }
        return a(iG) + iG;
    }

    public static int C(String str) {
        int length;
        try {
            length = pb.c(str);
        } catch (nb unused) {
            length = str.getBytes(b9.a).length;
        }
        return a(length) + length;
    }

    public static int D(int i) {
        return a(i << 3);
    }

    public static int a(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int b(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static d8 c(byte[] bArr) {
        return new b8(bArr, 0, bArr.length);
    }

    public static int x(w7 w7Var) {
        int iD = w7Var.d();
        return a(iD) + iD;
    }

    @Deprecated
    static int y(int i, x9 x9Var, ia iaVar) {
        int iA = a(i << 3);
        int i2 = iA + iA;
        i7 i7Var = (i7) x9Var;
        int iG = i7Var.g();
        if (iG == -1) {
            iG = iaVar.e(i7Var);
            i7Var.i(iG);
        }
        return i2 + iG;
    }

    public static int z(int i) {
        if (i >= 0) {
            return a(i);
        }
        return 10;
    }

    public final void d() {
        if (g() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void e(String str, nb nbVar) throws IOException {
        f3681b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) nbVar);
        byte[] bytes = str.getBytes(b9.a);
        try {
            int length = bytes.length;
            u(length);
            q(bytes, 0, length);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzjh(e2);
        }
    }

    public abstract int g();

    public abstract void h(byte b2) throws IOException;

    public abstract void i(int i, boolean z) throws IOException;

    public abstract void j(int i, w7 w7Var) throws IOException;

    public abstract void k(int i, int i2) throws IOException;

    public abstract void l(int i) throws IOException;

    public abstract void m(int i, long j) throws IOException;

    public abstract void n(long j) throws IOException;

    public abstract void o(int i, int i2) throws IOException;

    public abstract void p(int i) throws IOException;

    public abstract void q(byte[] bArr, int i, int i2) throws IOException;

    public abstract void r(int i, String str) throws IOException;

    public abstract void s(int i, int i2) throws IOException;

    public abstract void t(int i, int i2) throws IOException;

    public abstract void u(int i) throws IOException;

    public abstract void v(int i, long j) throws IOException;

    public abstract void w(long j) throws IOException;
}
