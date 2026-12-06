package com.amazon.identity.auth.device.b;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.b.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T extends b<S, U, V>, S, U, V> implements com.amazon.identity.auth.device.b.a, b<S, U, V> {
    private com.amazon.identity.auth.device.a.b.a a;

    public static abstract class a<W extends c<?, ?, ?, ?>> {
        protected com.amazon.identity.auth.device.a.b.a a;

        public a(com.amazon.identity.auth.device.a.b.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("A RequestContext is necessary for making interactive requests");
            }
            this.a = aVar;
        }
    }

    public c(com.amazon.identity.auth.device.a.b.a aVar) {
        m(aVar);
    }

    private b<S, U, V> h() {
        return this.a.g(this);
    }

    @Override // com.amazon.identity.auth.device.b.b
    public void b(V v) {
        h().b(v);
    }

    @Override // com.amazon.identity.auth.device.b.b
    public void f(U u2) {
        h().f(u2);
    }

    @Override // defpackage.v0
    public void g(Context context, d dVar, Uri uri) {
        h().g(context, dVar, uri);
    }

    public Context i() {
        return this.a.h();
    }

    public abstract Class<T> j();

    public com.amazon.identity.auth.device.a.b.a k() {
        return this.a;
    }

    public abstract Bundle l();

    public void m(com.amazon.identity.auth.device.a.b.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("requestContext must be non-null");
        }
        this.a = aVar;
    }

    @Override // com.amazon.identity.auth.device.b.b
    public void onSuccess(S s) {
        h().onSuccess(s);
    }
}
