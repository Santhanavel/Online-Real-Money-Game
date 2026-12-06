package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_TransportContext.java */
/* JADX INFO: loaded from: classes2.dex */
final class e extends p {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3332b;
    private final Priority c;

    /* JADX INFO: compiled from: AutoValue_TransportContext.java */
    static final class b extends p.a {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f3333b;
        private Priority c;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.p.a
        public p a() {
            String str = "";
            if (this.a == null) {
                str = " backendName";
            }
            if (this.c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new e(this.a, this.f3333b, this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.p.a
        public p.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.p.a
        public p.a c(byte[] bArr) {
            this.f3333b = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.p.a
        public p.a d(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.c = priority;
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.p
    public String b() {
        return this.a;
    }

    @Override // com.google.android.datatransport.runtime.p
    public byte[] c() {
        return this.f3332b;
    }

    @Override // com.google.android.datatransport.runtime.p
    public Priority d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.a.equals(pVar.b())) {
            if (Arrays.equals(this.f3332b, pVar instanceof e ? ((e) pVar).f3332b : pVar.c()) && this.c.equals(pVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3332b)) * 1000003) ^ this.c.hashCode();
    }

    private e(String str, byte[] bArr, Priority priority) {
        this.a = str;
        this.f3332b = bArr;
        this.c = priority;
    }
}
