package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f3 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f3485b;
    protected final AtomicReference<c3> c;
    private final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final com.google.android.gms.common.e f3486e;

    f3(i iVar, com.google.android.gms.common.e eVar) {
        super(iVar);
        this.c = new AtomicReference<>(null);
        this.d = new p1.c.a.c.b.d.j(Looper.getMainLooper());
        this.f3486e = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(com.google.android.gms.common.b bVar, int i) {
        this.c.set(null);
        m(bVar, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.c.set(null);
        n();
    }

    private static final int p(c3 c3Var) {
        if (c3Var == null) {
            return -1;
        }
        return c3Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i, int i2, Intent intent) {
        c3 c3Var = this.c.get();
        if (i != 1) {
            if (i == 2) {
                int i3 = this.f3486e.i(b());
                if (i3 == 0) {
                    o();
                    return;
                } else {
                    if (c3Var == null) {
                        return;
                    }
                    if (c3Var.b().G() == 18 && i3 == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            o();
            return;
        } else if (i2 == 0) {
            if (c3Var == null) {
                return;
            }
            l(new com.google.android.gms.common.b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c3Var.b().toString()), p(c3Var));
            return;
        }
        if (c3Var != null) {
            l(c3Var.b(), c3Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.c.set(bundle.getBoolean("resolving_error", false) ? new c3(new com.google.android.gms.common.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        c3 c3Var = this.c.get();
        if (c3Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c3Var.a());
        bundle.putInt("failed_status", c3Var.b().G());
        bundle.putParcelable("failed_resolution", c3Var.b().L());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f3485b = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.f3485b = false;
    }

    protected abstract void m(com.google.android.gms.common.b bVar, int i);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new com.google.android.gms.common.b(13, null), p(this.c.get()));
    }

    public final void s(com.google.android.gms.common.b bVar, int i) {
        c3 c3Var = new c3(bVar, i);
        if (this.c.compareAndSet(null, c3Var)) {
            this.d.post(new e3(this, c3Var));
        }
    }
}
