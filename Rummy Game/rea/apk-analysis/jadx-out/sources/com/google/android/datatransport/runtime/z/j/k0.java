package com.google.android.datatransport.runtime.z.j;

import com.google.auto.value.AutoValue;
import com.google.logging.type.LogSeverity;

/* JADX INFO: compiled from: EventStoreConfig.java */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
abstract class k0 {
    static final k0 a;

    /* JADX INFO: compiled from: EventStoreConfig.java */
    @AutoValue.Builder
    static abstract class a {
        a() {
        }

        abstract k0 a();

        abstract a b(int i);

        abstract a c(long j);

        abstract a d(int i);

        abstract a e(int i);

        abstract a f(long j);
    }

    static {
        a aVarA = a();
        aVarA.f(10485760L);
        aVarA.d(LogSeverity.INFO_VALUE);
        aVarA.b(10000);
        aVarA.c(604800000L);
        aVarA.e(81920);
        a = aVarA.a();
    }

    k0() {
    }

    static a a() {
        return new g0.b();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();
}
