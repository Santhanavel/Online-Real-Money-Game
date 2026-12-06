package com.fingerprintjs.android.fingerprint.i;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.provider.Settings;
import kotlin.u.d.l;
import kotlin.u.d.m;

/* JADX INFO: compiled from: AndroidIdProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final ContentResolver a;

    /* JADX INFO: renamed from: com.fingerprintjs.android.fingerprint.i.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidIdProvider.kt */
    static final class C0205a extends m implements kotlin.u.c.a<String> {
        C0205a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            String string = Settings.Secure.getString(a.this.a, "android_id");
            l.d(string, "getString(\n                contentResolver,\n                Settings.Secure.ANDROID_ID\n            )");
            return string;
        }
    }

    public a(ContentResolver contentResolver) {
        l.e(contentResolver, "contentResolver");
        this.a = contentResolver;
    }

    @SuppressLint({"HardwareIds"})
    public final String b() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new C0205a(), "");
    }
}
