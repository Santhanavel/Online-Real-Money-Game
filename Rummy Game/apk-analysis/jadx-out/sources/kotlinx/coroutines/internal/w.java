package kotlinx.coroutines.internal;

import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.k2;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public static final w a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f6020b = f0.e("kotlinx.coroutines.fast.service.loader", true);
    public static final k2 c = a.a();

    private w() {
    }

    private final k2 a() {
        Object next;
        try {
            List<v> listC = f6020b ? l.a.c() : kotlin.y.j.j(kotlin.y.h.a(defpackage.a.b()));
            Iterator<T> it = listC.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int loadPriority = ((v) next).getLoadPriority();
                    do {
                        Object next2 = it.next();
                        int loadPriority2 = ((v) next2).getLoadPriority();
                        if (loadPriority < loadPriority2) {
                            next = next2;
                            loadPriority = loadPriority2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            v vVar = (v) next;
            k2 k2VarE = vVar == null ? null : x.e(vVar, listC);
            return k2VarE == null ? x.b(null, null, 3, null) : k2VarE;
        } catch (Throwable th) {
            return x.b(th, null, 2, null);
        }
    }
}
