package kotlinx.coroutines.internal;

import java.util.List;
import kotlinx.coroutines.k2;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class x {
    private static final boolean a = true;

    private static final y a(Throwable th, String str) throws Throwable {
        if (a) {
            return new y(th, str);
        }
        if (th != null) {
            throw th;
        }
        d();
        throw null;
    }

    static /* synthetic */ y b(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final boolean c(k2 k2Var) {
        return k2Var.a0() instanceof y;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final k2 e(v vVar, List<? extends v> list) {
        try {
            return vVar.createDispatcher(list);
        } catch (Throwable th) {
            return a(th, vVar.hintOnError());
        }
    }
}
