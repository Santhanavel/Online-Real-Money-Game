package kotlinx.coroutines.channels;

import java.util.ArrayList;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.z;

/* JADX INFO: compiled from: LinkedListChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public class n<E> extends a<E> {
    public n(kotlin.u.c.l<? super E, kotlin.q> lVar) {
        super(lVar);
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean J() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean K() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.a
    protected void N(Object obj, l<?> lVar) {
        UndeliveredElementException undeliveredElementExceptionC = null;
        if (obj != null) {
            if (!(obj instanceof ArrayList)) {
                v vVar = (v) obj;
                if (vVar instanceof c.a) {
                    kotlin.u.c.l<E, kotlin.q> lVar2 = this.a;
                    if (lVar2 != null) {
                        undeliveredElementExceptionC = z.c(lVar2, ((c.a) vVar).d, null);
                    }
                } else {
                    vVar.E(lVar);
                }
            } else {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                }
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    UndeliveredElementException undeliveredElementExceptionC2 = null;
                    while (true) {
                        int i = size - 1;
                        v vVar2 = (v) arrayList.get(size);
                        if (vVar2 instanceof c.a) {
                            kotlin.u.c.l<E, kotlin.q> lVar3 = this.a;
                            undeliveredElementExceptionC2 = lVar3 == null ? null : z.c(lVar3, ((c.a) vVar2).d, undeliveredElementExceptionC2);
                        } else {
                            vVar2.E(lVar);
                        }
                        if (i < 0) {
                            break;
                        } else {
                            size = i;
                        }
                    }
                    undeliveredElementExceptionC = undeliveredElementExceptionC2;
                }
            }
        }
        if (undeliveredElementExceptionC != null) {
            throw undeliveredElementExceptionC;
        }
    }

    @Override // kotlinx.coroutines.channels.c
    protected final boolean s() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.c
    protected final boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.c
    protected Object y(E e2) {
        t<?> tVarA;
        do {
            Object objY = super.y(e2);
            e0 e0Var = b.f5882b;
            if (objY == e0Var) {
                return e0Var;
            }
            if (objY != b.c) {
                if (objY instanceof l) {
                    return objY;
                }
                throw new IllegalStateException(kotlin.u.d.l.l("Invalid offerInternal result ", objY).toString());
            }
            tVarA = A(e2);
            if (tVarA == null) {
                return b.f5882b;
            }
        } while (!(tVarA instanceof l));
        return tVarA;
    }
}
