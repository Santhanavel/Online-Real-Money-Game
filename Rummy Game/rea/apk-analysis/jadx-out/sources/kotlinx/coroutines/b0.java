package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes3.dex */
public class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f5875b = AtomicIntegerFieldUpdater.newUpdater(b0.class, "_handled");
    private volatile /* synthetic */ int _handled;
    public final Throwable a;

    public b0(Throwable th, boolean z) {
        this.a = th;
        this._handled = z ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public final boolean b() {
        return f5875b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return s0.a(this) + '[' + this.a + ']';
    }

    public /* synthetic */ b0(Throwable th, boolean z, int i, kotlin.u.d.g gVar) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
