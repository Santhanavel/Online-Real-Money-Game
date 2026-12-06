package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: FabricViewStateManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private f0 a = null;

    /* JADX INFO: compiled from: FabricViewStateManager.java */
    public interface a {
        WritableMap getStateUpdate();
    }

    private void d(f0 f0Var, a aVar, int i) {
        WritableMap stateUpdate;
        if (f0Var == null) {
            p1.b.d.d.a.i("FabricViewStateManager", "setState called without a StateWrapper");
        } else if (f0Var == this.a && i <= 60 && (stateUpdate = aVar.getStateUpdate()) != null) {
            f0Var.a(stateUpdate);
        }
    }

    public ReadableMap a() {
        f0 f0Var = this.a;
        if (f0Var != null) {
            return f0Var.b();
        }
        return null;
    }

    public boolean b() {
        return this.a != null;
    }

    public void c(a aVar) {
        d(this.a, aVar, 0);
    }

    public void e(f0 f0Var) {
        this.a = f0Var;
    }
}
