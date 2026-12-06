package com.horcrux.svg;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: RNSVGMarkerPosition.java */
/* JADX INFO: loaded from: classes2.dex */
class w {
    private static ArrayList<w> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f5006e;
    private static u f;
    private static u g;
    private static u h;
    private static u i;
    private static boolean j;
    RNSVGMarkerType a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    u f5007b;
    double c;

    /* JADX INFO: compiled from: RNSVGMarkerPosition.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f5008b;

        static {
            int[] iArr = new int[ElementType.values().length];
            f5008b = iArr;
            try {
                iArr[ElementType.kCGPathElementAddCurveToPoint.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5008b[ElementType.kCGPathElementAddQuadCurveToPoint.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5008b[ElementType.kCGPathElementMoveToPoint.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5008b[ElementType.kCGPathElementAddLineToPoint.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5008b[ElementType.kCGPathElementCloseSubpath.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[RNSVGMarkerType.values().length];
            a = iArr2;
            try {
                iArr2[RNSVGMarkerType.kStartMarker.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RNSVGMarkerType.kMidMarker.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RNSVGMarkerType.kEndMarker.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private w(RNSVGMarkerType rNSVGMarkerType, u uVar, double d3) {
        this.a = rNSVGMarkerType;
        this.f5007b = uVar;
        this.c = d3;
    }

    private static double a(double d3, double d4) {
        if (Math.abs(d3 - d4) > 180.0d) {
            d3 += 360.0d;
        }
        return (d3 + d4) / 2.0d;
    }

    private static void b(z zVar, u uVar, u uVar2, u uVar3) {
        zVar.a = k(uVar2, uVar);
        zVar.f5013b = k(uVar3, uVar2);
        if (i(zVar.a)) {
            zVar.a = zVar.f5013b;
        } else if (i(zVar.f5013b)) {
            zVar.f5013b = zVar.a;
        }
    }

    private static double c(RNSVGMarkerType rNSVGMarkerType) {
        double dJ = j(f(h));
        double dJ2 = j(f(i));
        int i2 = a.a[rNSVGMarkerType.ordinal()];
        if (i2 == 1) {
            return j ? dJ2 + 180.0d : dJ2;
        }
        if (i2 == 2) {
            return a(dJ, dJ2);
        }
        if (i2 != 3) {
            return 0.0d;
        }
        return dJ;
    }

    private static z d(p pVar) {
        z zVar = new z();
        u[] uVarArr = pVar.f5001b;
        int i2 = a.f5008b[pVar.a.ordinal()];
        if (i2 == 1) {
            zVar.c = uVarArr[2];
            zVar.a = k(uVarArr[0], f);
            zVar.f5013b = k(uVarArr[2], uVarArr[1]);
            if (i(zVar.a)) {
                b(zVar, uVarArr[0], uVarArr[1], uVarArr[2]);
            } else if (i(zVar.f5013b)) {
                b(zVar, f, uVarArr[0], uVarArr[1]);
            }
        } else if (i2 == 2) {
            zVar.c = uVarArr[1];
            b(zVar, f, uVarArr[0], uVarArr[1]);
        } else if (i2 == 3 || i2 == 4) {
            u uVar = uVarArr[0];
            zVar.c = uVar;
            zVar.a = k(uVar, f);
            zVar.f5013b = k(zVar.c, f);
        } else if (i2 == 5) {
            u uVar2 = g;
            zVar.c = uVar2;
            zVar.a = k(uVar2, f);
            zVar.f5013b = k(zVar.c, f);
        }
        return zVar;
    }

    private static void e() {
        d.add(new w(RNSVGMarkerType.kEndMarker, f, c(RNSVGMarkerType.kEndMarker)));
    }

    private static double f(u uVar) {
        return Math.atan2(uVar.f5005b, uVar.a);
    }

    private static void g(p pVar) {
        z zVarD = d(pVar);
        i = zVarD.a;
        int i2 = f5006e;
        if (i2 > 0) {
            RNSVGMarkerType rNSVGMarkerType = i2 == 1 ? RNSVGMarkerType.kStartMarker : RNSVGMarkerType.kMidMarker;
            d.add(new w(rNSVGMarkerType, f, c(rNSVGMarkerType)));
        }
        h = zVarD.f5013b;
        f = zVarD.c;
        ElementType elementType = pVar.a;
        if (elementType == ElementType.kCGPathElementMoveToPoint) {
            g = pVar.f5001b[0];
        } else if (elementType == ElementType.kCGPathElementCloseSubpath) {
            g = new u(0.0d, 0.0d);
        }
        f5006e++;
    }

    static ArrayList<w> h(ArrayList<p> arrayList) {
        d = new ArrayList<>();
        f5006e = 0;
        f = new u(0.0d, 0.0d);
        g = new u(0.0d, 0.0d);
        Iterator<p> it = arrayList.iterator();
        while (it.hasNext()) {
            g(it.next());
        }
        e();
        return d;
    }

    private static boolean i(u uVar) {
        return uVar.a == 0.0d && uVar.f5005b == 0.0d;
    }

    private static double j(double d3) {
        return d3 * 57.29577951308232d;
    }

    private static u k(u uVar, u uVar2) {
        return new u(uVar2.a - uVar.a, uVar2.f5005b - uVar.f5005b);
    }
}
