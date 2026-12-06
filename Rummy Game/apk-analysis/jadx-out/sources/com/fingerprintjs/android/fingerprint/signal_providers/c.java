package com.fingerprintjs.android.fingerprint.signal_providers;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RawData.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: compiled from: RawData.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[StabilityLevel.valuesCustom().length];
            iArr[StabilityLevel.STABLE.ordinal()] = 1;
            iArr[StabilityLevel.OPTIMAL.ordinal()] = 2;
            iArr[StabilityLevel.UNIQUE.ordinal()] = 3;
            a = iArr;
        }
    }

    public static final List<com.fingerprintjs.android.fingerprint.signal_providers.a<?>> a(List<? extends com.fingerprintjs.android.fingerprint.signal_providers.a<?>> list, StabilityLevel stabilityLevel) {
        l.e(list, "<this>");
        l.e(stabilityLevel, "stabilityLevel");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            com.fingerprintjs.android.fingerprint.signal_providers.a aVar = (com.fingerprintjs.android.fingerprint.signal_providers.a) obj;
            int i = a.a[stabilityLevel.ordinal()];
            boolean z = false;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z = true;
                } else {
                    z = (aVar.b() == StabilityLevel.OPTIMAL) | (aVar.b() == StabilityLevel.STABLE);
                }
            } else if (aVar.b() == StabilityLevel.STABLE) {
                z = true;
            }
            if (z) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
