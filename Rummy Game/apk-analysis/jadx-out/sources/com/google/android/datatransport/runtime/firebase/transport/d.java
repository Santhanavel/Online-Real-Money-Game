package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: compiled from: StorageMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3342b;

    /* JADX INFO: compiled from: StorageMetrics.java */
    public static final class a {
        private long a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3343b = 0;

        a() {
        }

        public d a() {
            return new d(this.a, this.f3343b);
        }

        public a b(long j) {
            this.a = j;
            return this;
        }

        public a c(long j) {
            this.f3343b = j;
            return this;
        }
    }

    static {
        new a().a();
    }

    d(long j, long j2) {
        this.a = j;
        this.f3342b = j2;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long a() {
        return this.a;
    }

    @Protobuf(tag = 2)
    public long b() {
        return this.f3342b;
    }
}
