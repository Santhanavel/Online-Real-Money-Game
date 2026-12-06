package live.hms.video.e;

import java.math.BigInteger;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.w;

/* JADX INFO: compiled from: BundleToStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final live.hms.video.a.g.a a = new live.hms.video.a.g.a();

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(live.hms.video.a.d.i iVar, live.hms.video.a.g.i iVar2, kotlin.u.c.l<? super String, ? extends live.hms.video.media.tracks.i> lVar, kotlin.u.c.l<? super String, ? extends live.hms.video.sdk.models.l> lVar2, kotlin.u.c.a<live.hms.video.sdk.models.h> aVar) {
        s sVar;
        s sVar2;
        live.hms.video.a.g.i iVar3;
        live.hms.video.a.g.i iVar4 = iVar2;
        kotlin.u.c.l<? super String, ? extends live.hms.video.media.tracks.i> lVar3 = lVar;
        kotlin.u.d.l.e(iVar, "bundle");
        kotlin.u.d.l.e(iVar4, "hmsStatsObserver");
        kotlin.u.d.l.e(lVar3, "getTrackForId");
        kotlin.u.d.l.e(lVar2, "getRemotePeerForTrackId");
        kotlin.u.d.l.e(aVar, "getLocalPeer");
        m mVar = new m(0L, null, 0L, 7, null);
        m mVar2 = new m(0L, null, 0L, 7, null);
        s sVar3 = sVar;
        s sVar4 = new s(0L, null, 0L, 7, null);
        s sVar5 = new s(0L, null, 0L, 7, null);
        Iterator<Map.Entry<String, live.hms.video.a.d.r>> it = iVar.a().entrySet().iterator();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        while (it.hasNext()) {
            Map.Entry<String, live.hms.video.a.d.r> next = it.next();
            live.hms.video.a.d.r value = next.getValue();
            if (!(value instanceof live.hms.video.a.d.g)) {
                if (value instanceof live.hms.video.a.d.l.a.b) {
                    double dA = this.a.a((live.hms.video.a.d.l) value);
                    live.hms.video.a.d.l.a.b bVar = (live.hms.video.a.d.l.a.b) value;
                    BigInteger bigIntegerA = bVar.a();
                    long jLongValue = bigIntegerA == null ? 0L : bigIntegerA.longValue();
                    Double dG = bVar.g();
                    Long lValueOf = Long.valueOf(jLongValue);
                    Double dValueOf = Double.valueOf(dA);
                    live.hms.video.media.settings.f fVarF = bVar.f();
                    Number numberD = bVar.d();
                    iVar4.c(new live.hms.video.a.g.c(dG, lValueOf, dValueOf, fVarF, numberD != null ? Double.valueOf(numberD.doubleValue()) : null), lVar3.invoke(next.getKey()), aVar.c());
                    mVar2.a().add(Double.valueOf(dA));
                    mVar2.d(mVar2.b() + jLongValue);
                    long jC = mVar2.c();
                    Long lE = bVar.e();
                    mVar2.e(jC + (lE != null ? lE.longValue() : 0L));
                } else {
                    it = it;
                    if (value instanceof live.hms.video.a.d.l.a.C0353a) {
                        double dA2 = this.a.a((live.hms.video.a.d.l) value);
                        live.hms.video.a.d.l.a.C0353a c0353a = (live.hms.video.a.d.l.a.C0353a) value;
                        BigInteger bigIntegerA2 = c0353a.a();
                        long jLongValue2 = bigIntegerA2 == null ? 0L : bigIntegerA2.longValue();
                        Double dE = c0353a.e();
                        BigInteger bigIntegerA3 = c0353a.a();
                        iVar4.a(new live.hms.video.a.g.b(dE, bigIntegerA3 != null ? Long.valueOf(bigIntegerA3.longValue()) : null, Double.valueOf(dA2)), lVar3.invoke(next.getKey()), aVar.c());
                        mVar.a().add(Double.valueOf(dA2));
                        mVar.d(mVar.b() + jLongValue2);
                        long jC2 = mVar.c();
                        Long lD = c0353a.d();
                        mVar.e(jC2 + (lD != null ? lD.longValue() : 0L));
                        sVar = sVar3;
                        mVar2 = mVar2;
                        sVar2 = sVar5;
                        iVar3 = iVar4;
                        dDoubleValue = dDoubleValue;
                        dDoubleValue2 = dDoubleValue2;
                    } else {
                        dDoubleValue = dDoubleValue;
                        dDoubleValue2 = dDoubleValue2;
                        if (value instanceof live.hms.video.a.d.b) {
                            double dA3 = this.a.a((live.hms.video.a.d.l) value);
                            live.hms.video.a.d.b bVar2 = (live.hms.video.a.d.b) value;
                            BigInteger bigIntegerA4 = bVar2.a();
                            long jLongValue3 = bigIntegerA4 == null ? 0L : bigIntegerA4.longValue();
                            iVar4.b(new live.hms.video.a.g.f(bVar2.d(), Long.valueOf(jLongValue3), Double.valueOf(dA3), bVar2.h(), bVar2.g()), lVar3.invoke(next.getKey()), lVar2.invoke(next.getKey()));
                            long jB = sVar3.b() + jLongValue3;
                            sVar = sVar3;
                            sVar.d(jB);
                            sVar.a().add(Double.valueOf(dA3));
                            long jC3 = sVar.c();
                            Long lH = bVar2.h();
                            sVar.e(jC3 + (lH != null ? lH.longValue() : 0L));
                            mVar2 = mVar2;
                            sVar2 = sVar5;
                            iVar3 = iVar4;
                            dDoubleValue = dDoubleValue;
                            dDoubleValue2 = dDoubleValue2;
                        } else {
                            sVar = sVar3;
                            if (value instanceof live.hms.video.a.d.o) {
                                double dA4 = this.a.a((live.hms.video.a.d.l) value);
                                live.hms.video.a.d.o oVar = (live.hms.video.a.d.o) value;
                                BigInteger bigIntegerA5 = oVar.a();
                                long jLongValue4 = bigIntegerA5 == null ? 0L : bigIntegerA5.longValue();
                                iVar3 = iVar2;
                                iVar3.d(new live.hms.video.a.g.g(oVar.g(), Long.valueOf(jLongValue4), Double.valueOf(dA4), oVar.k(), oVar.j(), (oVar.e() == null || oVar.d() == null) ? null : new live.hms.video.media.settings.f((int) oVar.e().longValue(), (int) oVar.d().longValue()), oVar.f()), lVar3.invoke(next.getKey()), lVar2.invoke(next.getKey()));
                                sVar2 = sVar5;
                                sVar2.d(sVar5.b() + jLongValue4);
                                sVar2.a().add(Double.valueOf(dA4));
                                long jC4 = sVar2.c();
                                Long lK = oVar.k();
                                sVar2.e(jC4 + (lK != null ? lK.longValue() : 0L));
                            } else {
                                mVar2 = mVar2;
                                sVar2 = sVar5;
                                iVar3 = iVar4;
                                if (value instanceof live.hms.video.a.d.c.a) {
                                    Double dB = ((live.hms.video.a.d.c.a) value).b();
                                    dDoubleValue = dB == null ? 0.0d : dB.doubleValue();
                                    dDoubleValue2 = dDoubleValue2;
                                } else if (value instanceof live.hms.video.a.d.c.b) {
                                    Double dB2 = ((live.hms.video.a.d.c.b) value).b();
                                    dDoubleValue2 = dB2 == null ? 0.0d : dB2.doubleValue();
                                    dDoubleValue = dDoubleValue;
                                } else if (kotlin.r.f5838b) {
                                    throw new AssertionError("Should not have reached here");
                                }
                            }
                            dDoubleValue = dDoubleValue;
                            dDoubleValue2 = dDoubleValue2;
                        }
                    }
                }
                double d = (dDoubleValue2 + dDoubleValue) / ((double) 2);
                live.hms.video.a.g.d dVar = new live.hms.video.a.g.d(mVar2.b(), sVar2.b(), sVar2.c(), 0L, w.A(mVar2.a()), w.A(sVar2.a()), d);
                live.hms.video.a.g.d dVar2 = new live.hms.video.a.g.d(mVar.b(), sVar.b(), sVar.c(), 0L, w.A(mVar.a()), w.A(sVar.a()), d);
                iVar3.e(new live.hms.video.a.g.e(new live.hms.video.a.g.d(dVar2.b() + dVar.b(), dVar2.a() + dVar.a(), dVar2.d() + dVar.d(), dVar2.c() + dVar.c(), w.A(w.R(mVar.a(), mVar2.a())), w.A(w.R(sVar.a(), sVar2.a())), d), dVar2, dVar));
                it = it;
                lVar3 = lVar;
                iVar4 = iVar3;
                sVar5 = sVar2;
                mVar2 = mVar2;
                sVar3 = sVar;
            }
            sVar = sVar3;
            mVar2 = mVar2;
            sVar2 = sVar5;
            iVar3 = iVar4;
            dDoubleValue = dDoubleValue;
            dDoubleValue2 = dDoubleValue2;
            double d3 = (dDoubleValue2 + dDoubleValue) / ((double) 2);
            live.hms.video.a.g.d dVar3 = new live.hms.video.a.g.d(mVar2.b(), sVar2.b(), sVar2.c(), 0L, w.A(mVar2.a()), w.A(sVar2.a()), d3);
            live.hms.video.a.g.d dVar4 = new live.hms.video.a.g.d(mVar.b(), sVar.b(), sVar.c(), 0L, w.A(mVar.a()), w.A(sVar.a()), d3);
            iVar3.e(new live.hms.video.a.g.e(new live.hms.video.a.g.d(dVar4.b() + dVar3.b(), dVar4.a() + dVar3.a(), dVar4.d() + dVar3.d(), dVar4.c() + dVar3.c(), w.A(w.R(mVar.a(), mVar2.a())), w.A(w.R(sVar.a(), sVar2.a())), d3), dVar4, dVar3));
            it = it;
            lVar3 = lVar;
            iVar4 = iVar3;
            sVar5 = sVar2;
            mVar2 = mVar2;
            sVar3 = sVar;
        }
    }
}
