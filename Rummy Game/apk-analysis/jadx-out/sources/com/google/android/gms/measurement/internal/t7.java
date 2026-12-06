package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.google.android.gms.internal.measurement.jc;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t7 implements Runnable {
    final /* synthetic */ boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Uri f4010b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ v7 f4011e;

    t7(v7 v7Var, boolean z, Uri uri, String str, String str2) {
        this.f4011e = v7Var;
        this.a = z;
        this.f4010b = uri;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleT0;
        String str;
        v7 v7Var = this.f4011e;
        boolean z = this.a;
        Uri uri = this.f4010b;
        String str2 = this.c;
        String str3 = this.d;
        v7Var.a.h();
        try {
            cb cbVarN = v7Var.a.a.N();
            jc.b();
            boolean zB = v7Var.a.a.z().B(null, r3.t0);
            jc.b();
            boolean zB2 = v7Var.a.a.z().B(null, r3.u0);
            if (TextUtils.isEmpty(str3)) {
                bundleT0 = null;
            } else {
                if (!str3.contains("gclid") && !str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && (!zB || (!str3.contains("utm_id") && !str3.contains("dclid")))) {
                    if (zB2 && str3.contains("srsltid")) {
                        zB2 = true;
                    }
                    cbVarN.a.b().q().a("Activity created with data 'referrer' without required params");
                    bundleT0 = null;
                }
                bundleT0 = cbVarN.t0(Uri.parse("https://google.com/search?".concat(String.valueOf(str3))), zB, zB2);
                if (bundleT0 != null) {
                    bundleT0.putString("_cis", "referrer");
                }
            }
            if (z) {
                cb cbVarN2 = v7Var.a.a.N();
                jc.b();
                boolean zB3 = v7Var.a.a.z().B(null, r3.t0);
                jc.b();
                str = "Activity created with data 'referrer' without required params";
                Bundle bundleT1 = cbVarN2.t0(uri, zB3, v7Var.a.a.z().B(null, r3.u0));
                if (bundleT1 != null) {
                    bundleT1.putString("_cis", "intent");
                    if (!bundleT1.containsKey("gclid") && bundleT0 != null && bundleT0.containsKey("gclid")) {
                        bundleT1.putString("_cer", String.format("gclid=%s", bundleT0.getString("gclid")));
                    }
                    v7Var.a.v(str2, "_cmp", bundleT1);
                    v7Var.a.n.a(str2, bundleT1);
                }
            } else {
                str = "Activity created with data 'referrer' without required params";
            }
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            v7Var.a.a.b().q().b("Activity created with referrer", str3);
            if (v7Var.a.a.z().B(null, r3.a0)) {
                if (bundleT0 != null) {
                    v7Var.a.v(str2, "_cmp", bundleT0);
                    v7Var.a.n.a(str2, bundleT0);
                } else {
                    v7Var.a.a.b().q().b("Referrer does not contain valid parameters", str3);
                }
                v7Var.a.M(ReactScrollViewHelper.AUTO, "_ldl", null, true);
                return;
            }
            if (!str3.contains("gclid") || (!str3.contains("utm_campaign") && !str3.contains("utm_source") && !str3.contains("utm_medium") && !str3.contains("utm_term") && !str3.contains("utm_content"))) {
                v7Var.a.a.b().q().a(str);
            } else {
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                v7Var.a.M(ReactScrollViewHelper.AUTO, "_ldl", str3, true);
            }
        } catch (RuntimeException e2) {
            v7Var.a.a.b().r().b("Throwable caught in handleReferrerForOnActivityCreated", e2);
        }
    }
}
