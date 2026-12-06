package com.google.firebase.dynamiclinks.internal;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: DynamicLinksApi.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> {
    private static final com.google.android.gms.common.api.a.g<f> k = new com.google.android.gms.common.api.a.g<>();
    private static final com.google.android.gms.common.api.a.AbstractC0221a<f, com.google.android.gms.common.api.a.d.c> l;
    static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> m;

    /* JADX INFO: compiled from: DynamicLinksApi.java */
    class a extends com.google.android.gms.common.api.a.AbstractC0221a<f, com.google.android.gms.common.api.a.d.c> {
        a() {
        }

        @Override // com.google.android.gms.common.api.a.AbstractC0221a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public f c(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, com.google.android.gms.common.api.a.d.c cVar, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar2) {
            return new f(context, looper, eVar, bVar, cVar2);
        }
    }

    static {
        a aVar = new a();
        l = aVar;
        m = new com.google.android.gms.common.api.a<>("DynamicLinks.API", aVar, k);
    }

    public e(Context context) {
        super(context, m, com.google.android.gms.common.api.a.d.F, com.google.android.gms.common.api.c.a.c);
    }
}
