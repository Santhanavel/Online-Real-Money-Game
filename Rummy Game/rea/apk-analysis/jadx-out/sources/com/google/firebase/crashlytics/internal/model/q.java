package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* JADX INFO: loaded from: classes2.dex */
final class q extends CrashlyticsReport.e.d.a.b.AbstractC0257e {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4630b;
    private final a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
    static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4631b;
        private a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> c;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e a() {
            String str = "";
            if (this.a == null) {
                str = " name";
            }
            if (this.f4631b == null) {
                str = str + " importance";
            }
            if (this.c == null) {
                str = str + " frames";
            }
            if (str.isEmpty()) {
                return new q(this.a, this.f4631b.intValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a b(a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> a0Var) {
            if (a0Var == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = a0Var;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a c(int i) {
            this.f4631b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a
        public CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e
    public a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e
    public int c() {
        return this.f4630b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0257e
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0257e)) {
            return false;
        }
        CrashlyticsReport.e.d.a.b.AbstractC0257e abstractC0257e = (CrashlyticsReport.e.d.a.b.AbstractC0257e) obj;
        return this.a.equals(abstractC0257e.d()) && this.f4630b == abstractC0257e.c() && this.c.equals(abstractC0257e.b());
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.f4630b) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.f4630b + ", frames=" + this.c + "}";
    }

    private q(String str, int i, a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> a0Var) {
        this.a = str;
        this.f4630b = i;
        this.c = a0Var;
    }
}
