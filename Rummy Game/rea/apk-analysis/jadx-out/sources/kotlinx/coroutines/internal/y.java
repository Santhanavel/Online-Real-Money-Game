package kotlinx.coroutines.internal;

import kotlinx.coroutines.f1;
import kotlinx.coroutines.k2;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
final class y extends k2 implements x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Throwable f6021b;
    private final String c;

    public y(Throwable th, String str) {
        this.f6021b = th;
        this.c = str;
    }

    private final Void m0() {
        String strL;
        if (this.f6021b == null) {
            x.d();
            throw null;
        }
        String str = this.c;
        String str2 = "";
        if (str != null && (strL = kotlin.u.d.l.l(". ", str)) != null) {
            str2 = strL;
        }
        throw new IllegalStateException(kotlin.u.d.l.l("Module with the Main dispatcher had failed to initialize", str2), this.f6021b);
    }

    @Override // kotlinx.coroutines.i0
    public /* bridge */ /* synthetic */ void N(kotlin.t.g gVar, Runnable runnable) {
        j0(gVar, runnable);
        throw null;
    }

    @Override // kotlinx.coroutines.i0
    public boolean W(kotlin.t.g gVar) {
        m0();
        throw null;
    }

    @Override // kotlinx.coroutines.k2, kotlinx.coroutines.i0
    public kotlinx.coroutines.i0 Y(int i) {
        m0();
        throw null;
    }

    @Override // kotlinx.coroutines.k2
    public k2 a0() {
        return this;
    }

    @Override // kotlinx.coroutines.x0
    public /* bridge */ /* synthetic */ void g(long j, kotlinx.coroutines.n nVar) {
        r0(j, nVar);
        throw null;
    }

    public Void j0(kotlin.t.g gVar, Runnable runnable) {
        m0();
        throw null;
    }

    public Void r0(long j, kotlinx.coroutines.n<? super kotlin.q> nVar) {
        m0();
        throw null;
    }

    @Override // kotlinx.coroutines.k2, kotlinx.coroutines.i0
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Dispatchers.Main[missing");
        Throwable th = this.f6021b;
        sb.append(th != null ? kotlin.u.d.l.l(", cause=", th) : "");
        sb.append(']');
        return sb.toString();
    }

    @Override // kotlinx.coroutines.x0
    public f1 y(long j, Runnable runnable, kotlin.t.g gVar) {
        m0();
        throw null;
    }
}
