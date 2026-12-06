package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s1 {
    private static final Uri f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3595b;
    private final ComponentName c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f3596e;

    public s1(String str, String str2, int i, boolean z) {
        r.g(str);
        this.a = str;
        r.g(str2);
        this.f3595b = str2;
        this.c = null;
        this.d = i;
        this.f3596e = z;
    }

    public final int a() {
        return this.d;
    }

    public final ComponentName b() {
        return this.c;
    }

    public final Intent c(Context context) {
        Bundle bundleCall;
        if (this.a == null) {
            return new Intent().setComponent(this.c);
        }
        Intent intent = null;
        if (this.f3596e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.a);
            try {
                bundleCall = context.getContentResolver().call(f, "serviceIntentCall", (String) null, bundle);
            } catch (IllegalArgumentException e2) {
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e2.toString()));
                bundleCall = null;
            }
            intent = bundleCall != null ? (Intent) bundleCall.getParcelable("serviceResponseIntentKey") : null;
            if (intent == null) {
                String strValueOf = String.valueOf(this.a);
                Log.w("ConnectionStatusConfig", strValueOf.length() != 0 ? "Dynamic lookup for intent failed for action: ".concat(strValueOf) : new String("Dynamic lookup for intent failed for action: "));
            }
        }
        return intent != null ? intent : new Intent(this.a).setPackage(this.f3595b);
    }

    public final String d() {
        return this.f3595b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return p.b(this.a, s1Var.a) && p.b(this.f3595b, s1Var.f3595b) && p.b(this.c, s1Var.c) && this.d == s1Var.d && this.f3596e == s1Var.f3596e;
    }

    public final int hashCode() {
        return p.c(this.a, this.f3595b, this.c, Integer.valueOf(this.d), Boolean.valueOf(this.f3596e));
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        r.k(this.c);
        return this.c.flattenToString();
    }
}
