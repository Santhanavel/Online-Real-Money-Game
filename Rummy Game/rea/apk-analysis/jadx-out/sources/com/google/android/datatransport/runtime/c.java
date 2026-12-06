package com.google.android.datatransport.runtime;

import java.util.Map;

/* JADX INFO: compiled from: AutoValue_EventInternal.java */
/* JADX INFO: loaded from: classes2.dex */
final class c extends j {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f3323b;
    private final i c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3324e;
    private final Map<String, String> f;

    /* JADX INFO: compiled from: AutoValue_EventInternal.java */
    static final class b extends j.a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f3325b;
        private i c;
        private Long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f3326e;
        private Map<String, String> f;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.j.a
        public j d() {
            String str = "";
            if (this.a == null) {
                str = " transportName";
            }
            if (this.c == null) {
                str = str + " encodedPayload";
            }
            if (this.d == null) {
                str = str + " eventMillis";
            }
            if (this.f3326e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new c(this.a, this.f3325b, this.c, this.d.longValue(), this.f3326e.longValue(), this.f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.j.a
        protected Map<String, String> e() {
            Map<String, String> map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.google.android.datatransport.runtime.j.a
        protected j.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f = map;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.j.a
        public j.a g(Integer num) {
            this.f3325b = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.j.a
        public j.a h(i iVar) {
            if (iVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.c = iVar;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.j.a
        public j.a i(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.j.a
        public j.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.j.a
        public j.a k(long j) {
            this.f3326e = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.j
    protected Map<String, String> c() {
        return this.f;
    }

    @Override // com.google.android.datatransport.runtime.j
    public Integer d() {
        return this.f3323b;
    }

    @Override // com.google.android.datatransport.runtime.j
    public i e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.a.equals(jVar.j()) && ((num = this.f3323b) != null ? num.equals(jVar.d()) : jVar.d() == null) && this.c.equals(jVar.e()) && this.d == jVar.f() && this.f3324e == jVar.k() && this.f.equals(jVar.c());
    }

    @Override // com.google.android.datatransport.runtime.j
    public long f() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f3323b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f3324e;
        return ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode();
    }

    @Override // com.google.android.datatransport.runtime.j
    public String j() {
        return this.a;
    }

    @Override // com.google.android.datatransport.runtime.j
    public long k() {
        return this.f3324e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.f3323b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.f3324e + ", autoMetadata=" + this.f + "}";
    }

    private c(String str, Integer num, i iVar, long j, long j2, Map<String, String> map) {
        this.a = str;
        this.f3323b = num;
        this.c = iVar;
        this.d = j;
        this.f3324e = j2;
        this.f = map;
    }
}
