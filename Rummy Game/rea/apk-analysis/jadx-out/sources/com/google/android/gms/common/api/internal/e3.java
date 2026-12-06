package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class e3 implements Runnable {
    private final c3 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f3 f3483b;

    e3(f3 f3Var, c3 c3Var) {
        this.f3483b = f3Var;
        this.a = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f3483b.f3485b) {
            com.google.android.gms.common.b bVarB = this.a.b();
            if (bVarB.T()) {
                f3 f3Var = this.f3483b;
                i iVar = f3Var.a;
                Activity activityB = f3Var.b();
                PendingIntent pendingIntentL = bVarB.L();
                com.google.android.gms.common.internal.r.k(pendingIntentL);
                iVar.startActivityForResult(GoogleApiActivity.a(activityB, pendingIntentL, this.a.a(), false), 1);
                return;
            }
            f3 f3Var2 = this.f3483b;
            if (f3Var2.f3486e.d(f3Var2.b(), bVarB.G(), null) != null) {
                f3 f3Var3 = this.f3483b;
                f3Var3.f3486e.B(f3Var3.b(), this.f3483b.a, bVarB.G(), 2, this.f3483b);
            } else {
                if (bVarB.G() != 18) {
                    this.f3483b.l(bVarB, this.a.a());
                    return;
                }
                f3 f3Var4 = this.f3483b;
                Dialog dialogW = f3Var4.f3486e.w(f3Var4.b(), this.f3483b);
                f3 f3Var5 = this.f3483b;
                f3Var5.f3486e.x(f3Var5.b().getApplicationContext(), new d3(this, dialogW));
            }
        }
    }
}
