package com.amazon.apay.hardened.external.model;

import android.app.PendingIntent;
import android.content.Context;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.UUID;
import u1.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final UUID a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2148b;
    public final Context c;
    public final PendingIntent d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PendingIntent f2149e;
    public final androidx.browser.customtabs.a f;

    public a(Context context, String str, PendingIntent pendingIntent, PendingIntent pendingIntent2, androidx.browser.customtabs.a aVar) {
        c.f(context);
        c.h(str, PaymentConstants.CLIENT_ID_CAMEL);
        this.a = UUID.randomUUID();
        this.c = context;
        this.f2148b = str;
        this.d = pendingIntent;
        this.f2149e = pendingIntent2;
        this.f = aVar;
    }

    public static a a(Context context, String str, PendingIntent pendingIntent, PendingIntent pendingIntent2, androidx.browser.customtabs.a aVar) {
        return new a(context, str, pendingIntent, pendingIntent2, aVar);
    }

    public static a b(Context context, String str, PendingIntent pendingIntent, PendingIntent pendingIntent2, androidx.browser.customtabs.a aVar) {
        return a(context, str, pendingIntent, pendingIntent2, aVar);
    }

    public static a c(Context context, String str, androidx.browser.customtabs.a aVar) {
        return a(context, str, null, null, aVar);
    }

    public PendingIntent d() {
        return this.f2149e;
    }

    public String e() {
        return this.f2148b;
    }

    public PendingIntent f() {
        return this.d;
    }

    public Context g() {
        return this.c;
    }

    public androidx.browser.customtabs.a h() {
        return this.f;
    }

    public String i() {
        return this.a.toString();
    }
}
