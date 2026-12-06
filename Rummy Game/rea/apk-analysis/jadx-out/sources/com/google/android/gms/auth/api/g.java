package com.google.android.gms.auth.api;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.internal.e;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class g extends com.google.android.gms.common.api.a.AbstractC0221a {
    g() {
    }

    @Override // com.google.android.gms.common.api.a.e
    public final /* bridge */ /* synthetic */ List a(Object obj) {
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        return googleSignInOptions == null ? Collections.emptyList() : googleSignInOptions.L();
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0221a
    public final /* synthetic */ com.google.android.gms.common.api.a.f c(Context context, Looper looper, e eVar, Object obj, d.b bVar, d.c cVar) {
        return new com.google.android.gms.auth.api.signin.internal.h(context, looper, eVar, (GoogleSignInOptions) obj, bVar, cVar);
    }
}
