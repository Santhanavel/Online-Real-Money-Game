package kotlinx.coroutines.channels;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.z;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: ArrayChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public class d<E> extends kotlinx.coroutines.channels.a<E> {
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BufferOverflow f5885e;
    private final ReentrantLock f;
    private Object[] g;
    private int h;
    private volatile /* synthetic */ int size;

    /* JADX INFO: compiled from: ArrayChannel.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            a = iArr;
        }
    }

    public d(int i, BufferOverflow bufferOverflow, kotlin.u.c.l<? super E, kotlin.q> lVar) {
        super(lVar);
        this.d = i;
        this.f5885e = bufferOverflow;
        if (!(i >= 1)) {
            throw new IllegalArgumentException(("ArrayChannel capacity must be at least 1, but " + this.d + " was specified").toString());
        }
        this.f = new ReentrantLock();
        Object[] objArr = new Object[Math.min(this.d, 8)];
        kotlin.collections.i.j(objArr, b.a, 0, 0, 6, null);
        this.g = objArr;
        this.size = 0;
    }

    private final void T(int i, E e2) {
        if (i < this.d) {
            U(i);
            Object[] objArr = this.g;
            objArr[(this.h + i) % objArr.length] = e2;
            return;
        }
        if (r0.a()) {
            if (!(this.f5885e == BufferOverflow.DROP_OLDEST)) {
                throw new AssertionError();
            }
        }
        Object[] objArr2 = this.g;
        int i2 = this.h;
        objArr2[i2 % objArr2.length] = null;
        objArr2[(i + i2) % objArr2.length] = e2;
        this.h = (i2 + 1) % objArr2.length;
    }

    private final void U(int i) {
        Object[] objArr = this.g;
        if (i >= objArr.length) {
            int iMin = Math.min(objArr.length * 2, this.d);
            Object[] objArr2 = new Object[iMin];
            for (int i2 = 0; i2 < i; i2++) {
                Object[] objArr3 = this.g;
                objArr2[i2] = objArr3[(this.h + i2) % objArr3.length];
            }
            kotlin.collections.i.i(objArr2, b.a, i, iMin);
            this.g = objArr2;
            this.h = 0;
        }
    }

    private final e0 V(int i) {
        if (i < this.d) {
            this.size = i + 1;
            return null;
        }
        int i2 = a.a[this.f5885e.ordinal()];
        if (i2 == 1) {
            return b.c;
        }
        if (i2 == 2) {
            return b.f5882b;
        }
        if (i2 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // kotlinx.coroutines.channels.a
    protected boolean I(r<? super E> rVar) {
        ReentrantLock reentrantLock = this.f;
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
        return this.size == 0;
    }

    @Override // kotlinx.coroutines.channels.a
    public boolean L() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.L();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected void M(boolean z) {
        kotlin.u.c.l<E, kotlin.q> lVar = this.a;
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            UndeliveredElementException undeliveredElementExceptionC = null;
            int i2 = 0;
            while (i2 < i) {
                i2++;
                Object obj = this.g[this.h];
                if (lVar != null && obj != b.a) {
                    undeliveredElementExceptionC = z.c(lVar, obj, undeliveredElementExceptionC);
                }
                this.g[this.h] = b.a;
                this.h = (this.h + 1) % this.g.length;
            }
            this.size = 0;
            kotlin.q qVar = kotlin.q.a;
            reentrantLock.unlock();
            super.M(z);
            if (undeliveredElementExceptionC != null) {
                throw undeliveredElementExceptionC;
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected Object Q() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (i == 0) {
                Object objK = k();
                if (objK == null) {
                    objK = b.d;
                }
                reentrantLock.unlock();
                return objK;
            }
            Object obj = this.g[this.h];
            v vVar = null;
            this.g[this.h] = null;
            this.size = i - 1;
            Object objD = b.d;
            boolean z = false;
            if (i == this.d) {
                v vVar2 = null;
                while (true) {
                    v vVarD = D();
                    if (vVarD == null) {
                        vVar = vVar2;
                        break;
                    }
                    e0 e0VarF = vVarD.F(null);
                    if (e0VarF != null) {
                        if (r0.a()) {
                            if (!(e0VarF == kotlinx.coroutines.p.a)) {
                                throw new AssertionError();
                            }
                        }
                        objD = vVarD.D();
                        vVar = vVarD;
                        z = true;
                        break;
                    }
                    vVarD.G();
                    vVar2 = vVarD;
                }
            }
            if (objD != b.d && !(objD instanceof l)) {
                this.size = i;
                this.g[(this.h + i) % this.g.length] = objD;
            }
            this.h = (this.h + 1) % this.g.length;
            kotlin.q qVar = kotlin.q.a;
            reentrantLock.unlock();
            if (z) {
                kotlin.u.d.l.c(vVar);
                vVar.C();
            }
            return obj;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.c
    protected Object f(v vVar) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            return super.f(vVar);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlinx.coroutines.channels.c
    protected String i() {
        return "(buffer:capacity=" + this.d + ",size=" + this.size + ')';
    }

    @Override // kotlinx.coroutines.channels.c
    protected final boolean s() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.c
    protected final boolean w() {
        return this.size == this.d && this.f5885e == BufferOverflow.SUSPEND;
    }

    @Override // kotlinx.coroutines.channels.c
    protected Object y(E e2) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            int i = this.size;
            l<?> lVarK = k();
            if (lVarK != null) {
                reentrantLock.unlock();
                return lVarK;
            }
            e0 e0VarV = V(i);
            if (e0VarV != null) {
                reentrantLock.unlock();
                return e0VarV;
            }
            if (i == 0) {
                while (true) {
                    t<E> tVarC = C();
                    if (tVarC == null) {
                        break;
                    }
                    if (tVarC instanceof l) {
                        this.size = i;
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
                        this.size = i;
                        kotlin.q qVar = kotlin.q.a;
                        reentrantLock.unlock();
                        tVarC.h(e2);
                        return tVarC.b();
                    }
                }
            }
            T(i, e2);
            e0 e0Var = b.f5882b;
            reentrantLock.unlock();
            return e0Var;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
