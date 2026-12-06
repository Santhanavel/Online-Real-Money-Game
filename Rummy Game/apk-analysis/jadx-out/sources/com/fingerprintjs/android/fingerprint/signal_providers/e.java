package com.fingerprintjs.android.fingerprint.signal_providers;

import com.fingerprintjs.android.fingerprint.signal_providers.b;
import java.util.Iterator;
import java.util.List;
import kotlin.u.d.l;

/* JADX INFO: compiled from: SignalGroupProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e<T extends b> {
    private final int a;

    public e(int i) {
        this.a = i;
    }

    public static /* synthetic */ String c(e eVar, StabilityLevel stabilityLevel, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fingerprint");
        }
        if ((i & 1) != 0) {
            stabilityLevel = StabilityLevel.OPTIMAL;
        }
        return eVar.b(stabilityLevel);
    }

    protected final String a(List<? extends a<?>> list, StabilityLevel stabilityLevel) {
        l.e(list, "signals");
        l.e(stabilityLevel, "stabilityLevel");
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = c.a(list, stabilityLevel).iterator();
        while (it.hasNext()) {
            sb.append(((a) it.next()).toString());
        }
        String string = sb.toString();
        l.d(string, "sb.toString()");
        return string;
    }

    public abstract String b(StabilityLevel stabilityLevel);

    public final int d() {
        return this.a;
    }
}
