package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ah.a.values().length];
            a = iArr;
            try {
                iArr[ah.a.ACCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ah.a.REFRESH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static ah a(ah.a aVar) {
        int i = a.a[aVar.ordinal()];
        if (i == 1) {
            return new f1();
        }
        if (i == 2) {
            return new g1();
        }
        throw new IllegalArgumentException("Unknown token type for factory " + aVar);
    }
}
