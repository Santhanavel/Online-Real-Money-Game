package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* JADX INFO: loaded from: classes2.dex */
final class r extends CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4632b;
    private final String c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4633e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a {
        private Long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4634b;
        private String c;
        private Long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4635e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b a() {
            String str = "";
            if (this.a == null) {
                str = " pc";
            }
            if (this.f4634b == null) {
                str = str + " symbol";
            }
            if (this.d == null) {
                str = str + " offset";
            }
            if (this.f4635e == null) {
                str = str + " importance";
            }
            if (str.isEmpty()) {
                return new r(this.a.longValue(), this.f4634b, this.c, this.d.longValue(), this.f4635e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a b(String str) {
            this.c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a c(int i) {
            this.f4635e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a d(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a e(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.f4634b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b
    public String b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b
    public int c() {
        return this.f4633e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b
    public long d() {
        return this.d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b
    public long e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b)) {
            return false;
        }
        CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b abstractC0259b = (CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b) obj;
        return this.a == abstractC0259b.e() && this.f4632b.equals(abstractC0259b.f()) && ((str = this.c) != null ? str.equals(abstractC0259b.b()) : abstractC0259b.b() == null) && this.d == abstractC0259b.d() && this.f4633e == abstractC0259b.c();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b
    public String f() {
        return this.f4632b;
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f4632b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.d;
        return this.f4633e ^ ((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.a + ", symbol=" + this.f4632b + ", file=" + this.c + ", offset=" + this.d + ", importance=" + this.f4633e + "}";
    }

    private r(long j, String str, String str2, long j2, int i) {
        this.a = j;
        this.f4632b = str;
        this.c = str2;
        this.d = j2;
        this.f4633e = i;
    }
}
