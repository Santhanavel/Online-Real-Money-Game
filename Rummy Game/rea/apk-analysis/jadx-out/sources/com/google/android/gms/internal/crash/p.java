package com.google.android.gms.internal.crash;

import android.content.Context;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class p {
    public static final p1.c.a.c.a.a<Boolean> a = p1.c.a.c.a.a.a(0, "crash:enabled", Boolean.TRUE);

    static {
        p1.c.a.c.a.a.d(0, "crash:gateway_url", "https://mobilecrashreporting.googleapis.com/v1/crashes:batchCreate?key=");
        p1.c.a.c.a.a.b(0, "crash:log_buffer_capacity", 100);
        p1.c.a.c.a.a.b(0, "crash:log_buffer_max_total_size", 32768);
        p1.c.a.c.a.a.b(0, "crash:crash_backlog_capacity", 5);
        p1.c.a.c.a.a.c(0, "crash:crash_backlog_max_age", 604800000L);
        p1.c.a.c.a.a.c(0, "crash:starting_backoff", TimeUnit.SECONDS.toMillis(1L));
        p1.c.a.c.a.a.c(0, "crash:backoff_limit", TimeUnit.MINUTES.toMillis(60L));
        p1.c.a.c.a.a.b(0, "crash:retry_num_attempts", 12);
        p1.c.a.c.a.a.b(0, "crash:batch_size", 5);
        p1.c.a.c.a.a.c(0, "crash:batch_throttle", TimeUnit.MINUTES.toMillis(5L));
        p1.c.a.c.a.a.b(0, "crash:frame_depth", 60);
        p1.c.a.c.a.a.b(0, "crash:receiver_delay", 100);
        p1.c.a.c.a.a.b(0, "crash:thread_idle_timeout", 10);
    }

    public static final void a(Context context) {
        p1.c.a.c.a.c.a();
        p1.c.a.c.a.b.a(context);
    }
}
