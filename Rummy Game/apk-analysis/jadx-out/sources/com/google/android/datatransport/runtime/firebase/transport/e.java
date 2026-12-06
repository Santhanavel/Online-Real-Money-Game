package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: compiled from: TimeWindow.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3344b;

    /* JADX INFO: compiled from: TimeWindow.java */
    public static final class a {
        private long a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3345b = 0;

        a() {
        }

        public e a() {
            return new e(this.a, this.f3345b);
        }

        public a b(long j) {
            this.f3345b = j;
            return this;
        }

        public a c(long j) {
            this.a = j;
            return this;
        }
    }

    static {
        new a().a();
    }

    e(long j, long j2) {
        this.a = j;
        this.f3344b = j2;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 2)
    public long a() {
        return this.f3344b;
    }

    @Protobuf(tag = 1)
    public long b() {
        return this.a;
    }
}
