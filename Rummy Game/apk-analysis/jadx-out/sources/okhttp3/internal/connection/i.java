package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.u.d.l;
import okhttp3.h0;

/* JADX INFO: compiled from: RouteDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    private final Set<h0> a = new LinkedHashSet();

    public final synchronized void a(h0 h0Var) {
        l.e(h0Var, "route");
        this.a.remove(h0Var);
    }

    public final synchronized void b(h0 h0Var) {
        l.e(h0Var, "failedRoute");
        this.a.add(h0Var);
    }

    public final synchronized boolean c(h0 h0Var) {
        l.e(h0Var, "route");
        return this.a.contains(h0Var);
    }
}
