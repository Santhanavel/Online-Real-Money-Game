package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.coroutines.c2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.f1;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public class y<T> extends kotlinx.coroutines.flow.internal.a<a0> implements u<T>, Object<T>, kotlinx.coroutines.flow.internal.o<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5991e;
    private final int f;
    private final BufferOverflow g;
    private Object[] h;
    private long i;
    private long j;
    private int k;
    private int l;

    /* JADX INFO: compiled from: SharedFlow.kt */
    private static final class a implements f1 {
        public final y<?> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f5992b;
        public final Object c;
        public final kotlin.t.d<kotlin.q> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(y<?> yVar, long j, Object obj, kotlin.t.d<? super kotlin.q> dVar) {
            this.a = yVar;
            this.f5992b = j;
            this.c = obj;
            this.d = dVar;
        }

        @Override // kotlinx.coroutines.f1
        public void dispose() {
            this.a.A(this);
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", l = {362, 369, 372}, m = "collect$suspendImpl")
    static final class c extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f5993b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f5994e;
        final /* synthetic */ y<T> f;
        int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(y<T> yVar, kotlin.t.d<? super c> dVar) {
            super(dVar);
            this.f = yVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f5994e = obj;
            this.g |= RecyclerView.UNDEFINED_DURATION;
            return y.C(this.f, null, this);
        }
    }

    public y(int i, int i2, BufferOverflow bufferOverflow) {
        this.f5991e = i;
        this.f = i2;
        this.g = bufferOverflow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(a aVar) {
        synchronized (this) {
            if (aVar.f5992b < M()) {
                return;
            }
            Object[] objArr = this.h;
            kotlin.u.d.l.c(objArr);
            if (z.f(objArr, aVar.f5992b) != aVar) {
                return;
            }
            z.g(objArr, aVar.f5992b, z.a);
            B();
            kotlin.q qVar = kotlin.q.a;
        }
    }

    private final void B() {
        if (this.f != 0 || this.l > 1) {
            Object[] objArr = this.h;
            kotlin.u.d.l.c(objArr);
            while (this.l > 0 && z.f(objArr, (M() + ((long) R())) - 1) == z.a) {
                this.l--;
                z.g(objArr, M() + ((long) R()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object C(y yVar, f fVar, kotlin.t.d dVar) throws Throwable {
        c cVar;
        y yVar2;
        Throwable th;
        a0 a0Var;
        f fVar2;
        z1 z1Var;
        f fVar3;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i = cVar.g;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                cVar.g = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                cVar = new c(yVar, dVar);
            }
        } else {
            cVar = new c(yVar, dVar);
        }
        Object obj = cVar.f5994e;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = cVar.g;
        if (i2 != 0) {
            if (i2 == 1) {
                a0Var = (a0) cVar.c;
                f fVar4 = (f) cVar.f5993b;
                y yVar3 = (y) cVar.a;
                try {
                    kotlin.m.b(obj);
                    fVar2 = fVar4;
                    yVar = yVar3;
                    try {
                        z1Var = (z1) cVar.getContext().get(z1.Q);
                        fVar3 = fVar2;
                    } catch (Throwable th2) {
                        yVar2 = yVar;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    yVar2 = yVar3;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z1 z1Var2 = (z1) cVar.d;
                a0Var = (a0) cVar.c;
                f fVar5 = (f) cVar.f5993b;
                yVar2 = (y) cVar.a;
                try {
                    kotlin.m.b(obj);
                    fVar3 = fVar5;
                    z1Var = z1Var2;
                    yVar = yVar2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            yVar2.m(a0Var);
            throw th;
        }
        kotlin.m.b(obj);
        a0 a0VarI = yVar.i();
        try {
            if (fVar instanceof h0) {
                cVar.a = yVar;
                cVar.f5993b = fVar;
                cVar.c = a0VarI;
                cVar.g = 1;
                if (((h0) fVar).a(cVar) == objD) {
                    return objD;
                }
            }
            fVar2 = fVar;
            a0Var = a0VarI;
            z1Var = (z1) cVar.getContext().get(z1.Q);
            fVar3 = fVar2;
        } catch (Throwable th5) {
            yVar2 = yVar;
            th = th5;
            a0Var = a0VarI;
        }
        while (true) {
            Object objW = yVar.W(a0Var);
            if (objW != z.a) {
                if (z1Var != null) {
                    c2.g(z1Var);
                }
                cVar.a = yVar;
                cVar.f5993b = fVar3;
                cVar.c = a0Var;
                cVar.d = z1Var;
                cVar.g = 3;
                if (fVar3.b(objW, cVar) == objD) {
                    return objD;
                }
            } else {
                cVar.a = yVar;
                cVar.f5993b = fVar3;
                cVar.c = a0Var;
                cVar.d = z1Var;
                cVar.g = 2;
                if (yVar.z(a0Var, cVar) == objD) {
                    return objD;
                }
            }
        }
    }

    private final void D(long j) {
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        if (((kotlinx.coroutines.flow.internal.a) this).f5918b != 0 && (cVarArr = ((kotlinx.coroutines.flow.internal.a) this).a) != null) {
            int i = 0;
            int length = cVarArr.length;
            while (i < length) {
                kotlinx.coroutines.flow.internal.c cVar = cVarArr[i];
                i++;
                if (cVar != null) {
                    a0 a0Var = (a0) cVar;
                    long j2 = a0Var.a;
                    if (j2 >= 0 && j2 < j) {
                        a0Var.a = j;
                    }
                }
            }
        }
        this.j = j;
    }

    private final void G() {
        Object[] objArr = this.h;
        kotlin.u.d.l.c(objArr);
        z.g(objArr, M(), null);
        this.k--;
        long jM = M() + 1;
        if (this.i < jM) {
            this.i = jM;
        }
        if (this.j < jM) {
            D(jM);
        }
        if (r0.a()) {
            if (!(M() == jM)) {
                throw new AssertionError();
            }
        }
    }

    static /* synthetic */ Object H(y yVar, Object obj, kotlin.t.d dVar) {
        Object objI;
        return (!yVar.h(obj) && (objI = yVar.I(obj, dVar)) == kotlin.coroutines.intrinsics.c.d()) ? objI : kotlin.q.a;
    }

    private final Object I(T t2, kotlin.t.d<? super kotlin.q> dVar) {
        kotlin.t.d<kotlin.q>[] dVarArrK;
        a aVar;
        kotlinx.coroutines.o oVar = new kotlinx.coroutines.o(kotlin.coroutines.intrinsics.b.c(dVar), 1);
        oVar.z();
        kotlin.t.d<kotlin.q>[] dVarArrK2 = kotlinx.coroutines.flow.internal.b.a;
        synchronized (this) {
            if (T(t2)) {
                kotlin.l.a aVar2 = kotlin.l.a;
                kotlin.q qVar = kotlin.q.a;
                kotlin.l.a(qVar);
                oVar.resumeWith(qVar);
                dVarArrK = K(dVarArrK2);
                aVar = null;
            } else {
                a aVar3 = new a(this, ((long) R()) + M(), t2, oVar);
                J(aVar3);
                this.l++;
                if (this.f == 0) {
                    dVarArrK2 = K(dVarArrK2);
                }
                dVarArrK = dVarArrK2;
                aVar = aVar3;
            }
        }
        if (aVar != null) {
            kotlinx.coroutines.q.a(oVar, aVar);
        }
        int i = 0;
        int length = dVarArrK.length;
        while (i < length) {
            kotlin.t.d<kotlin.q> dVar2 = dVarArrK[i];
            i++;
            if (dVar2 != null) {
                kotlin.l.a aVar4 = kotlin.l.a;
                kotlin.q qVar2 = kotlin.q.a;
                kotlin.l.a(qVar2);
                dVar2.resumeWith(qVar2);
            }
        }
        Object objV = oVar.v();
        if (objV == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objV == kotlin.coroutines.intrinsics.c.d() ? objV : kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Object obj) {
        int iR = R();
        Object[] objArrS = this.h;
        if (objArrS == null) {
            objArrS = S(null, 0, 2);
        } else if (iR >= objArrS.length) {
            objArrS = S(objArrS, iR, objArrS.length * 2);
        }
        z.g(objArrS, M() + ((long) iR), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.t.d<kotlin.q>[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final kotlin.t.d<kotlin.q>[] K(kotlin.t.d<kotlin.q>[] dVarArr) {
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        a0 a0Var;
        kotlin.t.d<? super kotlin.q> dVar;
        int length = dVarArr.length;
        if (((kotlinx.coroutines.flow.internal.a) this).f5918b != 0 && (cVarArr = ((kotlinx.coroutines.flow.internal.a) this).a) != null) {
            int i = 0;
            int length2 = cVarArr.length;
            while (i < length2) {
                kotlinx.coroutines.flow.internal.c cVar = cVarArr[i];
                i++;
                if (cVar != null && (dVar = (a0Var = (a0) cVar).f5896b) != null && V(a0Var) >= 0) {
                    int length3 = dVarArr.length;
                    dVarArr = dVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) dVarArr, Math.max(2, dVarArr.length * 2));
                        kotlin.u.d.l.d(objArrCopyOf, "copyOf(this, newSize)");
                        dVarArr = objArrCopyOf;
                    }
                    ((kotlin.t.d[]) dVarArr)[length] = dVar;
                    a0Var.f5896b = null;
                    length++;
                }
            }
        }
        return (kotlin.t.d[]) dVarArr;
    }

    private final long L() {
        return M() + ((long) this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long M() {
        return Math.min(this.j, this.i);
    }

    private final Object O(long j) {
        Object[] objArr = this.h;
        kotlin.u.d.l.c(objArr);
        Object objF = z.f(objArr, j);
        return objF instanceof a ? ((a) objF).c : objF;
    }

    private final long P() {
        return M() + ((long) this.k) + ((long) this.l);
    }

    private final int Q() {
        return (int) ((M() + ((long) this.k)) - this.i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int R() {
        return this.k + this.l;
    }

    private final Object[] S(Object[] objArr, int i, int i2) {
        if (!(i2 > 0)) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i2];
        this.h = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jM = M();
        for (int i3 = 0; i3 < i; i3++) {
            long j = ((long) i3) + jM;
            z.g(objArr2, j, z.f(objArr, j));
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(T t2) {
        if (n() == 0) {
            return U(t2);
        }
        if (this.k >= this.f && this.j <= this.i) {
            int i = b.a[this.g.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
        }
        J(t2);
        int i2 = this.k + 1;
        this.k = i2;
        if (i2 > this.f) {
            G();
        }
        if (Q() > this.f5991e) {
            X(this.i + 1, this.j, L(), P());
        }
        return true;
    }

    private final boolean U(T t2) {
        if (r0.a()) {
            if (!(n() == 0)) {
                throw new AssertionError();
            }
        }
        if (this.f5991e == 0) {
            return true;
        }
        J(t2);
        int i = this.k + 1;
        this.k = i;
        if (i > this.f5991e) {
            G();
        }
        this.j = M() + ((long) this.k);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long V(a0 a0Var) {
        long j = a0Var.a;
        if (j < L()) {
            return j;
        }
        if (this.f <= 0 && j <= M() && this.l != 0) {
            return j;
        }
        return -1L;
    }

    private final Object W(a0 a0Var) {
        Object obj;
        kotlin.t.d<kotlin.q>[] dVarArrY = kotlinx.coroutines.flow.internal.b.a;
        synchronized (this) {
            long jV = V(a0Var);
            if (jV < 0) {
                obj = z.a;
            } else {
                long j = a0Var.a;
                Object objO = O(jV);
                a0Var.a = jV + 1;
                dVarArrY = Y(j);
                obj = objO;
            }
        }
        int i = 0;
        int length = dVarArrY.length;
        while (i < length) {
            kotlin.t.d<kotlin.q> dVar = dVarArrY[i];
            i++;
            if (dVar != null) {
                kotlin.l.a aVar = kotlin.l.a;
                kotlin.q qVar = kotlin.q.a;
                kotlin.l.a(qVar);
                dVar.resumeWith(qVar);
            }
        }
        return obj;
    }

    private final void X(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        if (r0.a()) {
            if (!(jMin >= M())) {
                throw new AssertionError();
            }
        }
        for (long jM = M(); jM < jMin; jM = 1 + jM) {
            Object[] objArr = this.h;
            kotlin.u.d.l.c(objArr);
            z.g(objArr, jM, null);
        }
        this.i = j;
        this.j = j2;
        this.k = (int) (j3 - jMin);
        this.l = (int) (j4 - j3);
        if (r0.a()) {
            if (!(this.k >= 0)) {
                throw new AssertionError();
            }
        }
        if (r0.a()) {
            if (!(this.l >= 0)) {
                throw new AssertionError();
            }
        }
        if (r0.a()) {
            if (!(this.i <= M() + ((long) this.k))) {
                throw new AssertionError();
            }
        }
    }

    private final Object z(a0 a0Var, kotlin.t.d<? super kotlin.q> dVar) {
        kotlinx.coroutines.o oVar = new kotlinx.coroutines.o(kotlin.coroutines.intrinsics.b.c(dVar), 1);
        oVar.z();
        synchronized (this) {
            if (V(a0Var) < 0) {
                a0Var.f5896b = oVar;
                a0Var.f5896b = oVar;
            } else {
                kotlin.l.a aVar = kotlin.l.a;
                kotlin.q qVar = kotlin.q.a;
                kotlin.l.a(qVar);
                oVar.resumeWith(qVar);
            }
            kotlin.q qVar2 = kotlin.q.a;
        }
        Object objV = oVar.v();
        if (objV == kotlin.coroutines.intrinsics.c.d()) {
            kotlin.t.j.a.h.c(dVar);
        }
        return objV == kotlin.coroutines.intrinsics.c.d() ? objV : kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.a
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public a0 k() {
        return new a0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.a
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public a0[] l(int i) {
        return new a0[i];
    }

    protected final T N() {
        Object[] objArr = this.h;
        kotlin.u.d.l.c(objArr);
        return (T) z.f(objArr, (this.i + ((long) Q())) - 1);
    }

    public final kotlin.t.d<kotlin.q>[] Y(long j) {
        long j2;
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        if (r0.a()) {
            if (!(j >= this.j)) {
                throw new AssertionError();
            }
        }
        if (j > this.j) {
            return kotlinx.coroutines.flow.internal.b.a;
        }
        long jM = M();
        long j3 = ((long) this.k) + jM;
        long j4 = 1;
        if (this.f == 0 && this.l > 0) {
            j3++;
        }
        if (((kotlinx.coroutines.flow.internal.a) this).f5918b != 0 && (cVarArr = ((kotlinx.coroutines.flow.internal.a) this).a) != null) {
            int length = cVarArr.length;
            int i = 0;
            while (i < length) {
                kotlinx.coroutines.flow.internal.c cVar = cVarArr[i];
                i++;
                if (cVar != null) {
                    long j5 = ((a0) cVar).a;
                    if (j5 >= 0 && j5 < j3) {
                        j3 = j5;
                    }
                }
            }
        }
        if (r0.a()) {
            if (!(j3 >= this.j)) {
                throw new AssertionError();
            }
        }
        if (j3 <= this.j) {
            return kotlinx.coroutines.flow.internal.b.a;
        }
        long jL = L();
        int iMin = n() > 0 ? Math.min(this.l, this.f - ((int) (jL - j3))) : this.l;
        kotlin.t.d<kotlin.q>[] dVarArr = kotlinx.coroutines.flow.internal.b.a;
        long j6 = ((long) this.l) + jL;
        if (iMin > 0) {
            dVarArr = new kotlin.t.d[iMin];
            Object[] objArr = this.h;
            kotlin.u.d.l.c(objArr);
            long j7 = jL;
            int i2 = 0;
            while (true) {
                if (jL >= j6) {
                    j2 = j3;
                    break;
                }
                jL += j4;
                Object objF = z.f(objArr, jL);
                kotlinx.coroutines.internal.e0 e0Var = z.a;
                if (objF != e0Var) {
                    if (objF == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    }
                    a aVar = (a) objF;
                    j2 = j3;
                    int i3 = i2 + 1;
                    dVarArr[i2] = aVar.d;
                    z.g(objArr, jL, e0Var);
                    z.g(objArr, j7, aVar.c);
                    j7++;
                    if (i3 >= iMin) {
                        break;
                    }
                    i2 = i3;
                    j3 = j2;
                }
                j4 = 1;
            }
            jL = j7;
        } else {
            j2 = j3;
        }
        int i4 = (int) (jL - jM);
        long j8 = n() == 0 ? jL : j2;
        long jMax = Math.max(this.i, jL - ((long) Math.min(this.f5991e, i4)));
        if (this.f == 0 && jMax < j6) {
            Object[] objArr2 = this.h;
            kotlin.u.d.l.c(objArr2);
            if (kotlin.u.d.l.a(z.f(objArr2, jMax), z.a)) {
                jL++;
                jMax++;
            }
        }
        X(jMax, j8, jL, j6);
        B();
        return true ^ (dVarArr.length == 0) ? K(dVarArr) : dVarArr;
    }

    public final long Z() {
        long j = this.i;
        if (j < this.j) {
            this.j = j;
        }
        return j;
    }

    @Override // kotlinx.coroutines.flow.x, kotlinx.coroutines.flow.e
    public Object a(f<? super T> fVar, kotlin.t.d<?> dVar) {
        return C(this, fVar, dVar);
    }

    @Override // kotlinx.coroutines.flow.u, kotlinx.coroutines.flow.f
    public Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) {
        return H(this, t2, dVar);
    }

    @Override // kotlinx.coroutines.flow.x
    public List<T> c() {
        synchronized (this) {
            int iQ = Q();
            if (iQ == 0) {
                return kotlin.collections.o.i();
            }
            ArrayList arrayList = new ArrayList(iQ);
            Object[] objArr = this.h;
            kotlin.u.d.l.c(objArr);
            int i = 0;
            while (i < iQ) {
                int i2 = i + 1;
                arrayList.add(z.f(objArr, this.i + ((long) i)));
                i = i2;
            }
            return arrayList;
        }
    }

    @Override // kotlinx.coroutines.flow.internal.o
    public e<T> d(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        return z.e(this, gVar, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.u
    public void g() {
        synchronized (this) {
            X(L(), this.j, L(), P());
            kotlin.q qVar = kotlin.q.a;
        }
    }

    @Override // kotlinx.coroutines.flow.u
    public boolean h(T t2) {
        int i;
        boolean z;
        kotlin.t.d<kotlin.q>[] dVarArrK = kotlinx.coroutines.flow.internal.b.a;
        synchronized (this) {
            i = 0;
            if (T(t2)) {
                dVarArrK = K(dVarArrK);
                z = true;
            } else {
                z = false;
            }
        }
        int length = dVarArrK.length;
        while (i < length) {
            kotlin.t.d<kotlin.q> dVar = dVarArrK[i];
            i++;
            if (dVar != null) {
                kotlin.l.a aVar = kotlin.l.a;
                kotlin.q qVar = kotlin.q.a;
                kotlin.l.a(qVar);
                dVar.resumeWith(qVar);
            }
        }
        return z;
    }
}
