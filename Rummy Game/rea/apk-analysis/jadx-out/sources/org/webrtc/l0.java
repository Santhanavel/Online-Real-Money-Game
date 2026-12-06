package org.webrtc;

/* JADX INFO: compiled from: EglBase.java */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l0 {
    public static m0.a a() {
        return new m0.a();
    }

    public static m0 b() {
        return c(null, m0.f6871b);
    }

    public static m0 c(m0.b bVar, int[] iArr) {
        if (bVar == null) {
            return p0.t() ? g(iArr) : e(iArr);
        }
        if (bVar instanceof o0.a) {
            return f((o0.a) bVar, iArr);
        }
        if (bVar instanceof n0.a) {
            return d((n0.a) bVar, iArr);
        }
        throw new IllegalArgumentException("Unrecognized Context");
    }

    public static n0 d(n0.a aVar, int[] iArr) {
        return new EglBase10Impl(aVar == null ? null : aVar.a(), iArr);
    }

    public static n0 e(int[] iArr) {
        return new EglBase10Impl(null, iArr);
    }

    public static o0 f(o0.a aVar, int[] iArr) {
        return new p0(aVar == null ? null : aVar.a(), iArr);
    }

    public static o0 g(int[] iArr) {
        return new p0(null, iArr);
    }

    public static int h(int[] iArr) {
        for (int i = 0; i < iArr.length - 1; i++) {
            if (iArr[i] == 12352) {
                int i2 = iArr[i + 1];
                if (i2 != 4) {
                    return i2 != 64 ? 1 : 3;
                }
                return 2;
            }
        }
        return 1;
    }
}
