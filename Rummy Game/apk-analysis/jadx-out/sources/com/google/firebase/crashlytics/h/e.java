package com.google.firebase.crashlytics.h;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f4477b = null;

    /* JADX INFO: compiled from: DevelopmentPlatformProvider.java */
    private class b {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f4478b;

        private b(e eVar) {
            int iQ = CommonUtils.q(eVar.a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iQ != 0) {
                this.a = "Unity";
                this.f4478b = eVar.a.getResources().getString(iQ);
                f.f().i("Unity Editor version is: " + this.f4478b);
                return;
            }
            if (!eVar.c("flutter_assets/NOTICES.Z")) {
                this.a = null;
                this.f4478b = null;
            } else {
                this.a = "Flutter";
                this.f4478b = null;
                f.f().i("Development platform is: Flutter");
            }
        }
    }

    public e(Context context) {
        this.a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) {
        if (this.a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private b f() {
        if (this.f4477b == null) {
            this.f4477b = new b();
        }
        return this.f4477b;
    }

    public static boolean g(Context context) {
        return CommonUtils.q(context, "com.google.firebase.crashlytics.unity_version", "string") != 0;
    }

    public String d() {
        return f().a;
    }

    public String e() {
        return f().f4478b;
    }
}
