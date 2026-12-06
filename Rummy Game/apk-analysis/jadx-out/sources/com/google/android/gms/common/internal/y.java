package com.google.android.gms.common.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class y implements com.google.android.gms.common.api.a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f3606b = c().a();
    private final String a;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a {
        private String a;

        /* synthetic */ a(c0 c0Var) {
        }

        public y a() {
            return new y(this.a, null);
        }
    }

    /* synthetic */ y(String str, d0 d0Var) {
        this.a = str;
    }

    public static a c() {
        return new a(null);
    }

    public final Bundle d() {
        Bundle bundle = new Bundle();
        String str = this.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y) {
            return p.b(this.a, ((y) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return p.c(this.a);
    }
}
