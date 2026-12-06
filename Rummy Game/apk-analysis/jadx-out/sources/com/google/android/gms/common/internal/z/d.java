package com.google.android.gms.common.internal.z;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.t;
import com.google.android.gms.common.internal.v;
import com.google.android.gms.common.internal.x;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.google.android.gms.common.api.c<y> implements x {
    private static final com.google.android.gms.common.api.a.g<e> k = new com.google.android.gms.common.api.a.g<>();
    private static final com.google.android.gms.common.api.a.AbstractC0221a<e, y> l;
    private static final com.google.android.gms.common.api.a<y> m;
    public static final /* synthetic */ int n = 0;

    static {
        c cVar = new c();
        l = cVar;
        m = new com.google.android.gms.common.api.a<>("ClientTelemetry.API", cVar, k);
    }

    public d(Context context, y yVar) {
        super(context, m, yVar, com.google.android.gms.common.api.c.a.c);
    }

    @Override // com.google.android.gms.common.internal.x
    public final Task<Void> a(final v vVar) {
        t.a aVarA = t.a();
        aVarA.d(p1.c.a.c.b.d.d.a);
        aVarA.c(false);
        aVarA.b(new p() { // from class: com.google.android.gms.common.internal.z.b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                v vVar2 = vVar;
                int i = d.n;
                ((a) ((e) obj).H()).x(vVar2);
                ((f) obj2).c(null);
            }
        });
        return d(aVarA.a());
    }
}
