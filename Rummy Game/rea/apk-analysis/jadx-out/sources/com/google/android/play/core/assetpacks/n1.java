package com.google.android.play.core.assetpacks;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class n1 {
    private static final com.google.android.play.core.internal.g d = new com.google.android.play.core.internal.g("ExtractorTaskFinder");
    private final k1 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f4332b;
    private final h0 c;

    n1(k1 k1Var, a0 a0Var, h0 h0Var) {
        this.a = k1Var;
        this.f4332b = a0Var;
        this.c = h0Var;
    }

    private final boolean b(h1 h1Var, i1 i1Var) {
        a0 a0Var = this.f4332b;
        g1 g1Var = h1Var.c;
        return new l2(a0Var, g1Var.a, h1Var.f4312b, g1Var.f4309b, i1Var.a).l();
    }

    private static boolean c(i1 i1Var) {
        int i = i1Var.f;
        return i == 1 || i == 2;
    }

    final m1 a() {
        m1 o2Var;
        p0 p0Var;
        h2 h2Var;
        int iK;
        try {
            this.a.a();
            ArrayList arrayList = new ArrayList();
            for (h1 h1Var : this.a.c().values()) {
                if (u1.f(h1Var.c.c)) {
                    arrayList.add(h1Var);
                }
            }
            if (arrayList.isEmpty()) {
                this.a.b();
                return null;
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    o2Var = null;
                    break;
                }
                h1 h1Var2 = (h1) it.next();
                try {
                    a0 a0Var = this.f4332b;
                    g1 g1Var = h1Var2.c;
                    if (a0Var.y(g1Var.a, h1Var2.f4312b, g1Var.f4309b) == h1Var2.c.f4310e.size()) {
                        d.a("Found final move task for session %s with pack %s.", Integer.valueOf(h1Var2.a), h1Var2.c.a);
                        int i = h1Var2.a;
                        g1 g1Var2 = h1Var2.c;
                        o2Var = new a2(i, g1Var2.a, h1Var2.f4312b, g1Var2.f4309b);
                        break;
                    }
                } catch (IOException e2) {
                    throw new s0(String.format("Failed to check number of completed merges for session %s, pack %s", Integer.valueOf(h1Var2.a), h1Var2.c.a), e2, h1Var2.a);
                }
            }
            if (o2Var == null) {
                Iterator it2 = arrayList.iterator();
                loop2: while (true) {
                    if (!it2.hasNext()) {
                        o2Var = null;
                        break;
                    }
                    h1 h1Var3 = (h1) it2.next();
                    if (u1.f(h1Var3.c.c)) {
                        for (i1 i1Var : h1Var3.c.f4310e) {
                            a0 a0Var2 = this.f4332b;
                            g1 g1Var3 = h1Var3.c;
                            if (a0Var2.w(g1Var3.a, h1Var3.f4312b, g1Var3.f4309b, i1Var.a).exists()) {
                                d.a("Found merge task for session %s with pack %s and slice %s.", Integer.valueOf(h1Var3.a), h1Var3.c.a, i1Var.a);
                                int i2 = h1Var3.a;
                                g1 g1Var4 = h1Var3.c;
                                o2Var = new x1(i2, g1Var4.a, h1Var3.f4312b, g1Var4.f4309b, i1Var.a);
                                break loop2;
                            }
                        }
                    }
                }
                if (o2Var == null) {
                    Iterator it3 = arrayList.iterator();
                    loop4: while (true) {
                        if (!it3.hasNext()) {
                            o2Var = null;
                            break;
                        }
                        h1 h1Var4 = (h1) it3.next();
                        if (u1.f(h1Var4.c.c)) {
                            for (i1 i1Var2 : h1Var4.c.f4310e) {
                                if (b(h1Var4, i1Var2)) {
                                    a0 a0Var3 = this.f4332b;
                                    g1 g1Var5 = h1Var4.c;
                                    if (a0Var3.v(g1Var5.a, h1Var4.f4312b, g1Var5.f4309b, i1Var2.a).exists()) {
                                        d.a("Found verify task for session %s with pack %s and slice %s.", Integer.valueOf(h1Var4.a), h1Var4.c.a, i1Var2.a);
                                        int i3 = h1Var4.a;
                                        g1 g1Var6 = h1Var4.c;
                                        String str = g1Var6.a;
                                        int i4 = h1Var4.f4312b;
                                        long j = g1Var6.f4309b;
                                        String str2 = i1Var2.a;
                                        String str3 = i1Var2.f4316b;
                                        long j2 = i1Var2.c;
                                        o2Var = new o2(i3, str, i4, j, str2, str3);
                                        break loop4;
                                    }
                                }
                            }
                        }
                    }
                    if (o2Var == null) {
                        Iterator it4 = arrayList.iterator();
                        loop6: while (true) {
                            if (!it4.hasNext()) {
                                p0Var = null;
                                break;
                            }
                            h1 h1Var5 = (h1) it4.next();
                            if (u1.f(h1Var5.c.c)) {
                                for (i1 i1Var3 : h1Var5.c.f4310e) {
                                    if (!c(i1Var3)) {
                                        a0 a0Var4 = this.f4332b;
                                        g1 g1Var7 = h1Var5.c;
                                        Iterator it5 = it4;
                                        try {
                                            iK = new l2(a0Var4, g1Var7.a, h1Var5.f4312b, g1Var7.f4309b, i1Var3.a).k();
                                        } catch (IOException e3) {
                                            d.b("Slice checkpoint corrupt, restarting extraction. %s", e3);
                                            iK = 0;
                                        }
                                        if (iK != -1 && i1Var3.d.get(iK).a) {
                                            d.a("Found extraction task using compression format %s for session %s, pack %s, slice %s, chunk %s.", Integer.valueOf(i1Var3.f4317e), Integer.valueOf(h1Var5.a), h1Var5.c.a, i1Var3.a, Integer.valueOf(iK));
                                            InputStream inputStreamA = this.c.a(h1Var5.a, h1Var5.c.a, i1Var3.a, iK);
                                            int i5 = h1Var5.a;
                                            g1 g1Var8 = h1Var5.c;
                                            String str4 = g1Var8.a;
                                            int i6 = h1Var5.f4312b;
                                            long j3 = g1Var8.f4309b;
                                            String str5 = i1Var3.a;
                                            int i7 = i1Var3.f4317e;
                                            int size = i1Var3.d.size();
                                            g1 g1Var9 = h1Var5.c;
                                            p0Var = new p0(i5, str4, i6, j3, str5, i7, iK, size, g1Var9.d, g1Var9.c, inputStreamA);
                                            break loop6;
                                        }
                                        it4 = it5;
                                    }
                                }
                            }
                        }
                        if (p0Var != null) {
                            this.a.b();
                            return p0Var;
                        }
                        Iterator it6 = arrayList.iterator();
                        loop8: while (true) {
                            if (!it6.hasNext()) {
                                h2Var = null;
                                break;
                            }
                            h1 h1Var6 = (h1) it6.next();
                            if (u1.f(h1Var6.c.c)) {
                                for (i1 i1Var4 : h1Var6.c.f4310e) {
                                    if (c(i1Var4) && i1Var4.d.get(0).a && !b(h1Var6, i1Var4)) {
                                        d.a("Found patch slice task using patch format %s for session %s, pack %s, slice %s.", Integer.valueOf(i1Var4.f), Integer.valueOf(h1Var6.a), h1Var6.c.a, i1Var4.a);
                                        InputStream inputStreamA2 = this.c.a(h1Var6.a, h1Var6.c.a, i1Var4.a, 0);
                                        int i8 = h1Var6.a;
                                        String str6 = h1Var6.c.a;
                                        h2Var = new h2(i8, str6, this.f4332b.G(str6), this.f4332b.H(h1Var6.c.a), h1Var6.f4312b, h1Var6.c.f4309b, i1Var4.f, i1Var4.a, i1Var4.c, inputStreamA2);
                                        break loop8;
                                    }
                                }
                            }
                        }
                        this.a.b();
                        if (h2Var != null) {
                            return h2Var;
                        }
                        return null;
                    }
                }
            }
            this.a.b();
            return o2Var;
        } catch (Throwable th) {
            this.a.b();
            throw th;
        }
    }
}
