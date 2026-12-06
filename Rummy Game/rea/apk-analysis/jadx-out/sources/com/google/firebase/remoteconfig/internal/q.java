package com.google.firebase.remoteconfig.internal;

/* JADX INFO: compiled from: FirebaseRemoteConfigInfoImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class q implements com.google.firebase.remoteconfig.p {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4900b;
    private final com.google.firebase.remoteconfig.q c;

    /* JADX INFO: compiled from: FirebaseRemoteConfigInfoImpl.java */
    public static class b {
        private long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4901b;
        private com.google.firebase.remoteconfig.q c;

        public q a() {
            return new q(this.a, this.f4901b, this.c);
        }

        b b(com.google.firebase.remoteconfig.q qVar) {
            this.c = qVar;
            return this;
        }

        b c(int i) {
            this.f4901b = i;
            return this;
        }

        public b d(long j) {
            this.a = j;
            return this;
        }

        private b() {
        }
    }

    static b d() {
        return new b();
    }

    @Override // com.google.firebase.remoteconfig.p
    public int a() {
        return this.f4900b;
    }

    @Override // com.google.firebase.remoteconfig.p
    public long b() {
        return this.a;
    }

    @Override // com.google.firebase.remoteconfig.p
    public com.google.firebase.remoteconfig.q c() {
        return this.c;
    }

    private q(long j, int i, com.google.firebase.remoteconfig.q qVar) {
        this.a = j;
        this.f4900b = i;
        this.c = qVar;
    }
}
