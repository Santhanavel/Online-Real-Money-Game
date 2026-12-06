package okhttp3.k0.g;

import f2.q;
import java.io.IOException;
import java.util.List;
import kotlin.collections.m;
import kotlin.u.d.l;
import okhttp3.a0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.n;
import okhttp3.p;
import okhttp3.w;
import okhttp3.y;

/* JADX INFO: compiled from: BridgeInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements y {
    private final p a;

    public a(p pVar) {
        l.e(pVar, "cookieJar");
        this.a = pVar;
    }

    private final String b(List<n> list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                m.q();
                throw null;
            }
            n nVar = (n) obj;
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(nVar.e());
            sb.append('=');
            sb.append(nVar.g());
            i = i2;
        }
        String string = sb.toString();
        l.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // okhttp3.y
    public f0 a(y.a aVar) throws IOException {
        g0 g0VarA;
        l.e(aVar, "chain");
        d0 d0VarH = aVar.H();
        d0.a aVarI = d0VarH.i();
        e0 e0VarA = d0VarH.a();
        if (e0VarA != null) {
            a0 a0VarB = e0VarA.b();
            if (a0VarB != null) {
                aVarI.e("Content-Type", a0VarB.toString());
            }
            long jA = e0VarA.a();
            if (jA != -1) {
                aVarI.e("Content-Length", String.valueOf(jA));
                aVarI.i("Transfer-Encoding");
            } else {
                aVarI.e("Transfer-Encoding", "chunked");
                aVarI.i("Content-Length");
            }
        }
        boolean z = false;
        if (d0VarH.d("Host") == null) {
            aVarI.e("Host", okhttp3.k0.c.P(d0VarH.l(), false, 1, null));
        }
        if (d0VarH.d("Connection") == null) {
            aVarI.e("Connection", "Keep-Alive");
        }
        if (d0VarH.d("Accept-Encoding") == null && d0VarH.d("Range") == null) {
            aVarI.e("Accept-Encoding", "gzip");
            z = true;
        }
        List<n> listC = this.a.c(d0VarH.l());
        if (!listC.isEmpty()) {
            aVarI.e("Cookie", b(listC));
        }
        if (d0VarH.d("User-Agent") == null) {
            aVarI.e("User-Agent", "okhttp/4.9.1");
        }
        f0 f0VarA = aVar.a(aVarI.b());
        e.f(this.a, d0VarH.l(), f0VarA.x());
        f0.a aVarE = f0VarA.E();
        aVarE.r(d0VarH);
        if (z && kotlin.text.p.o("gzip", f0.w(f0VarA, "Content-Encoding", null, 2, null), true) && e.b(f0VarA) && (g0VarA = f0VarA.a()) != null) {
            f2.n nVar = new f2.n(g0VarA.m());
            w.a aVarD = f0VarA.x().d();
            aVarD.g("Content-Encoding");
            aVarD.g("Content-Length");
            aVarE.k(aVarD.d());
            aVarE.b(new h(f0.w(f0VarA, "Content-Type", null, 2, null), -1L, q.d(nVar)));
        }
        return aVarE.c();
    }
}
