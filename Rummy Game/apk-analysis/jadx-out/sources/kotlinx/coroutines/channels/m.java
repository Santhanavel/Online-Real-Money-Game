package kotlinx.coroutines.channels;

import java.util.concurrent.locks.ReentrantLock;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: ConflatedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public class m<E> extends a<E> {
    private final ReentrantLock d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f5890e;

    public m(kotlin.u.c.l<? super E, kotlin.q> lVar) {
        super(lVar);
        this.d = new ReentrantLock();
        this.f5890e = b.a;
    }

    private final UndeliveredElementException T(Object obj) {
        kotlin.u.c.l<E, kotlin.q> lVar;
        Object obj2 = this.f5890e;
        UndeliveredElementException undeliveredElementExceptionD = null;
        if (obj2 != b.a && (lVar = this.a) != null) {
            undeliveredElementExceptionD = z.d(lVar, obj2, null, 2, null);
        }
        this.f5890e = obj;
        return undeliveredElementExceptionD;
    }

    @Override // kotlinx.coroutines.channels.a
    protected boolean I(r<? super E> rVar) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            return super.I(rVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean J() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean K() {
        return this.f5890e == b.a;
    }

    @Override // kotlinx.coroutines.channels.a
    protected void M(boolean z) {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            UndeliveredElementException undeliveredElementExceptionT = T(b.a);
            kotlin.q qVar = kotlin.q.a;
            reentrantLock.unlock();
            super.M(z);
            if (undeliveredElementExceptionT != null) {
                throw undeliveredElementExceptionT;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected Object Q() {
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            if (this.f5890e == b.a) {
                Object objK = k();
                if (objK == null) {
                    objK = b.d;
                }
                return objK;
            }
            Object obj = this.f5890e;
            this.f5890e = b.a;
            kotlin.q qVar = kotlin.q.a;
            return obj;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.c
    protected String i() {
        return "(value=" + this.f5890e + ')';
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
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            l<?> lVarK = k();
            if (lVarK != null) {
                reentrantLock.unlock();
                return lVarK;
            }
            if (this.f5890e == b.a) {
                while (true) {
                    t<E> tVarC = C();
                    if (tVarC == null) {
                        break;
                    }
                    if (tVarC instanceof l) {
                        reentrantLock.unlock();
                        return tVarC;
                    }
                    e0 e0VarI = tVarC.i(e2, null);
                    if (e0VarI != null) {
                        if (r0.a()) {
                            if (!(e0VarI == kotlinx.coroutines.p.a)) {
                                throw new AssertionError();
                            }
                        }
                        kotlin.q qVar = kotlin.q.a;
                        reentrantLock.unlock();
                        tVarC.h(e2);
                        return tVarC.b();
                    }
                }
            }
            UndeliveredElementException undeliveredElementExceptionT = T(e2);
            if (undeliveredElementExceptionT != null) {
                throw undeliveredElementExceptionT;
            }
            e0 e0Var = b.f5882b;
            reentrantLock.unlock();
            return e0Var;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
