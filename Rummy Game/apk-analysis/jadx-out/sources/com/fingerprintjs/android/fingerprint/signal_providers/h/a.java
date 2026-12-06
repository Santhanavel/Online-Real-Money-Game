package com.fingerprintjs.android.fingerprint.signal_providers.h;

import com.fingerprintjs.android.fingerprint.info_providers.d0;
import com.fingerprintjs.android.fingerprint.info_providers.s;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.fingerprintjs.android.fingerprint.signal_providers.b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3263b;
    private final long c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, String> f3264e;
    private final List<d0> f;
    private final List<s> g;
    private final String h;
    private final String i;
    private final List<com.fingerprintjs.android.fingerprint.info_providers.c> j;
    private final String k;
    private final String l;
    private final int m;

    /* JADX INFO: renamed from: com.fingerprintjs.android.fingerprint.signal_providers.h.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class C0208a extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        C0208a(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "abiType", "ABI type", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.f();
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class b extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        b(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "batteryFullCapacity", "Battery full capacity", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.g();
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class c extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        c(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "batteryHealth", "Battery health", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.h();
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class d extends com.fingerprintjs.android.fingerprint.signal_providers.a<List<? extends com.fingerprintjs.android.fingerprint.info_providers.c>> {
        d(StabilityLevel stabilityLevel, List<com.fingerprintjs.android.fingerprint.info_providers.c> list) {
            super(2, null, stabilityLevel, "cameras", "Cameras", list);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (com.fingerprintjs.android.fingerprint.info_providers.c cVar : a.this.i()) {
                sb.append(cVar.a());
                sb.append(cVar.c());
                sb.append(cVar.b());
            }
            String string = sb.toString();
            kotlin.u.d.l.d(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class e extends com.fingerprintjs.android.fingerprint.signal_providers.a<Integer> {
        e(StabilityLevel stabilityLevel, int i) {
            super(2, null, stabilityLevel, "coresCount", "Cores count", Integer.valueOf(i));
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return String.valueOf(a.this.j());
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class f extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        f(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "glesVersion", "GLES version", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.k();
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class g extends com.fingerprintjs.android.fingerprint.signal_providers.a<List<? extends s>> {
        g(StabilityLevel stabilityLevel, List<s> list) {
            super(1, null, stabilityLevel, "inputDevices", "Input devices", list);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (s sVar : a()) {
                sb.append(sVar.a());
                sb.append(sVar.b());
            }
            String string = sb.toString();
            kotlin.u.d.l.d(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class h extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        h(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "manufacturerName", "Manufacturer name", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.l();
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class i extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        i(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "modelName", "Model name", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.m();
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class j extends com.fingerprintjs.android.fingerprint.signal_providers.a<Map<String, ? extends String>> {
        j(StabilityLevel stabilityLevel, Map<String, String> map) {
            super(1, null, stabilityLevel, "cpuInfo", "CPU Info", map);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = a.this.n().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                sb.append((String) entry.getKey());
                sb.append((String) entry.getValue());
            }
            String string = sb.toString();
            kotlin.u.d.l.d(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class k extends com.fingerprintjs.android.fingerprint.signal_providers.a<List<? extends d0>> {
        k(StabilityLevel stabilityLevel, List<d0> list) {
            super(1, null, stabilityLevel, "sensors", "Sensors", list);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (d0 d0Var : a.this.o()) {
                sb.append(d0Var.a());
                sb.append(d0Var.b());
            }
            String string = sb.toString();
            kotlin.u.d.l.d(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class l extends com.fingerprintjs.android.fingerprint.signal_providers.a<Long> {
        l(StabilityLevel stabilityLevel, long j) {
            super(1, null, stabilityLevel, "totalInternalStorageSpace", "Total internal storage space", Long.valueOf(j));
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return String.valueOf(a.this.p());
        }
    }

    /* JADX INFO: compiled from: HardwareFingerprintRawData.kt */
    public static final class m extends com.fingerprintjs.android.fingerprint.signal_providers.a<Long> {
        m(StabilityLevel stabilityLevel, long j) {
            super(1, null, stabilityLevel, "totalRAM", "Total RAM", Long.valueOf(j));
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return String.valueOf(a.this.q());
        }
    }

    public a(String str, String str2, long j2, long j3, Map<String, String> map, List<d0> list, List<s> list2, String str3, String str4, List<com.fingerprintjs.android.fingerprint.info_providers.c> list3, String str5, String str6, int i2) {
        kotlin.u.d.l.e(str, "manufacturerName");
        kotlin.u.d.l.e(str2, "modelName");
        kotlin.u.d.l.e(map, "procCpuInfo");
        kotlin.u.d.l.e(list, "sensors");
        kotlin.u.d.l.e(list2, "inputDevices");
        kotlin.u.d.l.e(str3, "batteryHealth");
        kotlin.u.d.l.e(str4, "batteryFullCapacity");
        kotlin.u.d.l.e(list3, "cameraList");
        kotlin.u.d.l.e(str5, "glesVersion");
        kotlin.u.d.l.e(str6, "abiType");
        this.a = str;
        this.f3263b = str2;
        this.c = j2;
        this.d = j3;
        this.f3264e = map;
        this.f = list;
        this.g = list2;
        this.h = str3;
        this.i = str4;
        this.j = list3;
        this.k = str5;
        this.l = str6;
        this.m = i2;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> a() {
        return new C0208a(StabilityLevel.STABLE, this.l);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> b() {
        return new b(StabilityLevel.STABLE, this.i);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> c() {
        return new c(StabilityLevel.OPTIMAL, this.h);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<List<com.fingerprintjs.android.fingerprint.info_providers.c>> d() {
        return new d(StabilityLevel.STABLE, this.j);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<Integer> e() {
        return new e(StabilityLevel.STABLE, this.m);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.u.d.l.a(this.a, aVar.a) && kotlin.u.d.l.a(this.f3263b, aVar.f3263b) && this.c == aVar.c && this.d == aVar.d && kotlin.u.d.l.a(this.f3264e, aVar.f3264e) && kotlin.u.d.l.a(this.f, aVar.f) && kotlin.u.d.l.a(this.g, aVar.g) && kotlin.u.d.l.a(this.h, aVar.h) && kotlin.u.d.l.a(this.i, aVar.i) && kotlin.u.d.l.a(this.j, aVar.j) && kotlin.u.d.l.a(this.k, aVar.k) && kotlin.u.d.l.a(this.l, aVar.l) && this.m == aVar.m;
    }

    public final String f() {
        return this.l;
    }

    public final String g() {
        return this.i;
    }

    public final String h() {
        return this.h;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.a.hashCode() * 31) + this.f3263b.hashCode()) * 31) + defpackage.d.a(this.c)) * 31) + defpackage.d.a(this.d)) * 31) + this.f3264e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m;
    }

    public final List<com.fingerprintjs.android.fingerprint.info_providers.c> i() {
        return this.j;
    }

    public final int j() {
        return this.m;
    }

    public final String k() {
        return this.k;
    }

    public final String l() {
        return this.a;
    }

    public final String m() {
        return this.f3263b;
    }

    public final Map<String, String> n() {
        return this.f3264e;
    }

    public final List<d0> o() {
        return this.f;
    }

    public final long p() {
        return this.d;
    }

    public final long q() {
        return this.c;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> r() {
        return new f(StabilityLevel.STABLE, this.k);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<List<s>> s() {
        return new g(StabilityLevel.STABLE, this.g);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> t() {
        return new h(StabilityLevel.STABLE, this.a);
    }

    public String toString() {
        return "HardwareFingerprintRawData(manufacturerName=" + this.a + ", modelName=" + this.f3263b + ", totalRAM=" + this.c + ", totalInternalStorageSpace=" + this.d + ", procCpuInfo=" + this.f3264e + ", sensors=" + this.f + ", inputDevices=" + this.g + ", batteryHealth=" + this.h + ", batteryFullCapacity=" + this.i + ", cameraList=" + this.j + ", glesVersion=" + this.k + ", abiType=" + this.l + ", coresCount=" + this.m + ')';
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> u() {
        return new i(StabilityLevel.STABLE, this.f3263b);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<Map<String, String>> v() {
        return new j(StabilityLevel.STABLE, this.f3264e);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<List<d0>> w() {
        return new k(StabilityLevel.STABLE, this.f);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<Long> x() {
        return new l(StabilityLevel.STABLE, this.d);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<Long> y() {
        return new m(StabilityLevel.STABLE, this.c);
    }
}
