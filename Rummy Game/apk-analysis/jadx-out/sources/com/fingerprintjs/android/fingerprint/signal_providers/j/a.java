package com.fingerprintjs.android.fingerprint.signal_providers.j;

import com.fingerprintjs.android.fingerprint.info_providers.v;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.k;
import kotlin.u.d.l;

/* JADX INFO: compiled from: OsBuildRawData.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.fingerprintjs.android.fingerprint.signal_providers.b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3268b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<v> f3269e;
    private final String f;
    private final List<k<String, String>> g;

    /* JADX INFO: renamed from: com.fingerprintjs.android.fingerprint.signal_providers.j.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OsBuildRawData.kt */
    public static final class C0212a extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        C0212a(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "androidVersion", "Android version", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.e();
        }
    }

    /* JADX INFO: compiled from: OsBuildRawData.kt */
    public static final class b extends com.fingerprintjs.android.fingerprint.signal_providers.a<List<? extends v>> {
        b(StabilityLevel stabilityLevel, List<v> list) {
            super(2, null, stabilityLevel, "codecsList", "Codecs list", list);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (v vVar : a.this.f()) {
                sb.append(vVar.b());
                Iterator<T> it = vVar.a().iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                }
            }
            String string = sb.toString();
            l.d(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: OsBuildRawData.kt */
    public static final class c extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        c(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "encryptionStatus", "Encryption status", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.g();
        }
    }

    /* JADX INFO: compiled from: OsBuildRawData.kt */
    public static final class d extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        d(StabilityLevel stabilityLevel, String str) {
            super(1, 2, stabilityLevel, "fingerprint", "Fingerprint", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.h();
        }
    }

    /* JADX INFO: compiled from: OsBuildRawData.kt */
    public static final class e extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        e(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "kernelVersion", "Kernel version", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.i();
        }
    }

    /* JADX INFO: compiled from: OsBuildRawData.kt */
    public static final class f extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        f(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, PaymentConstants.SDK_VERSION, "SDK version", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.j();
        }
    }

    /* JADX INFO: compiled from: OsBuildRawData.kt */
    public static final class g extends com.fingerprintjs.android.fingerprint.signal_providers.a<List<? extends k<? extends String, ? extends String>>> {
        g(StabilityLevel stabilityLevel, List<k<String, String>> list) {
            super(2, null, stabilityLevel, "securityProviders", "Security providers", list);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = a.this.k().iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                sb.append((String) kVar.c());
                sb.append((String) kVar.d());
            }
            String string = sb.toString();
            l.d(string, "sb.toString()");
            return string;
        }
    }

    public a(String str, String str2, String str3, String str4, List<v> list, String str5, List<k<String, String>> list2) {
        l.e(str, "fingerprint");
        l.e(str2, "androidVersion");
        l.e(str3, PaymentConstants.SDK_VERSION);
        l.e(str4, "kernelVersion");
        l.e(list, "codecList");
        l.e(str5, "encryptionStatus");
        l.e(list2, "securityProvidersData");
        this.a = str;
        this.f3268b = str2;
        this.c = str3;
        this.d = str4;
        this.f3269e = list;
        this.f = str5;
        this.g = list2;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> a() {
        return new C0212a(StabilityLevel.OPTIMAL, this.f3268b);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<List<v>> b() {
        return new b(StabilityLevel.OPTIMAL, this.f3269e);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> c() {
        return new c(StabilityLevel.OPTIMAL, this.f);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> d() {
        return new d(StabilityLevel.OPTIMAL, this.a);
    }

    public final String e() {
        return this.f3268b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.a, aVar.a) && l.a(this.f3268b, aVar.f3268b) && l.a(this.c, aVar.c) && l.a(this.d, aVar.d) && l.a(this.f3269e, aVar.f3269e) && l.a(this.f, aVar.f) && l.a(this.g, aVar.g);
    }

    public final List<v> f() {
        return this.f3269e;
    }

    public final String g() {
        return this.f;
    }

    public final String h() {
        return this.a;
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.f3268b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f3269e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    public final String i() {
        return this.d;
    }

    public final String j() {
        return this.c;
    }

    public final List<k<String, String>> k() {
        return this.g;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> l() {
        return new e(StabilityLevel.OPTIMAL, this.d);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> m() {
        return new f(StabilityLevel.OPTIMAL, this.c);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<List<k<String, String>>> n() {
        return new g(StabilityLevel.OPTIMAL, this.g);
    }

    public String toString() {
        return "OsBuildRawData(fingerprint=" + this.a + ", androidVersion=" + this.f3268b + ", sdkVersion=" + this.c + ", kernelVersion=" + this.d + ", codecList=" + this.f3269e + ", encryptionStatus=" + this.f + ", securityProvidersData=" + this.g + ')';
    }
}
