package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends f3 {
    private com.google.android.gms.tasks.f<Void> f;

    private u1(i iVar) {
        super(iVar, com.google.android.gms.common.e.r());
        this.f = new com.google.android.gms.tasks.f<>();
        this.a.b("GmsAvailabilityHelper", this);
    }

    public static u1 t(Activity activity) {
        i iVarC = LifecycleCallback.c(activity);
        u1 u1Var = (u1) iVarC.c("GmsAvailabilityHelper", u1.class);
        if (u1Var == null) {
            return new u1(iVarC);
        }
        if (u1Var.f.a().q()) {
            u1Var.f = new com.google.android.gms.tasks.f<>();
        }
        return u1Var;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        super.g();
        this.f.d(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.common.api.internal.f3
    protected final void m(com.google.android.gms.common.b bVar, int i) {
        String strH = bVar.H();
        if (strH == null) {
            strH = "Error connecting to Google Play services";
        }
        this.f.b(new ApiException(new Status(bVar, strH, bVar.G())));
    }

    @Override // com.google.android.gms.common.api.internal.f3
    protected final void n() {
        Activity activityD = this.a.d();
        if (activityD == null) {
            this.f.d(new ApiException(new Status(8)));
            return;
        }
        int i = this.f3486e.i(activityD);
        if (i == 0) {
            this.f.e(null);
        } else {
            if (this.f.a().q()) {
                return;
            }
            s(new com.google.android.gms.common.b(i, null), 0);
        }
    }

    public final Task<Void> u() {
        return this.f.a();
    }
}
