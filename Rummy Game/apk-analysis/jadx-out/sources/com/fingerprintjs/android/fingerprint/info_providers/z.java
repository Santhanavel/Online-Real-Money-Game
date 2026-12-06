package com.fingerprintjs.android.fingerprint.info_providers;

import android.os.Build;

/* JADX INFO: compiled from: OsBuildInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements y {

    /* JADX INFO: compiled from: OsBuildInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String str = Build.VERSION.RELEASE;
            kotlin.u.d.l.d(str, "RELEASE");
            return str;
        }
    }

    /* JADX INFO: compiled from: OsBuildInfoProvider.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        public static final b a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String str = Build.FINGERPRINT;
            kotlin.u.d.l.d(str, "FINGERPRINT");
            return str;
        }
    }

    /* JADX INFO: compiled from: OsBuildInfoProvider.kt */
    static final class c extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        public static final c a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String property = System.getProperty("os.version");
            return property == null ? "" : property;
        }
    }

    /* JADX INFO: compiled from: OsBuildInfoProvider.kt */
    static final class d extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        public static final d a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String str = Build.MANUFACTURER;
            kotlin.u.d.l.d(str, "MANUFACTURER");
            return str;
        }
    }

    /* JADX INFO: compiled from: OsBuildInfoProvider.kt */
    static final class e extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        public static final e a = new e();

        e() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String str = Build.MODEL;
            kotlin.u.d.l.d(str, "MODEL");
            return str;
        }
    }

    /* JADX INFO: compiled from: OsBuildInfoProvider.kt */
    static final class f extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        public static final f a = new f();

        f() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            return String.valueOf(Build.VERSION.SDK_INT);
        }
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.y
    public String a() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(a.a, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.y
    public String b() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(e.a, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.y
    public String c() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(f.a, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.y
    public String d() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(b.a, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.y
    public String e() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(c.a, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.y
    public String f() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(d.a, "");
    }
}
