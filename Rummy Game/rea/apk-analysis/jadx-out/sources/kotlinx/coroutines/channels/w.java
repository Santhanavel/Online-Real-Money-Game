package kotlinx.coroutines.channels;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface w<E> {

    /* JADX INFO: compiled from: Channel.kt */
    public static final class a {
        public static /* synthetic */ boolean a(w wVar, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return wVar.h(th);
        }
    }

    boolean h(Throwable th);

    void r(kotlin.u.c.l<? super Throwable, kotlin.q> lVar);

    Object t(E e2);

    Object u(E e2, kotlin.t.d<? super kotlin.q> dVar);

    boolean v();
}
