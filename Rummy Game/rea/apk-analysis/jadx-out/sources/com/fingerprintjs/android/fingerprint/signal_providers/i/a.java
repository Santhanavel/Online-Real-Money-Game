package com.fingerprintjs.android.fingerprint.signal_providers.i;

import com.fingerprintjs.android.fingerprint.info_providers.a0;
import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.w;
import kotlin.u.d.l;

/* JADX INFO: compiled from: InstalledAppsRawData.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.fingerprintjs.android.fingerprint.signal_providers.b {
    private final List<a0> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a0> f3266b;

    /* JADX INFO: renamed from: com.fingerprintjs.android.fingerprint.signal_providers.i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InstalledAppsRawData.kt */
    public static final class C0209a extends com.fingerprintjs.android.fingerprint.signal_providers.a<List<? extends a0>> {

        /* JADX INFO: renamed from: com.fingerprintjs.android.fingerprint.signal_providers.i.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        public static final class C0210a<T> implements Comparator<T> {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return kotlin.s.b.a(((a0) t2).a(), ((a0) t3).a());
            }
        }

        C0209a(StabilityLevel stabilityLevel, List<a0> list) {
            super(1, null, stabilityLevel, "installedApps", "Installed Apps", list);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator it = w.X(a.this.b(), new C0210a()).iterator();
            while (it.hasNext()) {
                sb.append(((a0) it.next()).a());
            }
            String string = sb.toString();
            l.d(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: InstalledAppsRawData.kt */
    public static final class b extends com.fingerprintjs.android.fingerprint.signal_providers.a<List<? extends a0>> {

        /* JADX INFO: renamed from: com.fingerprintjs.android.fingerprint.signal_providers.i.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Comparisons.kt */
        public static final class C0211a<T> implements Comparator<T> {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return kotlin.s.b.a(((a0) t2).a(), ((a0) t3).a());
            }
        }

        b(StabilityLevel stabilityLevel, List<a0> list) {
            super(2, null, stabilityLevel, "systemApps", "System Apps", list);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator it = w.X(a.this.c(), new C0211a()).iterator();
            while (it.hasNext()) {
                sb.append(((a0) it.next()).a());
            }
            String string = sb.toString();
            l.d(string, "sb.toString()");
            return string;
        }
    }

    public a(List<a0> list, List<a0> list2) {
        l.e(list, "applicationsNamesList");
        l.e(list2, "systemApplicationsList");
        this.a = list;
        this.f3266b = list2;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<List<a0>> a() {
        return new C0209a(StabilityLevel.UNIQUE, this.a);
    }

    public final List<a0> b() {
        return this.a;
    }

    public final List<a0> c() {
        return this.f3266b;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<List<a0>> d() {
        return new b(StabilityLevel.OPTIMAL, this.f3266b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.a, aVar.a) && l.a(this.f3266b, aVar.f3266b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f3266b.hashCode();
    }

    public String toString() {
        return "InstalledAppsRawData(applicationsNamesList=" + this.a + ", systemApplicationsList=" + this.f3266b + ')';
    }
}
