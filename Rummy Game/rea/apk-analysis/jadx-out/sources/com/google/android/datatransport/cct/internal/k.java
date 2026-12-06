package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: LogEvent.java */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class k {

    /* JADX INFO: compiled from: LogEvent.java */
    @AutoValue.Builder
    public static abstract class a {
        public abstract k a();

        public abstract a b(Integer num);

        public abstract a c(long j);

        public abstract a d(long j);

        public abstract a e(NetworkConnectionInfo networkConnectionInfo);

        abstract a f(byte[] bArr);

        abstract a g(String str);

        public abstract a h(long j);
    }

    private static a a() {
        return new f.b();
    }

    public static a i(String str) {
        a aVarA = a();
        aVarA.g(str);
        return aVarA;
    }

    public static a j(byte[] bArr) {
        a aVarA = a();
        aVarA.f(bArr);
        return aVarA;
    }

    public abstract Integer b();

    public abstract long c();

    public abstract long d();

    public abstract NetworkConnectionInfo e();

    public abstract byte[] f();

    public abstract String g();

    public abstract long h();
}
