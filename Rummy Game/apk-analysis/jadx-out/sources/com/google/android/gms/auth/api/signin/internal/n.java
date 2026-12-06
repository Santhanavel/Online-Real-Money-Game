package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class n {
    private static final com.google.android.gms.common.j.a a = new com.google.android.gms.common.j.a("GoogleSignInCommon", new String[0]);

    public static Intent a(Context context, GoogleSignInOptions googleSignInOptions) {
        a.a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), googleSignInOptions);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(PaymentConstants.Category.CONFIG, signInConfiguration);
        intent.putExtra(PaymentConstants.Category.CONFIG, bundle);
        return intent;
    }

    public static com.google.android.gms.common.api.e b(com.google.android.gms.common.api.d dVar, Context context, boolean z) {
        a.a("Revoking access", new Object[0]);
        String strE = c.b(context).e();
        d(context);
        return z ? f.a(strE) : dVar.h(new l(dVar));
    }

    public static com.google.android.gms.common.api.e c(com.google.android.gms.common.api.d dVar, Context context, boolean z) {
        a.a("Signing out", new Object[0]);
        d(context);
        return z ? com.google.android.gms.common.api.f.b(Status.f, dVar) : dVar.h(new j(dVar));
    }

    private static void d(Context context) {
        o.a(context).b();
        Iterator<com.google.android.gms.common.api.d> it = com.google.android.gms.common.api.d.i().iterator();
        while (it.hasNext()) {
            it.next().o();
        }
        com.google.android.gms.common.api.internal.g.a();
    }
}
