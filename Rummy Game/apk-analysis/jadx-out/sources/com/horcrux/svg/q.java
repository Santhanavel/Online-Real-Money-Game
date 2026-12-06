package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: compiled from: PathParser.java */
/* JADX INFO: loaded from: classes2.dex */
class q {
    static float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f5002b;
    private static int c;
    private static String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Path f5003e;
    static ArrayList<p> f;
    private static float g;
    private static float h;
    private static float i;
    private static float j;
    private static float k;
    private static float l;
    private static boolean m;

    private static void A(float f3, float f4, float f5, float f6) {
        float f7 = (g * 2.0f) - i;
        float f8 = (h * 2.0f) - j;
        i = f3;
        j = f4;
        e(f7, f8, f3, f4, f5, f6);
    }

    private static void B(float f3, float f4) {
        C(f3 + g, f4 + h);
    }

    private static void C(float f3, float f4) {
        u((g * 2.0f) - i, (h * 2.0f) - j, f3, f4);
    }

    private static void a(float f3, float f4, float f5, boolean z, boolean z2, float f6, float f7) {
        b(f3, f4, f5, z, z2, f6 + g, f7 + h);
    }

    private static void b(float f3, float f4, float f5, boolean z, boolean z2, float f6, float f7) {
        float f8;
        float f9;
        float f10;
        float f11 = g;
        float f12 = h;
        if (f4 == 0.0f) {
            f8 = f3 == 0.0f ? f7 - f12 : f3;
        } else {
            f8 = f4;
        }
        float fAbs = Math.abs(f8);
        float fAbs2 = Math.abs(f3 == 0.0f ? f6 - f11 : f3);
        if (fAbs2 == 0.0f || fAbs == 0.0f || (f6 == f11 && f7 == f12)) {
            l(f6, f7);
            return;
        }
        float radians = (float) Math.toRadians(f5);
        double d3 = radians;
        float fCos = (float) Math.cos(d3);
        float fSin = (float) Math.sin(d3);
        float f13 = f6 - f11;
        float f14 = f7 - f12;
        float f15 = ((fCos * f13) / 2.0f) + ((fSin * f14) / 2.0f);
        float f16 = -fSin;
        float f17 = ((f16 * f13) / 2.0f) + ((fCos * f14) / 2.0f);
        float f18 = fAbs2 * fAbs2;
        float f19 = f18 * fAbs * fAbs;
        float f20 = fAbs * fAbs * f15 * f15;
        float f21 = f18 * f17 * f17;
        float f22 = (f19 - f21) - f20;
        if (f22 < 0.0f) {
            float fSqrt = (float) Math.sqrt(1.0f - (f22 / f19));
            fAbs2 *= fSqrt;
            fAbs *= fSqrt;
            f9 = f13 / 2.0f;
            f10 = f14 / 2.0f;
        } else {
            float fSqrt2 = (float) Math.sqrt(f22 / (f21 + f20));
            if (z == z2) {
                fSqrt2 = -fSqrt2;
            }
            float f23 = (((-fSqrt2) * f17) * fAbs2) / fAbs;
            float f24 = ((fSqrt2 * f15) * fAbs) / fAbs2;
            float f25 = ((fCos * f23) - (fSin * f24)) + (f13 / 2.0f);
            float f26 = (f14 / 2.0f) + (f23 * fSin) + (f24 * fCos);
            f9 = f25;
            f10 = f26;
        }
        float f27 = fCos / fAbs2;
        float f28 = fSin / fAbs2;
        float f29 = f16 / fAbs;
        float f30 = fCos / fAbs;
        float f31 = -f9;
        float f32 = -f10;
        float f33 = fAbs;
        float f34 = fAbs2;
        float fAtan2 = (float) Math.atan2((f29 * f31) + (f30 * f32), (f31 * f27) + (f32 * f28));
        float f35 = f13 - f9;
        float f36 = f14 - f10;
        float fAtan3 = (float) Math.atan2((f29 * f35) + (f30 * f36), (f27 * f35) + (f28 * f36));
        float f37 = f9 + f11;
        float f38 = f10 + f12;
        float f39 = f13 + f11;
        float f40 = f14 + f12;
        w();
        i = f39;
        g = f39;
        j = f40;
        h = f40;
        if (f34 != f33 || radians != 0.0f) {
            c(f37, f38, f34, f33, fAtan2, fAtan3, z2, radians);
            return;
        }
        float degrees = (float) Math.toDegrees(fAtan2);
        float fAbs3 = Math.abs((degrees - ((float) Math.toDegrees(fAtan3))) % 360.0f);
        if (!z ? fAbs3 > 180.0f : fAbs3 < 180.0f) {
            fAbs3 = 360.0f - fAbs3;
        }
        if (!z2) {
            fAbs3 = -fAbs3;
        }
        float f41 = a;
        f5003e.arcTo(new RectF((f37 - f34) * f41, (f38 - f34) * f41, (f37 + f34) * f41, (f38 + f34) * f41), degrees, fAbs3);
        f.add(new p(ElementType.kCGPathElementAddCurveToPoint, new u[]{new u(f39, f40)}));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0068 A[LOOP:0: B:12:0x0066->B:13:0x0068, LOOP_END] */
    private static void c(float f3, float f4, float f5, float f6, float f7, float f8, boolean z, float f9) {
        double d3;
        int iCeil;
        float f10;
        float fTan;
        float fCos;
        float fSin;
        int i2;
        float f11 = f7;
        double d4 = f9;
        float fCos2 = (float) Math.cos(d4);
        float fSin2 = (float) Math.sin(d4);
        float f12 = fCos2 * f5;
        float f13 = (-fSin2) * f6;
        float f14 = fSin2 * f5;
        float f15 = fCos2 * f6;
        float f16 = f8 - f11;
        if (f16 >= 0.0f || !z) {
            if (f16 > 0.0f && !z) {
                d3 = ((double) f16) - 6.283185307179586d;
            }
            iCeil = (int) Math.ceil(Math.abs(v(((double) f16) / 1.5707963267948966d)));
            f10 = f16 / iCeil;
            fTan = (float) (Math.tan(f10 / 4.0f) * 1.3333333333333333d);
            double d5 = f11;
            fCos = (float) Math.cos(d5);
            fSin = (float) Math.sin(d5);
            i2 = 0;
            while (i2 < iCeil) {
                float f17 = fCos - (fTan * fSin);
                float f18 = fSin + (fCos * fTan);
                float f19 = f11 + f10;
                double d6 = f19;
                float fCos3 = (float) Math.cos(d6);
                float fSin3 = (float) Math.sin(d6);
                float f20 = (fTan * fSin3) + fCos3;
                float f21 = fSin3 - (fTan * fCos3);
                float f22 = f3 + (f12 * f17) + (f13 * f18);
                float f23 = f4 + (f17 * f14) + (f18 * f15);
                float f24 = f3 + (f12 * f20) + (f13 * f21);
                float f25 = f4 + (f20 * f14) + (f21 * f15);
                float f26 = f3 + (f12 * fCos3) + (f13 * fSin3);
                float f27 = f4 + (f14 * fCos3) + (f15 * fSin3);
                Path path = f5003e;
                float f28 = a;
                path.cubicTo(f22 * f28, f23 * f28, f24 * f28, f25 * f28, f26 * f28, f27 * f28);
                f.add(new p(ElementType.kCGPathElementAddCurveToPoint, new u[]{new u(f22, f23), new u(f24, f25), new u(f26, f27)}));
                i2++;
                f11 = f19;
                f10 = f10;
                f14 = f14;
                fCos = fCos3;
                f12 = f12;
                f15 = f15;
                f13 = f13;
                iCeil = iCeil;
                fTan = fTan;
                fSin = fSin3;
            }
        }
        d3 = ((double) f16) + 6.283185307179586d;
        f16 = (float) d3;
        iCeil = (int) Math.ceil(Math.abs(v(((double) f16) / 1.5707963267948966d)));
        f10 = f16 / iCeil;
        fTan = (float) (Math.tan(f10 / 4.0f) * 1.3333333333333333d);
        double d7 = f11;
        fCos = (float) Math.cos(d7);
        fSin = (float) Math.sin(d7);
        i2 = 0;
        while (i2 < iCeil) {
            float f110 = fCos - (fTan * fSin);
            float f111 = fSin + (fCos * fTan);
            float f112 = f11 + f10;
            double d8 = f112;
            float fCos4 = (float) Math.cos(d8);
            float fSin4 = (float) Math.sin(d8);
            float f29 = (fTan * fSin4) + fCos4;
            float f210 = fSin4 - (fTan * fCos4);
            float f211 = f3 + (f12 * f110) + (f13 * f111);
            float f212 = f4 + (f110 * f14) + (f111 * f15);
            float f213 = f3 + (f12 * f29) + (f13 * f210);
            float f214 = f4 + (f29 * f14) + (f210 * f15);
            float f215 = f3 + (f12 * fCos4) + (f13 * fSin4);
            float f216 = f4 + (f14 * fCos4) + (f15 * fSin4);
            Path path2 = f5003e;
            float f217 = a;
            path2.cubicTo(f211 * f217, f212 * f217, f213 * f217, f214 * f217, f215 * f217, f216 * f217);
            f.add(new p(ElementType.kCGPathElementAddCurveToPoint, new u[]{new u(f211, f212), new u(f213, f214), new u(f215, f216)}));
            i2++;
            f11 = f112;
            f10 = f10;
            f14 = f14;
            fCos = fCos4;
            f12 = f12;
            f15 = f15;
            f13 = f13;
            iCeil = iCeil;
            fTan = fTan;
            fSin = fSin4;
        }
    }

    private static void d() {
        if (m) {
            g = k;
            h = l;
            m = false;
            f5003e.close();
            f.add(new p(ElementType.kCGPathElementCloseSubpath, new u[]{new u(g, h)}));
        }
    }

    private static void e(float f3, float f4, float f5, float f6, float f7, float f8) {
        w();
        g = f7;
        h = f8;
        Path path = f5003e;
        float f9 = a;
        path.cubicTo(f3 * f9, f4 * f9, f5 * f9, f6 * f9, f7 * f9, f8 * f9);
        f.add(new p(ElementType.kCGPathElementAddCurveToPoint, new u[]{new u(f3, f4), new u(f5, f6), new u(f7, f8)}));
    }

    private static void f(float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = g;
        float f10 = h;
        g(f3 + f9, f4 + f10, f5 + f9, f6 + f10, f7 + f9, f8 + f10);
    }

    private static void g(float f3, float f4, float f5, float f6, float f7, float f8) {
        i = f5;
        j = f6;
        e(f3, f4, f5, f6, f7, f8);
    }

    private static boolean h(char c2) {
        return Character.isUpperCase(c2);
    }

    private static boolean i(char c2) {
        switch (c2) {
            case 'A':
            case 'C':
            case 'H':
            case 'L':
            case 'M':
            case 'Q':
            case 'S':
            case 'T':
            case 'V':
            case 'Z':
            case 'a':
            case 'c':
            case 'h':
            case 'l':
            case 'm':
            case 'q':
            case 's':
            case 't':
            case 'v':
            case 'z':
                return true;
            default:
                return false;
        }
    }

    private static boolean j(char c2) {
        return (c2 >= '0' && c2 <= '9') || c2 == '.' || c2 == '-' || c2 == '+';
    }

    private static void k(float f3, float f4) {
        l(f3 + g, f4 + h);
    }

    private static void l(float f3, float f4) {
        w();
        g = f3;
        i = f3;
        h = f4;
        j = f4;
        Path path = f5003e;
        float f5 = a;
        path.lineTo(f3 * f5, f5 * f4);
        f.add(new p(ElementType.kCGPathElementAddLineToPoint, new u[]{new u(f3, f4)}));
    }

    private static void m(float f3, float f4) {
        n(f3 + g, f4 + h);
    }

    private static void n(float f3, float f4) {
        g = f3;
        i = f3;
        k = f3;
        h = f4;
        j = f4;
        l = f4;
        Path path = f5003e;
        float f5 = a;
        path.moveTo(f3 * f5, f5 * f4);
        f.add(new p(ElementType.kCGPathElementMoveToPoint, new u[]{new u(f3, f4)}));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x0108  */
    /* JADX WARN: Code duplicated, block: B:49:0x0115  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:51:0x012b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0148  */
    /* JADX WARN: Code duplicated, block: B:53:0x0169  */
    /* JADX WARN: Code duplicated, block: B:54:0x016e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0179  */
    /* JADX WARN: Code duplicated, block: B:56:0x0186  */
    /* JADX WARN: Code duplicated, block: B:57:0x019a  */
    /* JADX WARN: Code duplicated, block: B:58:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x020d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x002f A[SYNTHETIC] */
    static Path o(String str) {
        boolean z;
        boolean zH;
        f = new ArrayList<>();
        Path path = new Path();
        f5003e = path;
        if (str == null) {
            return path;
        }
        c = str.length();
        d = str;
        f5002b = 0;
        g = 0.0f;
        h = 0.0f;
        i = 0.0f;
        j = 0.0f;
        k = 0.0f;
        l = 0.0f;
        m = false;
        char c2 = ' ';
        while (f5002b < c) {
            y();
            if (f5002b >= c) {
                return f5003e;
            }
            boolean z2 = c2 != ' ';
            char cCharAt = d.charAt(f5002b);
            if (!z2 && cCharAt != 'M' && cCharAt != 'm') {
                throw new Error(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f5002b), d));
            }
            if (i(cCharAt)) {
                f5002b++;
                c2 = cCharAt;
            } else {
                if (!j(cCharAt) || !z2) {
                    throw new Error(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f5002b), d));
                }
                if (c2 == 'Z' || c2 == 'z') {
                    throw new Error(String.format("Unexpected number after 'z' (s=%s)", d));
                }
                if (c2 == 'M' || c2 == 'm') {
                    c2 = h(c2) ? 'L' : 'l';
                    z = true;
                }
                zH = h(c2);
                switch (c2) {
                    case 'A':
                        b(q(), q(), q(), p(), p(), q(), q());
                        break;
                    case 'C':
                        g(q(), q(), q(), q(), q(), q());
                        break;
                    case 'H':
                        l(q(), h);
                        break;
                    case 'L':
                        l(q(), q());
                        break;
                    case 'M':
                        n(q(), q());
                        break;
                    case 'Q':
                        u(q(), q(), q(), q());
                        break;
                    case 'S':
                        A(q(), q(), q(), q());
                        break;
                    case 'T':
                        C(q(), q());
                        break;
                    case 'V':
                        l(g, q());
                        break;
                    case 'Z':
                    case 'z':
                        d();
                        break;
                    case 'a':
                        a(q(), q(), q(), p(), p(), q(), q());
                        break;
                    case 'c':
                        f(q(), q(), q(), q(), q(), q());
                        break;
                    case 'h':
                        k(q(), 0.0f);
                        break;
                    case 'l':
                        k(q(), q());
                        break;
                    case 'm':
                        m(q(), q());
                        break;
                    case 'q':
                        t(q(), q(), q(), q());
                        break;
                    case 's':
                        z(q(), q(), q(), q());
                        break;
                    case 't':
                        B(q(), q());
                        break;
                    case 'v':
                        k(0.0f, q());
                        break;
                    default:
                        throw new Error(String.format("Unexpected comand '%c' (s=%s)", Character.valueOf(c2), d));
                }
                if (!z) {
                    c2 = zH ? 'M' : 'm';
                }
            }
            z = false;
            zH = h(c2);
            switch (c2) {
                case 'A':
                    b(q(), q(), q(), p(), p(), q(), q());
                    break;
                case 'C':
                    g(q(), q(), q(), q(), q(), q());
                    break;
                case 'H':
                    l(q(), h);
                    break;
                case 'L':
                    l(q(), q());
                    break;
                case 'M':
                    n(q(), q());
                    break;
                case 'Q':
                    u(q(), q(), q(), q());
                    break;
                case 'S':
                    A(q(), q(), q(), q());
                    break;
                case 'T':
                    C(q(), q());
                    break;
                case 'V':
                    l(g, q());
                    break;
                case 'Z':
                case 'z':
                    d();
                    break;
                case 'a':
                    a(q(), q(), q(), p(), p(), q(), q());
                    break;
                case 'c':
                    f(q(), q(), q(), q(), q(), q());
                    break;
                case 'h':
                    k(q(), 0.0f);
                    break;
                case 'l':
                    k(q(), q());
                    break;
                case 'm':
                    m(q(), q());
                    break;
                case 'q':
                    t(q(), q(), q(), q());
                    break;
                case 's':
                    z(q(), q(), q(), q());
                    break;
                case 't':
                    B(q(), q());
                    break;
                case 'v':
                    k(0.0f, q());
                    break;
                default:
                    throw new Error(String.format("Unexpected comand '%c' (s=%s)", Character.valueOf(c2), d));
            }
            if (!z) {
                if (zH) {
                }
            }
        }
        return f5003e;
    }

    private static boolean p() {
        y();
        char cCharAt = d.charAt(f5002b);
        if (cCharAt != '0' && cCharAt != '1') {
            throw new Error(String.format("Unexpected flag '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f5002b), d));
        }
        int i2 = f5002b + 1;
        f5002b = i2;
        if (i2 < c && d.charAt(i2) == ',') {
            f5002b++;
        }
        y();
        return cCharAt == '1';
    }

    private static float q() {
        if (f5002b == c) {
            throw new Error(String.format("Unexpected end (s=%s)", d));
        }
        float fS = s();
        y();
        r();
        return fS;
    }

    private static void r() {
        int i2 = f5002b;
        if (i2 >= c || d.charAt(i2) != ',') {
            return;
        }
        f5002b++;
    }

    private static float s() {
        char cCharAt;
        y();
        int i2 = f5002b;
        if (i2 == c) {
            throw new Error(String.format("Unexpected end (s=%s)", d));
        }
        char cCharAt2 = d.charAt(i2);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            int i3 = f5002b + 1;
            f5002b = i3;
            cCharAt2 = d.charAt(i3);
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            x();
            int i4 = f5002b;
            if (i4 < c) {
                cCharAt2 = d.charAt(i4);
            }
        } else if (cCharAt2 != '.') {
            throw new Error(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt2), Integer.valueOf(f5002b), d));
        }
        if (cCharAt2 == '.') {
            f5002b++;
            x();
            int i5 = f5002b;
            if (i5 < c) {
                cCharAt2 = d.charAt(i5);
            }
        }
        if (cCharAt2 == 'e' || cCharAt2 == 'E') {
            int i6 = f5002b;
            if (i6 + 1 < c && (cCharAt = d.charAt(i6 + 1)) != 'm' && cCharAt != 'x') {
                int i7 = f5002b + 1;
                f5002b = i7;
                char cCharAt3 = d.charAt(i7);
                if (cCharAt3 == '+' || cCharAt3 == '-') {
                    f5002b++;
                    x();
                } else {
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        throw new Error(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt3), Integer.valueOf(f5002b), d));
                    }
                    x();
                }
            }
        }
        String strSubstring = d.substring(i2, f5002b);
        float f3 = Float.parseFloat(strSubstring);
        if (Float.isInfinite(f3) || Float.isNaN(f3)) {
            throw new Error(String.format("Invalid number '%s' (start=%d, i=%d, s=%s)", strSubstring, Integer.valueOf(i2), Integer.valueOf(f5002b), d));
        }
        return f3;
    }

    private static void t(float f3, float f4, float f5, float f6) {
        float f7 = g;
        float f8 = h;
        u(f3 + f7, f4 + f8, f5 + f7, f6 + f8);
    }

    private static void u(float f3, float f4, float f5, float f6) {
        i = f3;
        j = f4;
        float f7 = f3 * 2.0f;
        float f8 = f4 * 2.0f;
        e((g + f7) / 3.0f, (h + f8) / 3.0f, (f5 + f7) / 3.0f, (f6 + f8) / 3.0f, f5, f6);
    }

    private static double v(double d3) {
        double dPow = Math.pow(10.0d, 4.0d);
        return Math.round(d3 * dPow) / dPow;
    }

    private static void w() {
        if (m) {
            return;
        }
        k = g;
        l = h;
        m = true;
    }

    private static void x() {
        while (true) {
            int i2 = f5002b;
            if (i2 >= c || !Character.isDigit(d.charAt(i2))) {
                return;
            } else {
                f5002b++;
            }
        }
    }

    private static void y() {
        while (true) {
            int i2 = f5002b;
            if (i2 >= c || !Character.isWhitespace(d.charAt(i2))) {
                return;
            } else {
                f5002b++;
            }
        }
    }

    private static void z(float f3, float f4, float f5, float f6) {
        float f7 = g;
        float f8 = h;
        A(f3 + f7, f4 + f8, f5 + f7, f6 + f8);
    }
}
