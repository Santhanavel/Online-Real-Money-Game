package com.google.firebase.dynamiclinks.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: DynamicLinkUTMParams.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bundle f4671b;

    public d(b bVar) {
        this.a = bVar;
        this.f4671b = c(bVar);
    }

    private static void b(String str, String str2, Bundle bundle, Bundle bundle2) {
        String string = bundle.getString(str);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        bundle2.putString(str2, string);
    }

    private static Bundle c(b bVar) {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = new Bundle();
        if (bVar == null || bVar.T() == null || (bundle = bVar.T().getBundle("scionData")) == null || (bundle2 = bundle.getBundle("_cmp")) == null) {
            return bundle3;
        }
        b("medium", "utm_medium", bundle2, bundle3);
        b("source", "utm_source", bundle2, bundle3);
        b("campaign", "utm_campaign", bundle2, bundle3);
        return bundle3;
    }

    public Bundle a() {
        return new Bundle(this.f4671b);
    }
}
