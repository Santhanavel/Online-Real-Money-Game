package live.hms.video.a.g;

import java.math.BigInteger;
import java.util.HashMap;
import kotlin.k;
import live.hms.video.a.d.l;

/* JADX INFO: compiled from: BitrateCalculator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private final HashMap<String, k<Double, BigInteger>> a = new HashMap<>();

    public final double a(l lVar) {
        kotlin.u.d.l.e(lVar, "stat");
        String strC = lVar.c();
        if (lVar.c() == null || lVar.b() == null) {
            return 0.0d;
        }
        k<Double, BigInteger> kVar = this.a.get(lVar.c());
        Double dC = kVar == null ? null : kVar.c();
        BigInteger bigIntegerD = kVar != null ? kVar.d() : null;
        Double dB = lVar.b();
        BigInteger bigIntegerA = lVar.a();
        double dFloatValue = (bigIntegerD == null || dC == null || bigIntegerA == null || dB == null) ? -1.0d : ((double) ((bigIntegerA.floatValue() - bigIntegerD.floatValue()) * 0.008f)) / ((dB.doubleValue() - dC.doubleValue()) / ((double) 1000000));
        if (strC == null) {
            return dFloatValue;
        }
        this.a.put(strC, new k<>(dB, bigIntegerA));
        return dFloatValue;
    }
}
