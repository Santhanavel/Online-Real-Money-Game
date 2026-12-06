package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* JADX INFO: loaded from: classes2.dex */
final class p extends CrashlyticsReport.e.d.a.b.AbstractC0255d {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4628b;
    private final long c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
    static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4629b;
        private Long c;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a
        public CrashlyticsReport.e.d.a.b.AbstractC0255d a() {
            String str = "";
            if (this.a == null) {
                str = " name";
            }
            if (this.f4629b == null) {
                str = str + " code";
            }
            if (this.c == null) {
                str = str + " address";
            }
            if (str.isEmpty()) {
                return new p(this.a, this.f4629b, this.c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a
        public CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a b(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a
        public CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null code");
            }
            this.f4629b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a
        public CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255d
    public long b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255d
    public String c() {
        return this.f4628b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0255d
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0255d)) {
            return false;
        }
        CrashlyticsReport.e.d.a.b.AbstractC0255d abstractC0255d = (CrashlyticsReport.e.d.a.b.AbstractC0255d) obj;
        return this.a.equals(abstractC0255d.d()) && this.f4628b.equals(abstractC0255d.c()) && this.c == abstractC0255d.b();
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.f4628b.hashCode()) * 1000003;
        long j = this.c;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.a + ", code=" + this.f4628b + ", address=" + this.c + "}";
    }

    private p(String str, String str2, long j) {
        this.a = str;
        this.f4628b = str2;
        this.c = j;
    }
}
