package com.google.android.gms.location;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class i extends com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> {
    public i(@RecentlyNonNull Context context) {
        super(context, d.a, com.google.android.gms.common.api.a.d.F, com.google.android.gms.common.api.c.a.c);
    }

    @RecentlyNonNull
    public Task<f> u(@RecentlyNonNull final e eVar) {
        com.google.android.gms.common.api.internal.t.a aVarA = com.google.android.gms.common.api.internal.t.a();
        aVarA.b(new com.google.android.gms.common.api.internal.p(eVar) { // from class: com.google.android.gms.location.k0
            private final e a;

            {
                this.a = eVar;
            }

            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((p1.c.a.c.b.i.s) obj).t0(this.a, new l0((com.google.android.gms.tasks.f) obj2), null);
            }
        });
        aVarA.e(2426);
        return f(aVarA.a());
    }
}
