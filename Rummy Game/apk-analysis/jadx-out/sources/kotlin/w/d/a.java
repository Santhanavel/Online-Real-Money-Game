package kotlin.w.d;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.u.d.l;

/* JADX INFO: compiled from: PlatformThreadLocalRandom.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends kotlin.w.a {
    @Override // kotlin.w.a
    public Random d() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        l.d(threadLocalRandomCurrent, "current()");
        return threadLocalRandomCurrent;
    }
}
