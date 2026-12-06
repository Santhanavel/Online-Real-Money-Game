package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends p {
    private final Context a;

    public u(Context context) {
        this.a = context;
    }

    private final void k() {
        if (com.google.android.gms.common.util.p.a(this.a, Binder.getCallingUid())) {
            return;
        }
        throw new SecurityException("Calling UID " + Binder.getCallingUid() + " is not Google Play services.");
    }

    @Override // com.google.android.gms.auth.api.signin.internal.q
    public final void T() {
        k();
        c cVarB = c.b(this.a);
        GoogleSignInAccount googleSignInAccountC = cVarB.c();
        GoogleSignInOptions googleSignInOptionsD = GoogleSignInOptions.k;
        if (googleSignInAccountC != null) {
            googleSignInOptionsD = cVarB.d();
        }
        com.google.android.gms.auth.api.signin.b bVarA = com.google.android.gms.auth.api.signin.a.a(this.a, googleSignInOptionsD);
        if (googleSignInAccountC != null) {
            bVarA.u();
        } else {
            bVarA.v();
        }
    }

    @Override // com.google.android.gms.auth.api.signin.internal.q
    public final void w() {
        k();
        o.a(this.a).b();
    }
}
