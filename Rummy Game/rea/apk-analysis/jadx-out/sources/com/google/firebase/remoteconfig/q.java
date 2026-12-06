package com.google.firebase.remoteconfig;

/* JADX INFO: compiled from: FirebaseRemoteConfigSettings.java */
/* JADX INFO: loaded from: classes2.dex */
public class q {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4906b;

    /* JADX INFO: compiled from: FirebaseRemoteConfigSettings.java */
    public static class b {
        private long a = 60;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f4907b = com.google.firebase.remoteconfig.internal.l.j;

        public q c() {
            return new q(this);
        }

        public b d(long j) throws IllegalArgumentException {
            if (j < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j)));
            }
            this.a = j;
            return this;
        }

        public b e(long j) {
            if (j >= 0) {
                this.f4907b = j;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j + " is an invalid argument");
        }
    }

    public long a() {
        return this.a;
    }

    public long b() {
        return this.f4906b;
    }

    private q(b bVar) {
        this.a = bVar.a;
        this.f4906b = bVar.f4907b;
    }
}
