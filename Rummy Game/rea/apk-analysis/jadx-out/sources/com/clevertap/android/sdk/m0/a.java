package com.clevertap.android.sdk.m0;

import android.content.Context;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.u;

/* JADX INFO: compiled from: ConfigurableIdentityRepo.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    private d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f2580b;
    private final n c;
    private final com.clevertap.android.sdk.validation.d d;

    public a(Context context, n nVar, u uVar, com.clevertap.android.sdk.validation.d dVar) {
        this.c = nVar;
        this.f2580b = new g(context, nVar, uVar);
        this.d = dVar;
        d();
    }

    private void c(d dVar, d dVar2) {
        if (!dVar.f() || !dVar2.f() || dVar.equals(dVar2)) {
            this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepoNo error found while comparing [Pref:" + dVar + "], [Config:" + dVar2 + "]");
            return;
        }
        this.d.b(com.clevertap.android.sdk.validation.c.a(531));
        this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepopushing error due to mismatch [Pref:" + dVar + "], [Config:" + dVar2 + "]");
    }

    @Override // com.clevertap.android.sdk.m0.b
    public boolean a(String str) {
        boolean zA = this.a.a(str);
        this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepoisIdentity [Key: " + str + " , Value: " + zA + "]");
        return zA;
    }

    @Override // com.clevertap.android.sdk.m0.b
    public d b() {
        return this.a;
    }

    void d() {
        d dVarB = d.b(this.f2580b.d());
        this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepoPrefIdentitySet [" + dVarB + "]");
        d dVarC = d.c(this.c.l());
        this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepoConfigIdentitySet [" + dVarC + "]");
        c(dVarB, dVarC);
        if (dVarB.f()) {
            this.a = dVarB;
            this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepoIdentity Set activated from Pref[" + this.a + "]");
        } else if (dVarC.f()) {
            this.a = dVarC;
            this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepoIdentity Set activated from Config[" + this.a + "]");
        } else {
            this.a = d.d();
            this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepoIdentity Set activated from Default[" + this.a + "]");
        }
        if (dVarB.f()) {
            return;
        }
        String string = this.a.toString();
        this.f2580b.i(string);
        this.c.y("ON_USER_LOGIN", "ConfigurableIdentityRepoSaving Identity Keys in Pref[" + string + "]");
    }
}
