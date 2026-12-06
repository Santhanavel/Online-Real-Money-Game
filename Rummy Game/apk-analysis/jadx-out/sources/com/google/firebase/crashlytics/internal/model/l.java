package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* JADX INFO: loaded from: classes2.dex */
final class l extends CrashlyticsReport.e.d.a {
    private final CrashlyticsReport.e.d.a.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0<CrashlyticsReport.c> f4614b;
    private final a0<CrashlyticsReport.c> c;
    private final Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4615e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    static final class b extends CrashlyticsReport.e.d.a.AbstractC0250a {
        private CrashlyticsReport.e.d.a.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a0<CrashlyticsReport.c> f4616b;
        private a0<CrashlyticsReport.c> c;
        private Boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4617e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0250a
        public CrashlyticsReport.e.d.a a() {
            String str = "";
            if (this.a == null) {
                str = " execution";
            }
            if (this.f4617e == null) {
                str = str + " uiOrientation";
            }
            if (str.isEmpty()) {
                return new l(this.a, this.f4616b, this.c, this.d, this.f4617e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0250a
        public CrashlyticsReport.e.d.a.AbstractC0250a b(Boolean bool) {
            this.d = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0250a
        public CrashlyticsReport.e.d.a.AbstractC0250a c(a0<CrashlyticsReport.c> a0Var) {
            this.f4616b = a0Var;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0250a
        public CrashlyticsReport.e.d.a.AbstractC0250a d(CrashlyticsReport.e.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.a = bVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0250a
        public CrashlyticsReport.e.d.a.AbstractC0250a e(a0<CrashlyticsReport.c> a0Var) {
            this.c = a0Var;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.AbstractC0250a
        public CrashlyticsReport.e.d.a.AbstractC0250a f(int i) {
            this.f4617e = Integer.valueOf(i);
            return this;
        }

        b() {
        }

        private b(CrashlyticsReport.e.d.a aVar) {
            this.a = aVar.d();
            this.f4616b = aVar.c();
            this.c = aVar.e();
            this.d = aVar.b();
            this.f4617e = Integer.valueOf(aVar.f());
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public Boolean b() {
        return this.d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public a0<CrashlyticsReport.c> c() {
        return this.f4614b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public CrashlyticsReport.e.d.a.b d() {
        return this.a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public a0<CrashlyticsReport.c> e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        a0<CrashlyticsReport.c> a0Var;
        a0<CrashlyticsReport.c> a0Var2;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a)) {
            return false;
        }
        CrashlyticsReport.e.d.a aVar = (CrashlyticsReport.e.d.a) obj;
        return this.a.equals(aVar.d()) && ((a0Var = this.f4614b) != null ? a0Var.equals(aVar.c()) : aVar.c() == null) && ((a0Var2 = this.c) != null ? a0Var2.equals(aVar.e()) : aVar.e() == null) && ((bool = this.d) != null ? bool.equals(aVar.b()) : aVar.b() == null) && this.f4615e == aVar.f();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public int f() {
        return this.f4615e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a
    public CrashlyticsReport.e.d.a.AbstractC0250a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        a0<CrashlyticsReport.c> a0Var = this.f4614b;
        int iHashCode2 = (iHashCode ^ (a0Var == null ? 0 : a0Var.hashCode())) * 1000003;
        a0<CrashlyticsReport.c> a0Var2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (a0Var2 == null ? 0 : a0Var2.hashCode())) * 1000003;
        Boolean bool = this.d;
        return ((iHashCode3 ^ (bool != null ? bool.hashCode() : 0)) * 1000003) ^ this.f4615e;
    }

    public String toString() {
        return "Application{execution=" + this.a + ", customAttributes=" + this.f4614b + ", internalKeys=" + this.c + ", background=" + this.d + ", uiOrientation=" + this.f4615e + "}";
    }

    private l(CrashlyticsReport.e.d.a.b bVar, a0<CrashlyticsReport.c> a0Var, a0<CrashlyticsReport.c> a0Var2, Boolean bool, int i) {
        this.a = bVar;
        this.f4614b = a0Var;
        this.c = a0Var2;
        this.d = bool;
        this.f4615e = i;
    }
}
