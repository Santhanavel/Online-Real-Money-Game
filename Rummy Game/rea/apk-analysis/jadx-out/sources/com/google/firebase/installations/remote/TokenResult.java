package com.google.firebase.installations.remote;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class TokenResult {

    public enum ResponseCode {
        OK,
        BAD_CONFIG,
        AUTH_ERROR
    }

    @AutoValue.Builder
    public static abstract class a {
        public abstract TokenResult a();

        public abstract a b(ResponseCode responseCode);

        public abstract a c(String str);

        public abstract a d(long j);
    }

    public static a a() {
        b.C0277b c0277b = new b.C0277b();
        c0277b.d(0L);
        return c0277b;
    }

    public abstract ResponseCode b();

    public abstract String c();

    public abstract long d();
}
