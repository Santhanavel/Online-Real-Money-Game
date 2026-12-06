package kotlinx.coroutines.flow;

import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends kotlinx.coroutines.flow.internal.c<y<?>> {
    public long a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.t.d<? super kotlin.q> f5896b;

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(y<?> yVar) {
        if (this.a >= 0) {
            return false;
        }
        this.a = yVar.Z();
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public kotlin.t.d<kotlin.q>[] b(y<?> yVar) {
        if (r0.a()) {
            if (!(this.a >= 0)) {
                throw new AssertionError();
            }
        }
        long j = this.a;
        this.a = -1L;
        this.f5896b = null;
        return yVar.Y(j);
    }
}
