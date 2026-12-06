package com.google.android.gms.auth.api.d;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import p1.c.a.c.b.b.j;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> {
    private static final com.google.android.gms.common.api.a.g<j> k = new com.google.android.gms.common.api.a.g<>();
    private static final com.google.android.gms.common.api.a.AbstractC0221a<j, com.google.android.gms.common.api.a.d.c> l;
    private static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> m;

    static {
        c cVar = new c();
        l = cVar;
        m = new com.google.android.gms.common.api.a<>("SmsRetriever.API", cVar, k);
    }

    public b(Activity activity) {
        super(activity, m, com.google.android.gms.common.api.a.d.F, com.google.android.gms.common.api.c.a.c);
    }

    public abstract Task<Void> u();

    public abstract Task<Void> v(String str);

    public b(Context context) {
        super(context, m, com.google.android.gms.common.api.a.d.F, com.google.android.gms.common.api.c.a.c);
    }
}
