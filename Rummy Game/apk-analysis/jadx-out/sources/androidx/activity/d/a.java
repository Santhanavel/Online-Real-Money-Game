package androidx.activity.d;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: ContextAwareHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final Set<b> a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f879b;

    public void a(b bVar) {
        if (this.f879b != null) {
            bVar.a(this.f879b);
        }
        this.a.add(bVar);
    }

    public void b() {
        this.f879b = null;
    }

    public void c(Context context) {
        this.f879b = context;
        Iterator<b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(context);
        }
    }

    public Context d() {
        return this.f879b;
    }

    public void e(b bVar) {
        this.a.remove(bVar);
    }
}
