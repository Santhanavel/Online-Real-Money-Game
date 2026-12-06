package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.ContentResolver;
import android.os.Build;
import android.provider.Settings;

/* JADX INFO: compiled from: SettingsInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements g0 {
    private final ContentResolver a;

    /* JADX INFO: compiled from: SettingsInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3246b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f3246b = str;
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String string = Settings.Global.getString(h0.this.a, this.f3246b);
            kotlin.u.d.l.d(string, "getString(contentResolver, key)");
            return string;
        }
    }

    /* JADX INFO: compiled from: SettingsInfoProvider.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3247b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(0);
            this.f3247b = str;
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String string = Settings.Secure.getString(h0.this.a, this.f3247b);
            kotlin.u.d.l.d(string, "getString(contentResolver, key)");
            return string;
        }
    }

    /* JADX INFO: compiled from: SettingsInfoProvider.kt */
    static final class c extends kotlin.u.d.m implements kotlin.u.c.a<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3248b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str) {
            super(0);
            this.f3248b = str;
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String string = Settings.System.getString(h0.this.a, this.f3248b);
            kotlin.u.d.l.d(string, "getString(contentResolver, key)");
            return string;
        }
    }

    public h0(ContentResolver contentResolver) {
        kotlin.u.d.l.e(contentResolver, "contentResolver");
        this.a = contentResolver;
    }

    private final String t(String str) {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new a(str), "");
    }

    private final String u(String str) {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new b(str), "");
    }

    private final String v(String str) {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new c(str), "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String a() {
        return t("adb_enabled");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String b() {
        return v("date_format");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String c() {
        return v("end_button_behavior");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String d() {
        return u("default_input_method");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String e() {
        return u("accessibility_enabled");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String f() {
        return t("transition_animation_scale");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String g() {
        return Build.VERSION.SDK_INT >= 28 ? u("rtt_calling_mode") : "";
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String h() {
        return v("auto_punctuate");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String i() {
        return v("alarm_alert");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String j() {
        return t("http_proxy");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String k() {
        return v("font_scale");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String l() {
        return v("screen_off_timeout");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String m() {
        return v("auto_replace");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String n() {
        return t("window_animation_scale");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String o() {
        return t("development_settings_enabled");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String p() {
        return t("data_roaming");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String q() {
        return u("touch_exploration_enabled");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.g0
    public String r() {
        return v("time_12_24");
    }
}
