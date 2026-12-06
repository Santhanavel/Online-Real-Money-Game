package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* JADX INFO: loaded from: classes2.dex */
final class u extends CrashlyticsReport.e.AbstractC0262e {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4640b;
    private final String c;
    private final boolean d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    static final class b extends CrashlyticsReport.e.AbstractC0262e.a {
        private Integer a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4641b;
        private String c;
        private Boolean d;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e.a
        public CrashlyticsReport.e.AbstractC0262e a() {
            String str = "";
            if (this.a == null) {
                str = " platform";
            }
            if (this.f4641b == null) {
                str = str + " version";
            }
            if (this.c == null) {
                str = str + " buildVersion";
            }
            if (this.d == null) {
                str = str + " jailbroken";
            }
            if (str.isEmpty()) {
                return new u(this.a.intValue(), this.f4641b, this.c, this.d.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e.a
        public CrashlyticsReport.e.AbstractC0262e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null buildVersion");
            }
            this.c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e.a
        public CrashlyticsReport.e.AbstractC0262e.a c(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e.a
        public CrashlyticsReport.e.AbstractC0262e.a d(int i) {
            this.a = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e.a
        public CrashlyticsReport.e.AbstractC0262e.a e(String str) {
            if (str == null) {
                throw new NullPointerException("Null version");
            }
            this.f4641b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e
    public String b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e
    public int c() {
        return this.a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e
    public String d() {
        return this.f4640b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.AbstractC0262e
    public boolean e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.AbstractC0262e)) {
            return false;
        }
        CrashlyticsReport.e.AbstractC0262e abstractC0262e = (CrashlyticsReport.e.AbstractC0262e) obj;
        return this.a == abstractC0262e.c() && this.f4640b.equals(abstractC0262e.d()) && this.c.equals(abstractC0262e.b()) && this.d == abstractC0262e.e();
    }

    public int hashCode() {
        return ((((((this.a ^ 1000003) * 1000003) ^ this.f4640b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ (this.d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.a + ", version=" + this.f4640b + ", buildVersion=" + this.c + ", jailbroken=" + this.d + "}";
    }

    private u(int i, String str, String str2, boolean z) {
        this.a = i;
        this.f4640b = str;
        this.c = str2;
        this.d = z;
    }
}
