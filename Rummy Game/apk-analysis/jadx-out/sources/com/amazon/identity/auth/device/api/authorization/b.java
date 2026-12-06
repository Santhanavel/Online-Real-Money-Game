package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import defpackage.ch$b;
import defpackage.i2;
import defpackage.n;
import defpackage.q1;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements com.amazon.identity.auth.device.b.b<c, AuthCancellation, AuthError> {
    private static final String a = "com.amazon.identity.auth.device.api.authorization.b";

    class a implements n {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f2165b;

        a(Context context, boolean z) {
            this.a = context;
            this.f2165b = z;
        }

        @Override // defpackage.n
        public void a(Bundle bundle) {
            b.this.f(new AuthCancellation(bundle));
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: c */
        public void b(AuthError authError) {
            b.this.b(authError);
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: d */
        public void onSuccess(Bundle bundle) {
            b.i(this.a, bundle, b.this, this.f2165b);
        }
    }

    /* JADX INFO: renamed from: com.amazon.identity.auth.device.api.authorization.b$b, reason: collision with other inner class name */
    static class C0113b implements com.amazon.identity.auth.device.a.a<User, AuthError> {
        final /* synthetic */ com.amazon.identity.auth.device.b.b a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bundle f2166b;

        C0113b(com.amazon.identity.auth.device.b.b bVar, Bundle bundle) {
            this.a = bVar;
            this.f2166b = bundle;
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void b(AuthError authError) {
            this.a.b(authError);
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void onSuccess(User user) {
            this.a.onSuccess(new c(this.f2166b, user));
        }
    }

    static void h(Context context, Bundle bundle, com.amazon.identity.auth.device.b.b<c, AuthCancellation, AuthError> bVar) {
        q1.i(a, "Fetching User as part of authorize request");
        User.c(context, new C0113b(bVar, bundle));
    }

    static void i(Context context, Bundle bundle, com.amazon.identity.auth.device.b.b<c, AuthCancellation, AuthError> bVar, boolean z) {
        if (bundle.getString(ch$b.AUTHORIZATION_CODE.f19a) == null && z) {
            h(context, bundle, bVar);
        } else {
            bVar.onSuccess(new c(bundle));
        }
    }

    @Override // com.amazon.identity.auth.device.b.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public abstract void b(AuthError authError);

    @Override // com.amazon.identity.auth.device.b.a
    public final String e() {
        return "com.amazon.identity.auth.device.authorization.request.authorize";
    }

    @Override // defpackage.v0
    public final void g(Context context, com.amazon.identity.auth.device.b.d dVar, Uri uri) {
        Bundle bundleB = dVar.b();
        i2.b(context, uri, bundleB.getStringArray("requestedScopes"), true, new a(context, bundleB.getBoolean("shouldReturnUserData")));
    }

    @Override // com.amazon.identity.auth.device.b.b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract void f(AuthCancellation authCancellation);

    @Override // com.amazon.identity.auth.device.b.b
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public abstract void onSuccess(c cVar);
}
