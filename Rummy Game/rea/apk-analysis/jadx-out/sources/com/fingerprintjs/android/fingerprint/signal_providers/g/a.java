package com.fingerprintjs.android.fingerprint.signal_providers.g;

import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DeviceStateRawData.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.fingerprintjs.android.fingerprint.signal_providers.b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3258b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3259e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final String q;
    private final String r;
    private final boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f3260t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f3261u;
    private final List<String> v;
    private final String w;
    private final String x;
    private final String y;

    /* JADX INFO: renamed from: com.fingerprintjs.android.fingerprint.signal_providers.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class C0207a extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        C0207a(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "accessibilityEnabled", "Accessibility services enabled", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.m();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class b extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        b(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "adbEnabled", "ADB enabled", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.n();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class c extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        c(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "alarmAlertPath", "Alarm alert path", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.o();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class d extends com.fingerprintjs.android.fingerprint.signal_providers.a<List<? extends String>> {
        d(StabilityLevel stabilityLevel, List<String> list) {
            super(1, null, stabilityLevel, "availableLocales", "Available locales", list);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = a.this.p().iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            String string = sb.toString();
            kotlin.u.d.l.d(string, "sb.toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class e extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        e(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "dataRoamingEnabled", "Data roaming enabled", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.q();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class f extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        f(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "dateFormat", "Date format", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.r();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class g extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        g(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "defaultInputMethod", "Default input method", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.s();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class h extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        h(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "defaultLanguage", "Default language", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.t();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class i extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        i(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "developmentSettingsEnabled", "Development settings enabled", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.u();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class j extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        j(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "endButtonBehaviour", "End button behaviour", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.v();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class k extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        k(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "fingerprintSensorStatus", "Fingerprint sensor status", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.w();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class l extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        l(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "fontScaleKey", "Font scale", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.x();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class m extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        m(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "httpProxy", "HTTP-proxy", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.y();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class n extends com.fingerprintjs.android.fingerprint.signal_providers.a<Boolean> {
        n(StabilityLevel stabilityLevel, boolean z) {
            super(1, null, stabilityLevel, "isPinSecurityEnabled", "Is PIN security enabled", Boolean.valueOf(z));
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return String.valueOf(a.this.M());
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class o extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        o(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "regionCountry", "Region country", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.z();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class p extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        p(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "ringtoneSource", "Ringtone source", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.A();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class q extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        q(StabilityLevel stabilityLevel, String str) {
            super(1, 2, stabilityLevel, "rttCallingMode", "RTT Calling mode", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.B();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class r extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        r(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "screenOffTimeout", "Screen off timeout", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.C();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class s extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        s(StabilityLevel stabilityLevel, String str) {
            super(1, 2, stabilityLevel, "textAutoPunctuate", "Text auto punctuate", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.D();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class t extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        t(StabilityLevel stabilityLevel, String str) {
            super(1, 2, stabilityLevel, "textAutoReplaceEnable", "Text autoreplace enable", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.E();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class u extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        u(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "time12Or24", "Time 12 or 24", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.F();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class v extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        v(StabilityLevel stabilityLevel, String str) {
            super(2, null, stabilityLevel, "timezone", "Timezone", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.G();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class w extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        w(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "touchExplorationEnabled", "Touch exploration enabled", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.H();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class x extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        x(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "transitionAnimationScale", "Transition animation scale", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.I();
        }
    }

    /* JADX INFO: compiled from: DeviceStateRawData.kt */
    public static final class y extends com.fingerprintjs.android.fingerprint.signal_providers.a<String> {
        y(StabilityLevel stabilityLevel, String str) {
            super(1, null, stabilityLevel, "windowAnimationScale", "Window animation scale", str);
        }

        @Override // com.fingerprintjs.android.fingerprint.signal_providers.a
        public String toString() {
            return a.this.J();
        }
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, boolean z, String str19, String str20, List<String> list, String str21, String str22, String str23) {
        kotlin.u.d.l.e(str, "adbEnabled");
        kotlin.u.d.l.e(str2, "developmentSettingsEnabled");
        kotlin.u.d.l.e(str3, "httpProxy");
        kotlin.u.d.l.e(str4, "transitionAnimationScale");
        kotlin.u.d.l.e(str5, "windowAnimationScale");
        kotlin.u.d.l.e(str6, "dataRoamingEnabled");
        kotlin.u.d.l.e(str7, "accessibilityEnabled");
        kotlin.u.d.l.e(str8, "defaultInputMethod");
        kotlin.u.d.l.e(str9, "rttCallingMode");
        kotlin.u.d.l.e(str10, "touchExplorationEnabled");
        kotlin.u.d.l.e(str11, "alarmAlertPath");
        kotlin.u.d.l.e(str12, "dateFormat");
        kotlin.u.d.l.e(str13, "endButtonBehaviour");
        kotlin.u.d.l.e(str14, "fontScale");
        kotlin.u.d.l.e(str15, "screenOffTimeout");
        kotlin.u.d.l.e(str16, "textAutoReplaceEnable");
        kotlin.u.d.l.e(str17, "textAutoPunctuate");
        kotlin.u.d.l.e(str18, "time12Or24");
        kotlin.u.d.l.e(str19, "fingerprintSensorStatus");
        kotlin.u.d.l.e(str20, "ringtoneSource");
        kotlin.u.d.l.e(list, "availableLocales");
        kotlin.u.d.l.e(str21, "regionCountry");
        kotlin.u.d.l.e(str22, "defaultLanguage");
        kotlin.u.d.l.e(str23, "timezone");
        this.a = str;
        this.f3258b = str2;
        this.c = str3;
        this.d = str4;
        this.f3259e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
        this.o = str15;
        this.p = str16;
        this.q = str17;
        this.r = str18;
        this.s = z;
        this.f3260t = str19;
        this.f3261u = str20;
        this.v = list;
        this.w = str21;
        this.x = str22;
        this.y = str23;
    }

    public final String A() {
        return this.f3261u;
    }

    public final String B() {
        return this.i;
    }

    public final String C() {
        return this.o;
    }

    public final String D() {
        return this.q;
    }

    public final String E() {
        return this.p;
    }

    public final String F() {
        return this.r;
    }

    public final String G() {
        return this.y;
    }

    public final String H() {
        return this.j;
    }

    public final String I() {
        return this.d;
    }

    public final String J() {
        return this.f3259e;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> K() {
        return new m(StabilityLevel.UNIQUE, this.c);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<Boolean> L() {
        return new n(StabilityLevel.OPTIMAL, this.s);
    }

    public final boolean M() {
        return this.s;
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> N() {
        return new o(StabilityLevel.OPTIMAL, this.w);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> O() {
        return new p(StabilityLevel.OPTIMAL, this.f3261u);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> P() {
        return new q(StabilityLevel.OPTIMAL, this.i);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> Q() {
        return new r(StabilityLevel.OPTIMAL, this.o);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> R() {
        return new s(StabilityLevel.OPTIMAL, this.q);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> S() {
        return new t(StabilityLevel.OPTIMAL, this.p);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> T() {
        return new u(StabilityLevel.OPTIMAL, this.r);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> U() {
        return new v(StabilityLevel.OPTIMAL, this.y);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> V() {
        return new w(StabilityLevel.OPTIMAL, this.j);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> W() {
        return new x(StabilityLevel.OPTIMAL, this.d);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> X() {
        return new y(StabilityLevel.OPTIMAL, this.f3259e);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> a() {
        return new C0207a(StabilityLevel.OPTIMAL, this.g);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> b() {
        return new b(StabilityLevel.OPTIMAL, this.a);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> c() {
        return new c(StabilityLevel.OPTIMAL, this.k);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<List<String>> d() {
        return new d(StabilityLevel.OPTIMAL, this.v);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> e() {
        return new e(StabilityLevel.UNIQUE, this.f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.u.d.l.a(this.a, aVar.a) && kotlin.u.d.l.a(this.f3258b, aVar.f3258b) && kotlin.u.d.l.a(this.c, aVar.c) && kotlin.u.d.l.a(this.d, aVar.d) && kotlin.u.d.l.a(this.f3259e, aVar.f3259e) && kotlin.u.d.l.a(this.f, aVar.f) && kotlin.u.d.l.a(this.g, aVar.g) && kotlin.u.d.l.a(this.h, aVar.h) && kotlin.u.d.l.a(this.i, aVar.i) && kotlin.u.d.l.a(this.j, aVar.j) && kotlin.u.d.l.a(this.k, aVar.k) && kotlin.u.d.l.a(this.l, aVar.l) && kotlin.u.d.l.a(this.m, aVar.m) && kotlin.u.d.l.a(this.n, aVar.n) && kotlin.u.d.l.a(this.o, aVar.o) && kotlin.u.d.l.a(this.p, aVar.p) && kotlin.u.d.l.a(this.q, aVar.q) && kotlin.u.d.l.a(this.r, aVar.r) && this.s == aVar.s && kotlin.u.d.l.a(this.f3260t, aVar.f3260t) && kotlin.u.d.l.a(this.f3261u, aVar.f3261u) && kotlin.u.d.l.a(this.v, aVar.v) && kotlin.u.d.l.a(this.w, aVar.w) && kotlin.u.d.l.a(this.x, aVar.x) && kotlin.u.d.l.a(this.y, aVar.y);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> f() {
        return new f(StabilityLevel.OPTIMAL, this.l);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> g() {
        return new g(StabilityLevel.OPTIMAL, this.h);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> h() {
        return new h(StabilityLevel.OPTIMAL, this.x);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [int] */
    /* JADX WARN: Type inference failed for: r1v35, types: [int] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((this.a.hashCode() * 31) + this.f3258b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f3259e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o.hashCode()) * 31) + this.p.hashCode()) * 31) + this.q.hashCode()) * 31) + this.r.hashCode()) * 31;
        boolean z = this.s;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((((((((((((iHashCode + r1) * 31) + this.f3260t.hashCode()) * 31) + this.f3261u.hashCode()) * 31) + this.v.hashCode()) * 31) + this.w.hashCode()) * 31) + this.x.hashCode()) * 31) + this.y.hashCode();
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> i() {
        return new i(StabilityLevel.OPTIMAL, this.f3258b);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> j() {
        return new j(StabilityLevel.OPTIMAL, this.m);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> k() {
        return new k(StabilityLevel.OPTIMAL, this.f3260t);
    }

    public final com.fingerprintjs.android.fingerprint.signal_providers.a<String> l() {
        return new l(StabilityLevel.OPTIMAL, this.n);
    }

    public final String m() {
        return this.g;
    }

    public final String n() {
        return this.a;
    }

    public final String o() {
        return this.k;
    }

    public final List<String> p() {
        return this.v;
    }

    public final String q() {
        return this.f;
    }

    public final String r() {
        return this.l;
    }

    public final String s() {
        return this.h;
    }

    public final String t() {
        return this.x;
    }

    public String toString() {
        return "DeviceStateRawData(adbEnabled=" + this.a + ", developmentSettingsEnabled=" + this.f3258b + ", httpProxy=" + this.c + ", transitionAnimationScale=" + this.d + ", windowAnimationScale=" + this.f3259e + ", dataRoamingEnabled=" + this.f + ", accessibilityEnabled=" + this.g + ", defaultInputMethod=" + this.h + ", rttCallingMode=" + this.i + ", touchExplorationEnabled=" + this.j + ", alarmAlertPath=" + this.k + ", dateFormat=" + this.l + ", endButtonBehaviour=" + this.m + ", fontScale=" + this.n + ", screenOffTimeout=" + this.o + ", textAutoReplaceEnable=" + this.p + ", textAutoPunctuate=" + this.q + ", time12Or24=" + this.r + ", isPinSecurityEnabled=" + this.s + ", fingerprintSensorStatus=" + this.f3260t + ", ringtoneSource=" + this.f3261u + ", availableLocales=" + this.v + ", regionCountry=" + this.w + ", defaultLanguage=" + this.x + ", timezone=" + this.y + ')';
    }

    public final String u() {
        return this.f3258b;
    }

    public final String v() {
        return this.m;
    }

    public final String w() {
        return this.f3260t;
    }

    public final String x() {
        return this.n;
    }

    public final String y() {
        return this.c;
    }

    public final String z() {
        return this.w;
    }
}
