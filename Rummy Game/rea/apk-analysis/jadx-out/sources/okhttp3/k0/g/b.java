package okhttp3.k0.g;

import f2.q;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.text.p;
import kotlin.u.d.l;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.y;

/* JADX INFO: compiled from: CallServerInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements y {
    private final boolean a;

    public b(boolean z) {
        this.a = z;
    }

    @Override // okhttp3.y
    public f0 a(y.a aVar) throws IOException {
        f0.a aVarQ;
        boolean z;
        f0 f0VarC;
        l.e(aVar, "chain");
        g gVar = (g) aVar;
        okhttp3.internal.connection.c cVarF = gVar.f();
        l.c(cVarF);
        d0 d0VarH = gVar.h();
        e0 e0VarA = d0VarH.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        cVarF.v(d0VarH);
        if (!f.b(d0VarH.h()) || e0VarA == null) {
            cVarF.o();
            aVarQ = null;
            z = true;
        } else {
            if (p.o("100-continue", d0VarH.d("Expect"), true)) {
                cVarF.f();
                aVarQ = cVarF.q(true);
                cVarF.s();
                z = false;
            } else {
                aVarQ = null;
                z = true;
            }
            if (aVarQ != null) {
                cVarF.o();
                if (!cVarF.h().v()) {
                    cVarF.n();
                }
            } else if (e0VarA.f()) {
                cVarF.f();
                e0VarA.h(q.c(cVarF.c(d0VarH, true)));
            } else {
                f2.g gVarC = q.c(cVarF.c(d0VarH, false));
                e0VarA.h(gVarC);
                gVarC.close();
            }
        }
        if (e0VarA == null || !e0VarA.f()) {
            cVarF.e();
        }
        if (aVarQ == null) {
            aVarQ = cVarF.q(false);
            l.c(aVarQ);
            if (z) {
                cVarF.s();
                z = false;
            }
        }
        aVarQ.r(d0VarH);
        aVarQ.i(cVarF.h().r());
        aVarQ.s(jCurrentTimeMillis);
        aVarQ.q(System.currentTimeMillis());
        f0 f0VarC2 = aVarQ.c();
        int iG = f0VarC2.g();
        if (iG == 100) {
            f0.a aVarQ2 = cVarF.q(false);
            l.c(aVarQ2);
            if (z) {
                cVarF.s();
            }
            aVarQ2.r(d0VarH);
            aVarQ2.i(cVarF.h().r());
            aVarQ2.s(jCurrentTimeMillis);
            aVarQ2.q(System.currentTimeMillis());
            f0VarC2 = aVarQ2.c();
            iG = f0VarC2.g();
        }
        cVarF.r(f0VarC2);
        if (this.a && iG == 101) {
            f0.a aVarE = f0VarC2.E();
            aVarE.b(okhttp3.k0.c.c);
            f0VarC = aVarE.c();
        } else {
            f0.a aVarE2 = f0VarC2.E();
            aVarE2.b(cVarF.p(f0VarC2));
            f0VarC = aVarE2.c();
        }
        if (p.o("close", f0VarC.J().d("Connection"), true) || p.o("close", f0.w(f0VarC, "Connection", null, 2, null), true)) {
            cVarF.n();
        }
        if (iG == 204 || iG == 205) {
            g0 g0VarA = f0VarC.a();
            if ((g0VarA != null ? g0VarA.f() : -1L) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(iG);
                sb.append(" had non-zero Content-Length: ");
                g0 g0VarA2 = f0VarC.a();
                sb.append(g0VarA2 != null ? Long.valueOf(g0VarA2.f()) : null);
                throw new ProtocolException(sb.toString());
            }
        }
        return f0VarC;
    }
}
