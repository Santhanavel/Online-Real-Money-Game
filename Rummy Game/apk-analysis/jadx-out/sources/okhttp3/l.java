package okhttp3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConnectionPool.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class l {
    private final okhttp3.internal.connection.h a;

    public l(okhttp3.internal.connection.h hVar) {
        kotlin.u.d.l.e(hVar, "delegate");
        this.a = hVar;
    }

    public final okhttp3.internal.connection.h a() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(int i, long j, TimeUnit timeUnit) {
        this(new okhttp3.internal.connection.h(okhttp3.k0.f.e.h, i, j, timeUnit));
        kotlin.u.d.l.e(timeUnit, "timeUnit");
    }

    public l() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
