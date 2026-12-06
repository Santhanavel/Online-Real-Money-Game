package okhttp3;

import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: JavaNetCookieJar.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CookieHandler f6771b;

    public z(CookieHandler cookieHandler) {
        kotlin.u.d.l.e(cookieHandler, "cookieHandler");
        this.f6771b = cookieHandler;
    }

    private final List<n> e(x xVar, String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i = 0;
        while (i < length) {
            int iN = okhttp3.k0.c.n(str, ";,", i, length);
            int iM = okhttp3.k0.c.m(str, '=', i, iN);
            String strU = okhttp3.k0.c.U(str, i, iM);
            if (!kotlin.text.p.B(strU, "$", false, 2, null)) {
                String strU2 = iM < iN ? okhttp3.k0.c.U(str, iM + 1, iN) : "";
                if (kotlin.text.p.B(strU2, "\"", false, 2, null) && kotlin.text.p.n(strU2, "\"", false, 2, null)) {
                    int length2 = strU2.length() - 1;
                    if (strU2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    strU2 = strU2.substring(1, length2);
                    kotlin.u.d.l.d(strU2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                n.a aVar = new n.a();
                aVar.d(strU);
                aVar.e(strU2);
                aVar.b(xVar.h());
                arrayList.add(aVar.a());
            }
            i = iN + 1;
        }
        return arrayList;
    }

    @Override // okhttp3.p
    public void a(x xVar, List<n> list) {
        kotlin.u.d.l.e(xVar, PaymentConstants.URL);
        kotlin.u.d.l.e(list, "cookies");
        ArrayList arrayList = new ArrayList();
        Iterator<n> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(okhttp3.k0.b.a(it.next(), true));
        }
        try {
            this.f6771b.put(xVar.r(), kotlin.collections.f0.b(kotlin.o.a("Set-Cookie", arrayList)));
        } catch (IOException e2) {
            okhttp3.k0.j.h hVarG = okhttp3.k0.j.h.c.g();
            StringBuilder sb = new StringBuilder();
            sb.append("Saving cookies failed for ");
            x xVarP = xVar.p("/...");
            kotlin.u.d.l.c(xVarP);
            sb.append(xVarP);
            hVarG.k(sb.toString(), 5, e2);
        }
    }

    @Override // okhttp3.p
    public List<n> c(x xVar) {
        kotlin.u.d.l.e(xVar, PaymentConstants.URL);
        try {
            Map<String, List<String>> map = this.f6771b.get(xVar.r(), kotlin.collections.g0.d());
            ArrayList arrayList = null;
            kotlin.u.d.l.d(map, "cookieHeaders");
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (kotlin.text.p.o("Cookie", key, true) || kotlin.text.p.o("Cookie2", key, true)) {
                    kotlin.u.d.l.d(value, "value");
                    if (!value.isEmpty()) {
                        for (String str : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            kotlin.u.d.l.d(str, "header");
                            arrayList.addAll(e(xVar, str));
                        }
                    }
                }
            }
            if (arrayList == null) {
                return kotlin.collections.o.i();
            }
            List<n> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.u.d.l.d(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        } catch (IOException e2) {
            okhttp3.k0.j.h hVarG = okhttp3.k0.j.h.c.g();
            StringBuilder sb = new StringBuilder();
            sb.append("Loading cookies failed for ");
            x xVarP = xVar.p("/...");
            kotlin.u.d.l.c(xVarP);
            sb.append(xVarP);
            hVarG.k(sb.toString(), 5, e2);
            return kotlin.collections.o.i();
        }
    }
}
