package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes2.dex */
final class f2 {
    private static final com.google.android.play.core.internal.g c = new com.google.android.play.core.internal.g("PackageStateCache");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4305b = -1;

    f2(Context context) {
        this.a = context;
    }

    public final synchronized int a() {
        if (this.f4305b == -1) {
            try {
                this.f4305b = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                c.b("The current version of the app could not be retrieved", new Object[0]);
            }
        }
        return this.f4305b;
    }
}
