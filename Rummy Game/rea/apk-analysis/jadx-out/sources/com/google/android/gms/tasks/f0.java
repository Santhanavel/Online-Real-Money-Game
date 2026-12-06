package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class f0 extends LifecycleCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<WeakReference<b0<?>>> f4060b;

    private f0(com.google.android.gms.common.api.internal.i iVar) {
        super(iVar);
        this.f4060b = new ArrayList();
        this.a.b("TaskOnStopCallback", this);
    }

    public static f0 l(Activity activity) {
        com.google.android.gms.common.api.internal.i iVarC = LifecycleCallback.c(activity);
        f0 f0Var = (f0) iVarC.c("TaskOnStopCallback", f0.class);
        return f0Var == null ? new f0(iVarC) : f0Var;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        synchronized (this.f4060b) {
            Iterator<WeakReference<b0<?>>> it = this.f4060b.iterator();
            while (it.hasNext()) {
                b0<?> b0Var = it.next().get();
                if (b0Var != null) {
                    b0Var.E();
                }
            }
            this.f4060b.clear();
        }
    }

    public final <T> void m(b0<T> b0Var) {
        synchronized (this.f4060b) {
            this.f4060b.add(new WeakReference<>(b0Var));
        }
    }
}
