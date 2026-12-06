package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.media.RingtoneManager;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: DevicePersonalizationInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements j {
    private final RingtoneManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f3249b;
    private final Configuration c;

    /* JADX INFO: compiled from: DevicePersonalizationInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<String[]> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String[] c() {
            String[] locales = k.this.f3249b.getLocales();
            kotlin.u.d.l.d(locales, "assetManager.locales");
            return locales;
        }
    }

    /* JADX INFO: compiled from: DevicePersonalizationInfoProvider.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        b() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String country = k.this.c.locale.getCountry();
            kotlin.u.d.l.d(country, "configuration.locale.country");
            return country;
        }
    }

    /* JADX INFO: compiled from: DevicePersonalizationInfoProvider.kt */
    static final class c extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        c() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String string = k.this.a.getRingtoneUri(0).toString();
            kotlin.u.d.l.d(string, "ringtoneManager.getRingtoneUri(0).toString()");
            return string;
        }
    }

    /* JADX INFO: compiled from: DevicePersonalizationInfoProvider.kt */
    static final class d extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        public static final d a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String displayName = TimeZone.getDefault().getDisplayName();
            kotlin.u.d.l.d(displayName, "getDefault().displayName");
            return displayName;
        }
    }

    public k(RingtoneManager ringtoneManager, AssetManager assetManager, Configuration configuration) {
        kotlin.u.d.l.e(ringtoneManager, "ringtoneManager");
        kotlin.u.d.l.e(assetManager, "assetManager");
        kotlin.u.d.l.e(configuration, "configuration");
        this.a = ringtoneManager;
        this.f3249b = assetManager;
        this.c = configuration;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.j
    public String a() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(d.a, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.j
    public String b() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new c(), "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.j
    public String[] c() {
        return (String[]) com.fingerprintjs.android.fingerprint.j.a.a(new a(), new String[0]);
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.j
    public String d() {
        String language = Locale.getDefault().getLanguage();
        kotlin.u.d.l.d(language, "getDefault().language");
        return language;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.j
    public String e() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new b(), "");
    }
}
