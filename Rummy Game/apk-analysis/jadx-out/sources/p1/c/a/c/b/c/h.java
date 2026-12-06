package p1.c.a.c.b.c;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.google.android.gms.common.internal.h {
    private final com.google.android.gms.auth.api.a.C0219a G;

    public h(Context context, Looper looper, com.google.android.gms.common.internal.e eVar, com.google.android.gms.auth.api.a.C0219a c0219a, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar) {
        super(context, looper, 68, eVar, bVar, cVar);
        com.google.android.gms.auth.api.a.C0219a.C0220a c0220a = new com.google.android.gms.auth.api.a.C0219a.C0220a(c0219a == null ? com.google.android.gms.auth.api.a.C0219a.d : c0219a);
        c0220a.a(c.a());
        this.G = new com.google.android.gms.auth.api.a.C0219a(c0220a);
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Bundle E() {
        return this.G.c();
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String I() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String J() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final int m() {
        return 12800000;
    }

    final com.google.android.gms.auth.api.a.C0219a q0() {
        return this.G;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final /* synthetic */ IInterface w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof i ? (i) iInterfaceQueryLocalInterface : new i(iBinder);
    }
}
