package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class o {
    private static o d;
    final c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GoogleSignInAccount f3436b;
    GoogleSignInOptions c;

    private o(Context context) {
        c cVarB = c.b(context);
        this.a = cVarB;
        this.f3436b = cVarB.c();
        this.c = this.a.d();
    }

    public static synchronized o a(Context context) {
        return d(context.getApplicationContext());
    }

    private static synchronized o d(Context context) {
        o oVar = d;
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = new o(context);
        d = oVar2;
        return oVar2;
    }

    public final synchronized void b() {
        this.a.a();
    }

    public final synchronized void c(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.a.f(googleSignInAccount, googleSignInOptions);
        this.f3436b = googleSignInAccount;
        this.c = googleSignInOptions;
    }
}
