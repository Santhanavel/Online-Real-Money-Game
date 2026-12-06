package com.google.firebase.perf.config;

import android.content.Context;
import com.google.firebase.perf.BuildConfig;

/* JADX INFO: compiled from: ConfigResolver.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static final com.google.firebase.perf.g.a d = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile d f4812e;
    private final RemoteConfigManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.firebase.perf.util.b f4813b;
    private y c;

    public d(RemoteConfigManager remoteConfigManager, com.google.firebase.perf.util.b bVar, y yVar) {
        this.a = remoteConfigManager == null ? RemoteConfigManager.getInstance() : remoteConfigManager;
        this.f4813b = bVar == null ? new com.google.firebase.perf.util.b() : bVar;
        this.c = yVar == null ? y.d() : yVar;
    }

    private boolean G(long j) {
        return j >= 0;
    }

    private boolean H(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(";")) {
            if (str2.trim().equals(BuildConfig.FIREPERF_VERSION_NAME)) {
                return true;
            }
        }
        return false;
    }

    private boolean I(long j) {
        return j >= 0;
    }

    private boolean K(float f) {
        return 0.0f <= f && f <= 1.0f;
    }

    private boolean L(long j) {
        return j > 0;
    }

    private boolean M(long j) {
        return j > 0;
    }

    private com.google.firebase.perf.util.c<Boolean> b(x<Boolean> xVar) {
        return this.c.a(xVar.a());
    }

    private com.google.firebase.perf.util.c<Float> c(x<Float> xVar) {
        return this.c.c(xVar.a());
    }

    private com.google.firebase.perf.util.c<Long> d(x<Long> xVar) {
        return this.c.e(xVar.a());
    }

    private com.google.firebase.perf.util.c<String> e(x<String> xVar) {
        return this.c.f(xVar.a());
    }

    public static synchronized d g() {
        if (f4812e == null) {
            f4812e = new d(null, null, null);
        }
        return f4812e;
    }

    private boolean j() {
        n nVarE = n.e();
        com.google.firebase.perf.util.c<Boolean> cVarT = t(nVarE);
        if (!cVarT.d()) {
            com.google.firebase.perf.util.c<Boolean> cVarB = b(nVarE);
            return cVarB.d() ? cVarB.c().booleanValue() : nVarE.d().booleanValue();
        }
        if (this.a.isLastFetchFailed()) {
            return false;
        }
        this.c.l(nVarE.a(), cVarT.c().booleanValue());
        return cVarT.c().booleanValue();
    }

    private boolean k() {
        m mVarE = m.e();
        com.google.firebase.perf.util.c<String> cVarW = w(mVarE);
        if (cVarW.d()) {
            this.c.k(mVarE.a(), cVarW.c());
            return H(cVarW.c());
        }
        com.google.firebase.perf.util.c<String> cVarE = e(mVarE);
        return cVarE.d() ? H(cVarE.c()) : H(mVarE.d());
    }

    private com.google.firebase.perf.util.c<Boolean> m(x<Boolean> xVar) {
        return this.f4813b.b(xVar.b());
    }

    private com.google.firebase.perf.util.c<Float> n(x<Float> xVar) {
        return this.f4813b.c(xVar.b());
    }

    private com.google.firebase.perf.util.c<Long> o(x<Long> xVar) {
        return this.f4813b.e(xVar.b());
    }

    private com.google.firebase.perf.util.c<Boolean> t(x<Boolean> xVar) {
        return this.a.getBoolean(xVar.c());
    }

    private com.google.firebase.perf.util.c<Float> u(x<Float> xVar) {
        return this.a.getFloat(xVar.c());
    }

    private com.google.firebase.perf.util.c<Long> v(x<Long> xVar) {
        return this.a.getLong(xVar.c());
    }

    private com.google.firebase.perf.util.c<String> w(x<String> xVar) {
        return this.a.getString(xVar.c());
    }

    public long A() {
        r rVarE = r.e();
        com.google.firebase.perf.util.c<Long> cVarO = o(rVarE);
        if (cVarO.d() && I(cVarO.c().longValue())) {
            return cVarO.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarV = v(rVarE);
        if (cVarV.d() && I(cVarV.c().longValue())) {
            this.c.j(rVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(rVarE);
        return (cVarD.d() && I(cVarD.c().longValue())) ? cVarD.c().longValue() : rVarE.d().longValue();
    }

    public long B() {
        s sVarE = s.e();
        com.google.firebase.perf.util.c<Long> cVarO = o(sVarE);
        if (cVarO.d() && I(cVarO.c().longValue())) {
            return cVarO.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarV = v(sVarE);
        if (cVarV.d() && I(cVarV.c().longValue())) {
            this.c.j(sVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(sVarE);
        return (cVarD.d() && I(cVarD.c().longValue())) ? cVarD.c().longValue() : sVarE.d().longValue();
    }

    public float C() {
        t tVarE = t.e();
        com.google.firebase.perf.util.c<Float> cVarN = n(tVarE);
        if (cVarN.d()) {
            float fFloatValue = cVarN.c().floatValue() / 100.0f;
            if (K(fFloatValue)) {
                return fFloatValue;
            }
        }
        com.google.firebase.perf.util.c<Float> cVarU = u(tVarE);
        if (cVarU.d() && K(cVarU.c().floatValue())) {
            this.c.i(tVarE.a(), cVarU.c().floatValue());
            return cVarU.c().floatValue();
        }
        com.google.firebase.perf.util.c<Float> cVarC = c(tVarE);
        return (cVarC.d() && K(cVarC.c().floatValue())) ? cVarC.c().floatValue() : tVarE.d().floatValue();
    }

    public long D() {
        u uVarE = u.e();
        com.google.firebase.perf.util.c<Long> cVarV = v(uVarE);
        if (cVarV.d() && G(cVarV.c().longValue())) {
            this.c.j(uVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(uVarE);
        return (cVarD.d() && G(cVarD.c().longValue())) ? cVarD.c().longValue() : uVarE.d().longValue();
    }

    public long E() {
        v vVarE = v.e();
        com.google.firebase.perf.util.c<Long> cVarV = v(vVarE);
        if (cVarV.d() && G(cVarV.c().longValue())) {
            this.c.j(vVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(vVarE);
        return (cVarD.d() && G(cVarD.c().longValue())) ? cVarD.c().longValue() : vVarE.d().longValue();
    }

    public float F() {
        w wVarE = w.e();
        com.google.firebase.perf.util.c<Float> cVarU = u(wVarE);
        if (cVarU.d() && K(cVarU.c().floatValue())) {
            this.c.i(wVarE.a(), cVarU.c().floatValue());
            return cVarU.c().floatValue();
        }
        com.google.firebase.perf.util.c<Float> cVarC = c(wVarE);
        return (cVarC.d() && K(cVarC.c().floatValue())) ? cVarC.c().floatValue() : wVarE.d().floatValue();
    }

    public boolean J() {
        Boolean boolI = i();
        return (boolI == null || boolI.booleanValue()) && l();
    }

    public void N(Context context) {
        d.i(com.google.firebase.perf.util.i.b(context));
        this.c.h(context);
    }

    public void O(Context context) {
        N(context.getApplicationContext());
    }

    public void P(com.google.firebase.perf.util.b bVar) {
        this.f4813b = bVar;
    }

    public String a() {
        String strF;
        h hVarE = h.e();
        if (BuildConfig.ENFORCE_DEFAULT_LOG_SRC.booleanValue()) {
            return hVarE.d();
        }
        String strC = hVarE.c();
        long jLongValue = strC != null ? ((Long) this.a.getRemoteConfigValueOrDefault(strC, -1L)).longValue() : -1L;
        String strA = hVarE.a();
        if (!h.g(jLongValue) || (strF = h.f(jLongValue)) == null) {
            com.google.firebase.perf.util.c<String> cVarE = e(hVarE);
            return cVarE.d() ? cVarE.c() : hVarE.d();
        }
        this.c.k(strA, strF);
        return strF;
    }

    public float f() {
        g gVarE = g.e();
        com.google.firebase.perf.util.c<Float> cVarN = n(gVarE);
        if (cVarN.d()) {
            float fFloatValue = cVarN.c().floatValue() / 100.0f;
            if (K(fFloatValue)) {
                return fFloatValue;
            }
        }
        com.google.firebase.perf.util.c<Float> cVarU = u(gVarE);
        if (cVarU.d() && K(cVarU.c().floatValue())) {
            this.c.i(gVarE.a(), cVarU.c().floatValue());
            return cVarU.c().floatValue();
        }
        com.google.firebase.perf.util.c<Float> cVarC = c(gVarE);
        return (cVarC.d() && K(cVarC.c().floatValue())) ? cVarC.c().floatValue() : gVarE.d().floatValue();
    }

    public Boolean h() {
        e eVarE = e.e();
        com.google.firebase.perf.util.c<Boolean> cVarM = m(eVarE);
        return cVarM.d() ? cVarM.c() : eVarE.d();
    }

    public Boolean i() {
        if (h().booleanValue()) {
            return Boolean.FALSE;
        }
        f fVarD = f.d();
        com.google.firebase.perf.util.c<Boolean> cVarB = b(fVarD);
        if (cVarB.d()) {
            return cVarB.c();
        }
        com.google.firebase.perf.util.c<Boolean> cVarM = m(fVarD);
        if (cVarM.d()) {
            return cVarM.c();
        }
        return null;
    }

    public boolean l() {
        return j() && !k();
    }

    public long p() {
        i iVarE = i.e();
        com.google.firebase.perf.util.c<Long> cVarV = v(iVarE);
        if (cVarV.d() && G(cVarV.c().longValue())) {
            this.c.j(iVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(iVarE);
        return (cVarD.d() && G(cVarD.c().longValue())) ? cVarD.c().longValue() : iVarE.d().longValue();
    }

    public long q() {
        j jVarE = j.e();
        com.google.firebase.perf.util.c<Long> cVarV = v(jVarE);
        if (cVarV.d() && G(cVarV.c().longValue())) {
            this.c.j(jVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(jVarE);
        return (cVarD.d() && G(cVarD.c().longValue())) ? cVarD.c().longValue() : jVarE.d().longValue();
    }

    public float r() {
        k kVarE = k.e();
        com.google.firebase.perf.util.c<Float> cVarU = u(kVarE);
        if (cVarU.d() && K(cVarU.c().floatValue())) {
            this.c.i(kVarE.a(), cVarU.c().floatValue());
            return cVarU.c().floatValue();
        }
        com.google.firebase.perf.util.c<Float> cVarC = c(kVarE);
        return (cVarC.d() && K(cVarC.c().floatValue())) ? cVarC.c().floatValue() : kVarE.d().floatValue();
    }

    public long s() {
        l lVarE = l.e();
        com.google.firebase.perf.util.c<Long> cVarV = v(lVarE);
        if (cVarV.d() && M(cVarV.c().longValue())) {
            this.c.j(lVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(lVarE);
        return (cVarD.d() && M(cVarD.c().longValue())) ? cVarD.c().longValue() : lVarE.d().longValue();
    }

    public long x() {
        o oVarE = o.e();
        com.google.firebase.perf.util.c<Long> cVarO = o(oVarE);
        if (cVarO.d() && I(cVarO.c().longValue())) {
            return cVarO.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarV = v(oVarE);
        if (cVarV.d() && I(cVarV.c().longValue())) {
            this.c.j(oVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(oVarE);
        return (cVarD.d() && I(cVarD.c().longValue())) ? cVarD.c().longValue() : oVarE.d().longValue();
    }

    public long y() {
        p pVarE = p.e();
        com.google.firebase.perf.util.c<Long> cVarO = o(pVarE);
        if (cVarO.d() && I(cVarO.c().longValue())) {
            return cVarO.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarV = v(pVarE);
        if (cVarV.d() && I(cVarV.c().longValue())) {
            this.c.j(pVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(pVarE);
        return (cVarD.d() && I(cVarD.c().longValue())) ? cVarD.c().longValue() : pVarE.d().longValue();
    }

    public long z() {
        q qVarE = q.e();
        com.google.firebase.perf.util.c<Long> cVarO = o(qVarE);
        if (cVarO.d() && L(cVarO.c().longValue())) {
            return cVarO.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarV = v(qVarE);
        if (cVarV.d() && L(cVarV.c().longValue())) {
            this.c.j(qVarE.a(), cVarV.c().longValue());
            return cVarV.c().longValue();
        }
        com.google.firebase.perf.util.c<Long> cVarD = d(qVarE);
        return (cVarD.d() && L(cVarD.c().longValue())) ? cVarD.c().longValue() : qVarE.d().longValue();
    }
}
