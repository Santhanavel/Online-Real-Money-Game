package com.google.firebase.dynamiclinks.internal;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.t;
import com.google.android.gms.common.api.internal.u;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: FirebaseDynamicLinksImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends com.google.firebase.dynamiclinks.b {
    private final com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.m.b<com.google.firebase.analytics.a.a> f4672b;
    private final com.google.firebase.h c;

    /* JADX INFO: compiled from: FirebaseDynamicLinksImpl.java */
    static class a extends h.a {
        a() {
        }

        @Override // com.google.firebase.dynamiclinks.internal.h
        public void L1(Status status, j jVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.firebase.dynamiclinks.internal.h
        public void W0(Status status, com.google.firebase.dynamiclinks.internal.b bVar) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: FirebaseDynamicLinksImpl.java */
    static class b extends a {
        private final com.google.android.gms.tasks.f<com.google.firebase.dynamiclinks.d> a;

        b(com.google.android.gms.tasks.f<com.google.firebase.dynamiclinks.d> fVar) {
            this.a = fVar;
        }

        @Override // com.google.firebase.dynamiclinks.internal.g.a, com.google.firebase.dynamiclinks.internal.h
        public void L1(Status status, j jVar) {
            u.b(status, jVar, this.a);
        }
    }

    /* JADX INFO: compiled from: FirebaseDynamicLinksImpl.java */
    static final class c extends t<f, com.google.firebase.dynamiclinks.d> {
        private final Bundle d;

        c(Bundle bundle) {
            super(null, false, 13202);
            this.d = bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(f fVar, com.google.android.gms.tasks.f<com.google.firebase.dynamiclinks.d> fVar2) throws RemoteException {
            fVar.r0(new b(fVar2), this.d);
        }
    }

    /* JADX INFO: compiled from: FirebaseDynamicLinksImpl.java */
    static class d extends a {
        private final com.google.android.gms.tasks.f<com.google.firebase.dynamiclinks.c> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.firebase.m.b<com.google.firebase.analytics.a.a> f4673b;

        public d(com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar, com.google.android.gms.tasks.f<com.google.firebase.dynamiclinks.c> fVar) {
            this.f4673b = bVar;
            this.a = fVar;
        }

        @Override // com.google.firebase.dynamiclinks.internal.g.a, com.google.firebase.dynamiclinks.internal.h
        public void W0(Status status, com.google.firebase.dynamiclinks.internal.b bVar) {
            Bundle bundle;
            com.google.firebase.analytics.a.a aVar;
            u.b(status, bVar == null ? null : new com.google.firebase.dynamiclinks.c(bVar), this.a);
            if (bVar == null || (bundle = bVar.T().getBundle("scionData")) == null || bundle.keySet() == null || (aVar = this.f4673b.get()) == null) {
                return;
            }
            for (String str : bundle.keySet()) {
                aVar.c("fdl", str, bundle.getBundle(str));
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseDynamicLinksImpl.java */
    static final class e extends t<f, com.google.firebase.dynamiclinks.c> {
        private final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.google.firebase.m.b<com.google.firebase.analytics.a.a> f4674e;

        e(com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar, String str) {
            super(null, false, 13201);
            this.d = str;
            this.f4674e = bVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.api.internal.t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void b(f fVar, com.google.android.gms.tasks.f<com.google.firebase.dynamiclinks.c> fVar2) throws RemoteException {
            fVar.s0(new d(this.f4674e, fVar2), this.d);
        }
    }

    public g(com.google.firebase.h hVar, com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar) {
        this(new com.google.firebase.dynamiclinks.internal.e(hVar.j()), hVar, bVar);
    }

    public static Uri f(Bundle bundle) {
        j(bundle);
        Uri uri = (Uri) bundle.getParcelable("dynamicLink");
        if (uri != null) {
            return uri;
        }
        Uri.Builder builder = new Uri.Builder();
        String string = bundle.getString("domainUriPrefix");
        r.k(string);
        Uri uri2 = Uri.parse(string);
        builder.scheme(uri2.getScheme());
        builder.authority(uri2.getAuthority());
        builder.path(uri2.getPath());
        Bundle bundle2 = bundle.getBundle("parameters");
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                Object obj = bundle2.get(str);
                if (obj != null) {
                    builder.appendQueryParameter(str, obj.toString());
                }
            }
        }
        return builder.build();
    }

    public static void j(Bundle bundle) {
        Uri uri = (Uri) bundle.getParcelable("dynamicLink");
        if (TextUtils.isEmpty(bundle.getString("domainUriPrefix")) && uri == null) {
            throw new IllegalArgumentException("FDL domain is missing. Set with setDomainUriPrefix() or setDynamicLinkDomain().");
        }
    }

    @Override // com.google.firebase.dynamiclinks.b
    public com.google.firebase.dynamiclinks.a.c a() {
        return new com.google.firebase.dynamiclinks.a.c(this);
    }

    @Override // com.google.firebase.dynamiclinks.b
    public Task<com.google.firebase.dynamiclinks.c> b(Intent intent) {
        com.google.firebase.dynamiclinks.c cVarI;
        Task taskK = this.a.k(new e(this.f4672b, intent != null ? intent.getDataString() : null));
        return (intent == null || (cVarI = i(intent)) == null) ? taskK : com.google.android.gms.tasks.h.f(cVarI);
    }

    @Override // com.google.firebase.dynamiclinks.b
    public Task<com.google.firebase.dynamiclinks.c> c(Uri uri) {
        return this.a.k(new e(this.f4672b, uri.toString()));
    }

    public Task<com.google.firebase.dynamiclinks.d> g(Bundle bundle) {
        j(bundle);
        return this.a.k(new c(bundle));
    }

    public com.google.firebase.h h() {
        return this.c;
    }

    public com.google.firebase.dynamiclinks.c i(Intent intent) {
        com.google.firebase.dynamiclinks.internal.b bVar = (com.google.firebase.dynamiclinks.internal.b) com.google.android.gms.common.internal.safeparcel.d.b(intent, "com.google.firebase.dynamiclinks.DYNAMIC_LINK_DATA", com.google.firebase.dynamiclinks.internal.b.CREATOR);
        if (bVar != null) {
            return new com.google.firebase.dynamiclinks.c(bVar);
        }
        return null;
    }

    public g(com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> cVar, com.google.firebase.h hVar, com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar) {
        this.a = cVar;
        r.k(hVar);
        this.c = hVar;
        this.f4672b = bVar;
        if (bVar.get() == null) {
            Log.w("FDL", "FDL logging failed. Add a dependency for Firebase Analytics to your app to enable logging of Dynamic Link events.");
        }
    }
}
