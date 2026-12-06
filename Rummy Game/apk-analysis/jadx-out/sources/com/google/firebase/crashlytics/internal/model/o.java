package com.google.firebase.crashlytics.internal.model;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* JADX INFO: loaded from: classes2.dex */
final class o extends CrashlyticsReport.e.d.a.b.c {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4624b;
    private final a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> c;
    private final CrashlyticsReport.e.d.a.b.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4625e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
    static final class b extends CrashlyticsReport.e.d.a.b.c.AbstractC0254a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4626b;
        private a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> c;
        private CrashlyticsReport.e.d.a.b.c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4627e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0254a
        public CrashlyticsReport.e.d.a.b.c a() {
            String str = "";
            if (this.a == null) {
                str = " type";
            }
            if (this.c == null) {
                str = str + " frames";
            }
            if (this.f4627e == null) {
                str = str + " overflowCount";
            }
            if (str.isEmpty()) {
                return new o(this.a, this.f4626b, this.c, this.d, this.f4627e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0254a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0254a b(CrashlyticsReport.e.d.a.b.c cVar) {
            this.d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0254a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0254a c(a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> a0Var) {
            if (a0Var == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = a0Var;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0254a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0254a d(int i) {
            this.f4627e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0254a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0254a e(String str) {
            this.f4626b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c.AbstractC0254a
        public CrashlyticsReport.e.d.a.b.c.AbstractC0254a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public CrashlyticsReport.e.d.a.b.c b() {
        return this.d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> c() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public int d() {
        return this.f4625e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public String e() {
        return this.f4624b;
    }

    public boolean equals(Object obj) {
        String str;
        CrashlyticsReport.e.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrashlyticsReport.e.d.a.b.c)) {
            return false;
        }
        CrashlyticsReport.e.d.a.b.c cVar2 = (CrashlyticsReport.e.d.a.b.c) obj;
        return this.a.equals(cVar2.f()) && ((str = this.f4624b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.c.equals(cVar2.c()) && ((cVar = this.d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.f4625e == cVar2.d();
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.c
    public String f() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.f4624b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        CrashlyticsReport.e.d.a.b.c cVar = this.d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.f4625e;
    }

    public String toString() {
        return "Exception{type=" + this.a + ", reason=" + this.f4624b + ", frames=" + this.c + ", causedBy=" + this.d + ", overflowCount=" + this.f4625e + "}";
    }

    private o(String str, String str2, a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> a0Var, CrashlyticsReport.e.d.a.b.c cVar, int i) {
        this.a = str;
        this.f4624b = str2;
        this.c = a0Var;
        this.d = cVar;
        this.f4625e = i;
    }
}
