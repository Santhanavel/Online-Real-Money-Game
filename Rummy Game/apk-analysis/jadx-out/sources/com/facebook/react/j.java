package com.facebook.react;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;

/* JADX INFO: compiled from: ReactDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class j {
    private final Activity a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s f3026b;
    private Bundle c;
    private com.facebook.react.devsupport.d d = new com.facebook.react.devsupport.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f3027e;

    public j(Activity activity, n nVar, String str, Bundle bundle) {
        this.a = activity;
        this.c = bundle;
        this.f3027e = nVar;
    }

    private n c() {
        return this.f3027e;
    }

    protected abstract s a();

    public k b() {
        return c().getReactInstanceManager();
    }

    public s d() {
        return this.f3026b;
    }

    public void e(String str) {
        if (this.f3026b != null) {
            throw new IllegalStateException("Cannot loadApp while app is already running.");
        }
        s sVarA = a();
        this.f3026b = sVarA;
        sVarA.m(c().getReactInstanceManager(), str, this.c);
    }

    public void f(int i, int i2, Intent intent, boolean z) {
        if (c().hasInstance() && z) {
            c().getReactInstanceManager().K(this.a, i, i2, intent);
        }
    }

    public boolean g() {
        if (!c().hasInstance()) {
            return false;
        }
        c().getReactInstanceManager().L();
        return true;
    }

    public void h() {
        s sVar = this.f3026b;
        if (sVar != null) {
            sVar.o();
            this.f3026b = null;
        }
        if (c().hasInstance()) {
            c().getReactInstanceManager().N(this.a);
        }
    }

    public void i() {
        if (c().hasInstance()) {
            c().getReactInstanceManager().P(this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void j() {
        if (c().hasInstance()) {
            if (!(this.a instanceof com.facebook.react.modules.core.b)) {
                throw new ClassCastException("Host Activity does not implement DefaultHardwareBackBtnHandler");
            }
            k reactInstanceManager = c().getReactInstanceManager();
            Activity activity = this.a;
            reactInstanceManager.R(activity, (com.facebook.react.modules.core.b) activity);
        }
    }

    public boolean k(int i, KeyEvent keyEvent) {
        if (!c().hasInstance() || !c().getUseDeveloperSupport()) {
            return false;
        }
        if (i == 82) {
            c().getReactInstanceManager().e0();
            return true;
        }
        com.facebook.react.devsupport.d dVar = this.d;
        com.facebook.infer.annotation.a.c(dVar);
        if (!dVar.b(i, this.a.getCurrentFocus())) {
            return false;
        }
        c().getReactInstanceManager().z().i();
        return true;
    }
}
