package p1.c.a.d.a.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.play.core.internal.g;
import com.google.android.play.core.splitcompat.q;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c<StateT> {
    protected final g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IntentFilter f6989b;
    private final Context c;
    protected final Set<a<StateT>> d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f6990e = null;
    private volatile boolean f = false;

    protected c(g gVar, IntentFilter intentFilter, Context context) {
        this.a = gVar;
        this.f6989b = intentFilter;
        this.c = q.c(context);
    }

    private final void b() {
        b bVar;
        if ((this.f || !this.d.isEmpty()) && this.f6990e == null) {
            b bVar2 = new b(this);
            this.f6990e = bVar2;
            this.c.registerReceiver(bVar2, this.f6989b);
        }
        if (this.f || !this.d.isEmpty() || (bVar = this.f6990e) == null) {
            return;
        }
        this.c.unregisterReceiver(bVar);
        this.f6990e = null;
    }

    protected abstract void a(Context context, Intent intent);

    public final synchronized void c(boolean z) {
        this.f = z;
        b();
    }

    public final synchronized void d(StateT statet) {
        Iterator it = new HashSet(this.d).iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(statet);
        }
    }

    public final synchronized boolean e() {
        return this.f6990e != null;
    }
}
