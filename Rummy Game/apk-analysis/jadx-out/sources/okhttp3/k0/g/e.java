package okhttp3.k0.g;

import in.juspay.hypersdk.core.PaymentConstants;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.g0;
import kotlin.text.p;
import kotlin.u.d.l;
import okhttp3.f0;
import okhttp3.n;
import okhttp3.w;
import okhttp3.x;

/* JADX INFO: compiled from: HttpHeaders.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final f2.i a = f2.i.f5612e.d("\"\\");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f2.i f6704b = f2.i.f5612e.d("\t ,=");

    public static final List<okhttp3.i> a(w wVar, String str) {
        l.e(wVar, "$this$parseChallenges");
        l.e(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = wVar.size();
        for (int i = 0; i < size; i++) {
            if (p.o(str, wVar.b(i), true)) {
                f2.f fVar = new f2.f();
                fVar.X0(wVar.h(i));
                try {
                    c(fVar, arrayList);
                } catch (EOFException e2) {
                    okhttp3.k0.j.h.c.g().k("Unable to parse challenge", 5, e2);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(f0 f0Var) {
        l.e(f0Var, "$this$promisesBody");
        if (l.a(f0Var.J().h(), "HEAD")) {
            return false;
        }
        int iG = f0Var.g();
        return (((iG >= 100 && iG < 200) || iG == 204 || iG == 304) && okhttp3.k0.c.s(f0Var) == -1 && !p.o("chunked", f0.w(f0Var, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x0085 A[EDGE_INSN: B:59:0x0085->B:28:0x0085 BREAK  A[LOOP:2: B:22:0x0072->B:48:0x00c5], SYNTHETIC] */
    private static final void c(f2.f fVar, List<okhttp3.i> list) throws EOFException {
        String strE;
        while (true) {
            String strE2 = null;
            while (true) {
                if (strE2 == null) {
                    g(fVar);
                    strE2 = e(fVar);
                    if (strE2 == null) {
                        return;
                    }
                }
                boolean zG = g(fVar);
                String strE3 = e(fVar);
                if (strE3 == null) {
                    if (fVar.I()) {
                        list.add(new okhttp3.i(strE2, g0.d()));
                        return;
                    }
                    return;
                }
                byte b2 = (byte) 61;
                int iH = okhttp3.k0.c.H(fVar, b2);
                boolean zG2 = g(fVar);
                if (zG || !(zG2 || fVar.I())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iH2 = iH + okhttp3.k0.c.H(fVar, b2);
                    while (true) {
                        if (strE3 != null) {
                            if (iH2 == 0) {
                                break;
                                break;
                            }
                            if (iH2 <= 1) {
                                return;
                            }
                            if (h(fVar, (byte) 34)) {
                                strE = d(fVar);
                            } else {
                                strE = e(fVar);
                            }
                            if (strE != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                        strE3 = e(fVar);
                        if (g(fVar)) {
                            break;
                        }
                        iH2 = okhttp3.k0.c.H(fVar, b2);
                        if (iH2 == 0) {
                            break;
                        }
                        if (iH2 <= 1 || g(fVar)) {
                            return;
                        }
                        if (h(fVar, (byte) 34)) {
                            strE = d(fVar);
                        } else {
                            strE = e(fVar);
                        }
                        if (strE != null || ((String) linkedHashMap.put(strE3, strE)) != null) {
                            return;
                        }
                        if (!g(fVar) && !fVar.I()) {
                            return;
                        } else {
                            strE3 = null;
                        }
                    }
                    list.add(new okhttp3.i(strE2, linkedHashMap));
                    strE2 = strE3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strE3 + p.t("=", iH));
                    l.d(mapSingletonMap, "Collections.singletonMap…ek + \"=\".repeat(eqCount))");
                    list.add(new okhttp3.i(strE2, mapSingletonMap));
                }
            }
        }
    }

    private static final String d(f2.f fVar) throws EOFException {
        byte b2 = (byte) 34;
        if (!(fVar.readByte() == b2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        f2.f fVar2 = new f2.f();
        while (true) {
            long jQ = fVar.Q(a);
            if (jQ == -1) {
                return null;
            }
            if (fVar.p(jQ) == b2) {
                fVar2.e0(fVar, jQ);
                fVar.readByte();
                return fVar2.z0();
            }
            if (fVar.J0() == jQ + 1) {
                return null;
            }
            fVar2.e0(fVar, jQ);
            fVar.readByte();
            fVar2.e0(fVar, 1L);
        }
    }

    private static final String e(f2.f fVar) {
        long jQ = fVar.Q(f6704b);
        if (jQ == -1) {
            jQ = fVar.J0();
        }
        if (jQ != 0) {
            return fVar.A0(jQ);
        }
        return null;
    }

    public static final void f(okhttp3.p pVar, x xVar, w wVar) {
        l.e(pVar, "$this$receiveHeaders");
        l.e(xVar, PaymentConstants.URL);
        l.e(wVar, "headers");
        if (pVar == okhttp3.p.a) {
            return;
        }
        List<n> listE = n.n.e(xVar, wVar);
        if (listE.isEmpty()) {
            return;
        }
        pVar.a(xVar, listE);
    }

    private static final boolean g(f2.f fVar) throws EOFException {
        boolean z = false;
        while (!fVar.I()) {
            byte bP = fVar.p(0L);
            if (bP == 9 || bP == 32) {
                fVar.readByte();
            } else {
                if (bP != 44) {
                    break;
                }
                fVar.readByte();
                z = true;
            }
        }
        return z;
    }

    private static final boolean h(f2.f fVar, byte b2) {
        return !fVar.I() && fVar.p(0L) == b2;
    }
}
