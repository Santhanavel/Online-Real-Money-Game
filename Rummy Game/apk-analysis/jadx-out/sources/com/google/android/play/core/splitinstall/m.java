package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
final class m implements d {
    final /* synthetic */ a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f4417b;
    final /* synthetic */ Context c;
    final /* synthetic */ o d;

    m(o oVar, a aVar, Intent intent, Context context) {
        this.d = oVar;
        this.a = aVar;
        this.f4417b = intent;
        this.c = context;
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void a() {
        o oVar = this.d;
        oVar.g.post(new n(oVar, this.a, 5, 0));
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void a(int i) {
        o oVar = this.d;
        oVar.g.post(new n(oVar, this.a, 6, i));
    }

    @Override // com.google.android.play.core.splitinstall.d
    public final void b() {
        if (this.f4417b.getBooleanExtra("triggered_from_app_after_verification", false)) {
            ((p1.c.a.d.a.a.c) this.d).a.b("Splits copied and verified more than once.", new Object[0]);
        } else {
            this.f4417b.putExtra("triggered_from_app_after_verification", true);
            this.c.sendBroadcast(this.f4417b);
        }
    }
}
