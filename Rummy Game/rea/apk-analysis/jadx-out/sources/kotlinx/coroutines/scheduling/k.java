package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.f0;
import kotlinx.coroutines.internal.h0;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public static final long a = h0.e("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6046b = h0.d("kotlinx.coroutines.scheduler.core.pool.size", kotlin.x.i.b(f0.a(), 2), 1, 0, 8, null);
    public static final int c = h0.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
    public static final long d = TimeUnit.SECONDS.toNanos(h0.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static f f6047e = d.a;
    public static final h f = new i(0);
    public static final h g = new i(1);
}
