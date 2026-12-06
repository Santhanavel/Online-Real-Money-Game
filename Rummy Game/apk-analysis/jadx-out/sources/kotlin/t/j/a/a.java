package kotlin.t.j.a;

import java.io.Serializable;
import kotlin.m;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements kotlin.t.d<Object>, e, Serializable {
    private final kotlin.t.d<Object> completion;

    public a(kotlin.t.d<Object> dVar) {
        this.completion = dVar;
    }

    public kotlin.t.d<q> create(kotlin.t.d<?> dVar) {
        l.e(dVar, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // kotlin.t.j.a.e
    public e getCallerFrame() {
        kotlin.t.d<Object> dVar = this.completion;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    public final kotlin.t.d<Object> getCompletion() {
        return this.completion;
    }

    @Override // kotlin.t.j.a.e
    public StackTraceElement getStackTraceElement() {
        return g.d(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    protected void releaseIntercepted() {
    }

    @Override // kotlin.t.d
    public final void resumeWith(Object obj) {
        kotlin.t.d<Object> dVar = this;
        while (true) {
            h.b(dVar);
            a aVar = (a) dVar;
            kotlin.t.d<Object> completion = aVar.getCompletion();
            l.c(completion);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == kotlin.coroutines.intrinsics.c.d()) {
                    return;
                }
                kotlin.l.a aVar2 = kotlin.l.a;
                kotlin.l.a(obj);
            } catch (Throwable th) {
                kotlin.l.a aVar3 = kotlin.l.a;
                obj = m.a(th);
                kotlin.l.a(obj);
            }
            aVar.releaseIntercepted();
            if (!(completion instanceof a)) {
                completion.resumeWith(obj);
                return;
            }
            dVar = completion;
        }
    }

    public String toString() {
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        return l.l("Continuation at ", stackTraceElement);
    }

    public kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
        l.e(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }
}
