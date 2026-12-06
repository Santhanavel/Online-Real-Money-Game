package com.google.android.datatransport.cct.internal;

import java.util.List;

/* JADX INFO: compiled from: AutoValue_LogRequest.java */
/* JADX INFO: loaded from: classes2.dex */
final class g extends l {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3299b;
    private final ClientInfo c;
    private final Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3300e;
    private final List<k> f;
    private final QosTier g;

    /* JADX INFO: compiled from: AutoValue_LogRequest.java */
    static final class b extends l.a {
        private Long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f3301b;
        private ClientInfo c;
        private Integer d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3302e;
        private List<k> f;
        private QosTier g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.l.a
        public l a() {
            String str = "";
            if (this.a == null) {
                str = " requestTimeMs";
            }
            if (this.f3301b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.a.longValue(), this.f3301b.longValue(), this.c, this.d, this.f3302e, this.f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.l.a
        public l.a b(ClientInfo clientInfo) {
            this.c = clientInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.l.a
        public l.a c(List<k> list) {
            this.f = list;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.l.a
        l.a d(Integer num) {
            this.d = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.l.a
        l.a e(String str) {
            this.f3302e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.l.a
        public l.a f(QosTier qosTier) {
            this.g = qosTier;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.l.a
        public l.a g(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.l.a
        public l.a h(long j) {
            this.f3301b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.l
    public ClientInfo b() {
        return this.c;
    }

    @Override // com.google.android.datatransport.cct.internal.l
    public List<k> c() {
        return this.f;
    }

    @Override // com.google.android.datatransport.cct.internal.l
    public Integer d() {
        return this.d;
    }

    @Override // com.google.android.datatransport.cct.internal.l
    public String e() {
        return this.f3300e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List<k> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.a == lVar.g() && this.f3299b == lVar.h() && ((clientInfo = this.c) != null ? clientInfo.equals(lVar.b()) : lVar.b() == null) && ((num = this.d) != null ? num.equals(lVar.d()) : lVar.d() == null) && ((str = this.f3300e) != null ? str.equals(lVar.e()) : lVar.e() == null) && ((list = this.f) != null ? list.equals(lVar.c()) : lVar.c() == null)) {
            QosTier qosTier = this.g;
            if (qosTier == null) {
                if (lVar.f() == null) {
                    return true;
                }
            } else if (qosTier.equals(lVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.l
    public QosTier f() {
        return this.g;
    }

    @Override // com.google.android.datatransport.cct.internal.l
    public long g() {
        return this.a;
    }

    @Override // com.google.android.datatransport.cct.internal.l
    public long h() {
        return this.f3299b;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.f3299b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        ClientInfo clientInfo = this.c;
        int iHashCode = (i ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f3300e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<k> list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.f3299b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.f3300e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }

    private g(long j, long j2, ClientInfo clientInfo, Integer num, String str, List<k> list, QosTier qosTier) {
        this.a = j;
        this.f3299b = j2;
        this.c = clientInfo;
        this.d = num;
        this.f3300e = str;
        this.f = list;
        this.g = qosTier;
    }
}
