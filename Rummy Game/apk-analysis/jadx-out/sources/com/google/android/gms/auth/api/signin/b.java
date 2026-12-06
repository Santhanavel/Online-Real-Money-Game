package com.google.android.gms.auth.api.signin;

import android.content.Context;
import com.google.android.gms.auth.api.signin.internal.n;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends com.google.android.gms.common.api.c<GoogleSignInOptions> {
    static int k = 1;

    b(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, com.google.android.gms.auth.api.a.f3408b, googleSignInOptions, new com.google.android.gms.common.api.internal.a());
    }

    private final synchronized int w() {
        int i;
        i = k;
        if (i == 1) {
            Context contextM = m();
            com.google.android.gms.common.e eVarR = com.google.android.gms.common.e.r();
            int iJ = eVarR.j(contextM, 12451000);
            if (iJ == 0) {
                k = 4;
                i = 4;
            } else if (eVarR.d(contextM, iJ, null) != null || DynamiteModule.a(contextM, "com.google.android.gms.auth.api.fallback") == 0) {
                k = 2;
                i = 2;
            } else {
                k = 3;
                i = 3;
            }
        }
        return i;
    }

    public Task<Void> u() {
        return q.c(n.b(b(), m(), w() == 3));
    }

    public Task<Void> v() {
        return q.c(n.c(b(), m(), w() == 3));
    }
}
