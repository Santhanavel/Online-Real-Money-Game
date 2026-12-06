package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: CoroutineStart.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum CoroutineStart {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    /* JADX INFO: compiled from: CoroutineStart.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CoroutineStart.values().length];
            iArr[CoroutineStart.DEFAULT.ordinal()] = 1;
            iArr[CoroutineStart.ATOMIC.ordinal()] = 2;
            iArr[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
            iArr[CoroutineStart.LAZY.ordinal()] = 4;
            a = iArr;
        }
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public final <T> void invoke(kotlin.u.c.l<? super kotlin.t.d<? super T>, ? extends Object> lVar, kotlin.t.d<? super T> dVar) throws Throwable {
        int i = a.a[ordinal()];
        if (i == 1) {
            kotlinx.coroutines.f3.a.c(lVar, dVar);
            return;
        }
        if (i == 2) {
            kotlin.t.f.a(lVar, dVar);
        } else if (i == 3) {
            kotlinx.coroutines.f3.b.a(lVar, dVar);
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }

    public final <R, T> void invoke(kotlin.u.c.p<? super R, ? super kotlin.t.d<? super T>, ? extends Object> pVar, R r, kotlin.t.d<? super T> dVar) throws Throwable {
        int i = a.a[ordinal()];
        if (i == 1) {
            kotlinx.coroutines.f3.a.e(pVar, r, dVar, null, 4, null);
            return;
        }
        if (i == 2) {
            kotlin.t.f.b(pVar, r, dVar);
        } else if (i == 3) {
            kotlinx.coroutines.f3.b.b(pVar, r, dVar);
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
