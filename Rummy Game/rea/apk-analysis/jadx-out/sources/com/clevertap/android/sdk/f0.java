package com.clevertap.android.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.clevertap.android.sdk.validation.Validator;

/* JADX INFO: compiled from: SessionManager.java */
/* JADX INFO: loaded from: classes.dex */
public class f0 extends f {
    private long a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2494b;
    private final s c;
    private final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b0 f2495e;
    private final Validator f;

    public f0(n nVar, s sVar, Validator validator, b0 b0Var) {
        this.d = nVar;
        this.c = sVar;
        this.f = validator;
        this.f2495e = b0Var;
    }

    private void b(Context context) {
        this.c.N((int) (System.currentTimeMillis() / 1000));
        this.d.m().s(this.d.d(), "Session created with ID: " + this.c.j());
        SharedPreferences sharedPreferencesG = g0.g(context);
        int iD = g0.d(context, this.d, "lastSessionId", 0);
        int iD2 = g0.d(context, this.d, "sexe", 0);
        if (iD2 > 0) {
            this.c.U(iD2 - iD);
        }
        this.d.m().s(this.d.d(), "Last session length: " + this.c.m() + " seconds");
        if (iD == 0) {
            this.c.Q(true);
        }
        g0.l(sharedPreferencesG.edit().putInt(g0.t(this.d, "lastSessionId"), this.c.j()));
    }

    public void a() {
        if (this.a > 0 && System.currentTimeMillis() - this.a > 1200000) {
            this.d.m().s(this.d.d(), "Session Timed Out");
            c();
            s.L(null);
        }
    }

    public void c() {
        this.c.N(0);
        this.c.I(false);
        if (this.c.A()) {
            this.c.Q(false);
        }
        this.d.m().s(this.d.d(), "Session destroyed; Session ID is now 0");
        this.c.c();
        this.c.b();
        this.c.a();
        this.c.d();
    }

    public int d() {
        return this.f2494b;
    }

    public void e(Context context) {
        if (this.c.t()) {
            return;
        }
        this.c.P(true);
        Validator validator = this.f;
        if (validator != null) {
            validator.l(null);
        }
        b(context);
    }

    public void f(long j) {
        this.a = j;
    }

    void g() {
        com.clevertap.android.sdk.events.b bVarR = this.f2495e.r("App Launched");
        if (bVarR == null) {
            this.f2494b = -1;
        } else {
            this.f2494b = bVarR.c();
        }
    }
}
