package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.m;
import androidx.fragment.app.w;
import com.amazon.identity.auth.device.b.d;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class x0 implements w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7061b = "x0";
    private final WeakReference<FragmentActivity> a;

    public x0(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            throw new IllegalArgumentException("activity must be non-null");
        }
        this.a = new WeakReference<>(fragmentActivity);
    }

    @Override // defpackage.w0
    public Context a() {
        return this.a.get();
    }

    @Override // defpackage.w0
    /* JADX INFO: renamed from: a */
    public Object mo570a() {
        return this.a.get();
    }

    @Override // defpackage.w0
    /* JADX INFO: renamed from: a */
    public t0 mo571a() {
        FragmentActivity fragmentActivity = this.a.get();
        if (fragmentActivity == null) {
            q1.h(f7061b, "Failed to get InteractiveState on a garbage-collected FragmentActivity");
            return null;
        }
        m supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        try {
            u0 u0Var = (u0) supportFragmentManager.j0(u0.E);
            u0 u0Var2 = u0Var;
            if (u0Var == null) {
                y0 y0Var = new y0();
                w wVarM = supportFragmentManager.m();
                wVarM.e(y0Var, u0.E);
                wVarM.h();
                u0Var2 = y0Var;
            }
            return u0Var2.mo569a();
        } catch (ClassCastException e2) {
            q1.e(f7061b, "Found an invalid fragment looking for fragment with tag " + u0.E + ". Please use a different fragment tag.", e2);
            return null;
        }
    }

    @Override // defpackage.w0
    public void a(d dVar) {
        t0 t0VarMo571a = mo571a();
        if (t0VarMo571a != null) {
            t0VarMo571a.a(dVar);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x0.class != obj.getClass()) {
            return false;
        }
        x0 x0Var = (x0) obj;
        WeakReference<FragmentActivity> weakReference = this.a;
        if (weakReference == null) {
            if (x0Var.a != null) {
                return false;
            }
        } else {
            if (x0Var.a == null) {
                return false;
            }
            if (weakReference.get() == null) {
                if (x0Var.a.get() != null) {
                    return false;
                }
            } else if (!this.a.get().equals(x0Var.a.get())) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        WeakReference<FragmentActivity> weakReference = this.a;
        return 31 + ((weakReference == null || weakReference.get() == null) ? 0 : this.a.get().hashCode());
    }
}
