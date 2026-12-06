package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* JADX INFO: loaded from: classes2.dex */
final class m extends CrashlyticsReport.e.d.a.b {
    private final a0<CrashlyticsReport.e.d.a.b.AbstractC0257e> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CrashlyticsReport.e.d.a.b.c f4618b;
    private final CrashlyticsReport.a c;
    private final CrashlyticsReport.e.d.a.b.AbstractC0255d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0<CrashlyticsReport.e.d.a.b.AbstractC0251a> f4619e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
    static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0253b {
        private a0<CrashlyticsReport.e.d.a.b.AbstractC0257e> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CrashlyticsReport.e.d.a.b.c f4620b;
        private CrashlyticsReport.a c;
        private CrashlyticsReport.e.d.a.b.AbstractC0255d d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private a0<CrashlyticsReport.e.d.a.b.AbstractC0251a> f4621e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0253b
        public CrashlyticsReport.e.d.a.b a() {
            String str = "";
            if (this.d == null) {
                str = " signal";
            }
            if (this.f4621e == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new m(this.a, this.f4620b, this.c, this.d, this.f4621e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0253b
        public CrashlyticsReport.e.d.a.b.AbstractC0253b b(CrashlyticsReport.a aVar) {
            this.c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0253b
        public CrashlyticsReport.e.d.a.b.AbstractC0253b c(a0<CrashlyticsReport.e.d.a.b.AbstractC0251a> a0Var) {
            if (a0Var == null) {
                throw new NullPointerException("Null binaries");
            }
            this.f4621e = a0Var;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0253b
        public CrashlyticsReport.e.d.a.b.AbstractC0253b d(CrashlyticsReport.e.d.a.b.c cVar) {
            this.f4620b = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0253b
        public CrashlyticsReport.e.d.a.b.AbstractC0253b e(CrashlyticsReport.e.d.a.b.AbstractC0255d abstractC0255d) {
            if (abstractC0255d == null) {
                throw new NullPointerException("Null signal");
            }
            this.d = abstractC0255d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0253b
        public CrashlyticsReport.e.d.a.b.AbstractC0253b f(a0<CrashlyticsReport.e.d.a.b.AbstractC0257e> a0Var) {
            this.a = a0Var;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.a b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public a0<CrashlyticsReport.e.d.a.b.AbstractC0251a> c() {
        return this.f4619e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.e.d.a.b.c d() {
        return this.f4618b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public CrashlyticsReport.e.d.a.b.AbstractC0255d e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a.b)) {
            return false;
        }
        CrashlyticsReport.e.d.a.b bVar = (CrashlyticsReport.e.d.a.b) obj;
        a0<CrashlyticsReport.e.d.a.b.AbstractC0257e> a0Var = this.a;
        if (a0Var != null ? a0Var.equals(bVar.f()) : bVar.f() == null) {
            CrashlyticsReport.e.d.a.b.c cVar = this.f4618b;
            if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                CrashlyticsReport.a aVar = this.c;
                if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                    if (this.d.equals(bVar.e()) && this.f4619e.equals(bVar.c())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    public a0<CrashlyticsReport.e.d.a.b.AbstractC0257e> f() {
        return this.a;
    }

    public int hashCode() {
        a0<CrashlyticsReport.e.d.a.b.AbstractC0257e> a0Var = this.a;
        int iHashCode = ((a0Var == null ? 0 : a0Var.hashCode()) ^ 1000003) * 1000003;
        CrashlyticsReport.e.d.a.b.c cVar = this.f4618b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        CrashlyticsReport.a aVar = this.c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.f4619e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.f4618b + ", appExitInfo=" + this.c + ", signal=" + this.d + ", binaries=" + this.f4619e + "}";
    }

    private m(a0<CrashlyticsReport.e.d.a.b.AbstractC0257e> a0Var, CrashlyticsReport.e.d.a.b.c cVar, CrashlyticsReport.a aVar, CrashlyticsReport.e.d.a.b.AbstractC0255d abstractC0255d, a0<CrashlyticsReport.e.d.a.b.AbstractC0251a> a0Var2) {
        this.a = a0Var;
        this.f4618b = cVar;
        this.c = aVar;
        this.d = abstractC0255d;
        this.f4619e = a0Var2;
    }
}
