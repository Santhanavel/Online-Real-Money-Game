package f2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes4.dex */
public class d0 {
    public static final d0 d = new a();
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5608b;
    private long c;

    /* JADX INFO: compiled from: Timeout.kt */
    public static final class a extends d0 {
        a() {
        }

        @Override // f2.d0
        public d0 d(long j) {
            return this;
        }

        @Override // f2.d0
        public void f() {
        }

        @Override // f2.d0
        public d0 g(long j, TimeUnit timeUnit) {
            kotlin.u.d.l.e(timeUnit, "unit");
            return this;
        }
    }

    public d0 a() {
        this.a = false;
        return this;
    }

    public d0 b() {
        this.c = 0L;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.f5608b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public d0 d(long j) {
        this.a = true;
        this.f5608b = j;
        return this;
    }

    public boolean e() {
        return this.a;
    }

    public void f() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.a && this.f5608b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public d0 g(long j, TimeUnit timeUnit) {
        kotlin.u.d.l.e(timeUnit, "unit");
        if (j >= 0) {
            this.c = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j).toString());
    }

    public long h() {
        return this.c;
    }
}
