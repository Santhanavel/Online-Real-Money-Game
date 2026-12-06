package com.google.firebase.perf.util;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Rate.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f4874b;
    private TimeUnit c;

    /* JADX INFO: compiled from: Rate.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            a = iArr;
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d(long j, long j2, TimeUnit timeUnit) {
        this.a = j;
        this.f4874b = j2;
        this.c = timeUnit;
    }

    public double a() {
        int i = a.a[this.c.ordinal()];
        if (i == 1) {
            return (this.a / this.f4874b) * TimeUnit.SECONDS.toNanos(1L);
        }
        if (i != 2) {
            return i != 3 ? this.a / this.c.toSeconds(this.f4874b) : (this.a / this.f4874b) * TimeUnit.SECONDS.toMillis(1L);
        }
        return (this.a / this.f4874b) * TimeUnit.SECONDS.toMicros(1L);
    }
}
