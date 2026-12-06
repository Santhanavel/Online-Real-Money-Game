package com.google.firebase.perf.h;

import android.content.Context;
import com.google.firebase.perf.util.Constants$TraceNames;
import com.google.firebase.perf.v1.SessionVerbosity;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RateLimiter.java */
/* JADX INFO: loaded from: classes2.dex */
final class j {
    private final com.google.firebase.perf.config.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f4834b;
    private final float c;
    private a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f4835e;
    private boolean f;

    /* JADX INFO: compiled from: RateLimiter.java */
    static class a {
        private static final com.google.firebase.perf.g.a k = com.google.firebase.perf.g.a.e();
        private static final long l = TimeUnit.SECONDS.toMicros(1);
        private final com.google.firebase.perf.util.a a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f4836b;
        private com.google.firebase.perf.util.f c;
        private com.google.firebase.perf.util.d d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f4837e;
        private long f;
        private com.google.firebase.perf.util.d g;
        private com.google.firebase.perf.util.d h;
        private long i;
        private long j;

        a(com.google.firebase.perf.util.d dVar, long j, com.google.firebase.perf.util.a aVar, com.google.firebase.perf.config.d dVar2, String str, boolean z) {
            this.a = aVar;
            this.f4837e = j;
            this.d = dVar;
            this.f = j;
            this.c = aVar.a();
            g(dVar2, str, z);
            this.f4836b = z;
        }

        private static long c(com.google.firebase.perf.config.d dVar, String str) {
            return str == "Trace" ? dVar.D() : dVar.p();
        }

        private static long d(com.google.firebase.perf.config.d dVar, String str) {
            return str == "Trace" ? dVar.s() : dVar.s();
        }

        private static long e(com.google.firebase.perf.config.d dVar, String str) {
            return str == "Trace" ? dVar.E() : dVar.q();
        }

        private static long f(com.google.firebase.perf.config.d dVar, String str) {
            return str == "Trace" ? dVar.s() : dVar.s();
        }

        private void g(com.google.firebase.perf.config.d dVar, String str, boolean z) {
            long jF = f(dVar, str);
            long jE = e(dVar, str);
            com.google.firebase.perf.util.d dVar2 = new com.google.firebase.perf.util.d(jE, jF, TimeUnit.SECONDS);
            this.g = dVar2;
            this.i = jE;
            if (z) {
                k.b("Foreground %s logging rate:%f, burst capacity:%d", str, dVar2, Long.valueOf(jE));
            }
            long jD = d(dVar, str);
            long jC = c(dVar, str);
            com.google.firebase.perf.util.d dVar3 = new com.google.firebase.perf.util.d(jC, jD, TimeUnit.SECONDS);
            this.h = dVar3;
            this.j = jC;
            if (z) {
                k.b("Background %s logging rate:%f, capacity:%d", str, dVar3, Long.valueOf(jC));
            }
        }

        synchronized void a(boolean z) {
            try {
                this.d = z ? this.g : this.h;
                this.f4837e = z ? this.i : this.j;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean b(com.google.firebase.perf.v1.g gVar) {
            long jMax = Math.max(0L, (long) ((this.c.c(this.a.a()) * this.d.a()) / l));
            this.f = Math.min(this.f + jMax, this.f4837e);
            if (jMax > 0) {
                this.c = new com.google.firebase.perf.util.f(this.c.d() + ((long) ((jMax * l) / this.d.a())));
            }
            if (this.f > 0) {
                this.f--;
                return true;
            }
            if (this.f4836b) {
                k.j("Exceeded log rate limit, dropping the log.");
            }
            return false;
        }
    }

    public j(Context context, com.google.firebase.perf.util.d dVar, long j) {
        this(dVar, j, new com.google.firebase.perf.util.a(), b(), b(), com.google.firebase.perf.config.d.g());
        this.f = com.google.firebase.perf.util.i.b(context);
    }

    static float b() {
        return new Random().nextFloat();
    }

    private boolean c(List<com.google.firebase.perf.v1.i> list) {
        return list.size() > 0 && list.get(0).V() > 0 && list.get(0).U(0) == SessionVerbosity.GAUGES_AND_SYSTEM_EVENTS;
    }

    private boolean d() {
        return this.c < this.a.f();
    }

    private boolean e() {
        return this.f4834b < this.a.r();
    }

    private boolean f() {
        return this.f4834b < this.a.F();
    }

    void a(boolean z) {
        this.d.a(z);
        this.f4835e.a(z);
    }

    boolean g(com.google.firebase.perf.v1.g gVar) {
        if (!j(gVar)) {
            return false;
        }
        if (gVar.h()) {
            return !this.f4835e.b(gVar);
        }
        if (gVar.e()) {
            return !this.d.b(gVar);
        }
        return true;
    }

    boolean h(com.google.firebase.perf.v1.g gVar) {
        if (gVar.e() && !f() && !c(gVar.f().q0())) {
            return false;
        }
        if (!i(gVar) || d() || c(gVar.f().q0())) {
            return !gVar.h() || e() || c(gVar.i().l0());
        }
        return false;
    }

    protected boolean i(com.google.firebase.perf.v1.g gVar) {
        return gVar.e() && gVar.f().p0().startsWith("_st_") && gVar.f().d0("Hosting_activity");
    }

    boolean j(com.google.firebase.perf.v1.g gVar) {
        return (!gVar.e() || (!(gVar.f().p0().equals(Constants$TraceNames.FOREGROUND_TRACE_NAME.toString()) || gVar.f().p0().equals(Constants$TraceNames.BACKGROUND_TRACE_NAME.toString())) || gVar.f().g0() <= 0)) && !gVar.a();
    }

    j(com.google.firebase.perf.util.d dVar, long j, com.google.firebase.perf.util.a aVar, float f, float f3, com.google.firebase.perf.config.d dVar2) {
        this.d = null;
        this.f4835e = null;
        boolean z = false;
        this.f = false;
        com.google.firebase.perf.util.i.a(0.0f <= f && f < 1.0f, "Sampling bucket ID should be in range [0.0f, 1.0f).");
        if (0.0f <= f3 && f3 < 1.0f) {
            z = true;
        }
        com.google.firebase.perf.util.i.a(z, "Fragment sampling bucket ID should be in range [0.0f, 1.0f).");
        this.f4834b = f;
        this.c = f3;
        this.a = dVar2;
        this.d = new a(dVar, j, aVar, dVar2, "Trace", this.f);
        this.f4835e = new a(dVar, j, aVar, dVar2, "Network", this.f);
    }
}
