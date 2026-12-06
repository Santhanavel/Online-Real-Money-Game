package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class v1<T> implements OnCompleteListener<T> {
    private final g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3533b;
    private final b<?> c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3534e;

    v1(g gVar, int i, b<?> bVar, long j, long j2, String str, String str2) {
        this.a = gVar;
        this.f3533b = i;
        this.c = bVar;
        this.d = j;
        this.f3534e = j2;
    }

    static <T> v1<T> a(g gVar, int i, b<?> bVar) {
        boolean zT;
        if (!gVar.g()) {
            return null;
        }
        com.google.android.gms.common.internal.t tVarA = com.google.android.gms.common.internal.s.b().a();
        if (tVarA == null) {
            zT = true;
        } else {
            if (!tVarA.L()) {
                return null;
            }
            zT = tVarA.T();
            j1 j1VarX = gVar.x(bVar);
            if (j1VarX != null) {
                if (!(j1VarX.v() instanceof com.google.android.gms.common.internal.c)) {
                    return null;
                }
                com.google.android.gms.common.internal.c cVar = (com.google.android.gms.common.internal.c) j1VarX.v();
                if (cVar.N() && !cVar.f()) {
                    com.google.android.gms.common.internal.f fVarB = b(j1VarX, cVar, i);
                    if (fVarB == null) {
                        return null;
                    }
                    j1VarX.H();
                    zT = fVarB.a0();
                }
            }
        }
        return new v1<>(gVar, i, bVar, zT ? System.currentTimeMillis() : 0L, zT ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static com.google.android.gms.common.internal.f b(j1<?> j1Var, com.google.android.gms.common.internal.c<?> cVar, int i) {
        int[] iArrH;
        int[] iArrL;
        com.google.android.gms.common.internal.f fVarL = cVar.L();
        if (fVarL == null || !fVarL.T() || ((iArrH = fVarL.H()) != null ? !com.google.android.gms.common.util.b.b(iArrH, i) : !((iArrL = fVarL.L()) == null || !com.google.android.gms.common.util.b.b(iArrL, i))) || j1Var.s() >= fVarL.G()) {
            return null;
        }
        return fVarL;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<T> task) {
        j1 j1VarX;
        int iA0;
        int i;
        int i2;
        int i3;
        int iG;
        long j;
        long jCurrentTimeMillis;
        int iElapsedRealtime;
        if (this.a.g()) {
            com.google.android.gms.common.internal.t tVarA = com.google.android.gms.common.internal.s.b().a();
            if ((tVarA == null || tVarA.L()) && (j1VarX = this.a.x(this.c)) != null && (j1VarX.v() instanceof com.google.android.gms.common.internal.c)) {
                com.google.android.gms.common.internal.c cVar = (com.google.android.gms.common.internal.c) j1VarX.v();
                boolean zT = this.d > 0;
                int iD = cVar.D();
                if (tVarA != null) {
                    zT &= tVarA.T();
                    int iG2 = tVarA.G();
                    int iH = tVarA.H();
                    iA0 = tVarA.a0();
                    if (cVar.N() && !cVar.f()) {
                        com.google.android.gms.common.internal.f fVarB = b(j1VarX, cVar, this.f3533b);
                        if (fVarB == null) {
                            return;
                        }
                        boolean z = fVarB.a0() && this.d > 0;
                        iH = fVarB.G();
                        zT = z;
                    }
                    i = iG2;
                    i2 = iH;
                } else {
                    iA0 = 0;
                    i = 5000;
                    i2 = 100;
                }
                g gVar = this.a;
                if (task.r()) {
                    i3 = 0;
                    iG = 0;
                } else {
                    if (task.p()) {
                        i3 = 100;
                    } else {
                        Exception excM = task.m();
                        if (excM instanceof ApiException) {
                            Status statusA = ((ApiException) excM).a();
                            int iH2 = statusA.H();
                            com.google.android.gms.common.b bVarG = statusA.G();
                            iG = bVarG == null ? -1 : bVarG.G();
                            i3 = iH2;
                        } else {
                            i3 = 101;
                        }
                    }
                    iG = -1;
                }
                if (zT) {
                    long j2 = this.d;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j = j2;
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f3534e);
                } else {
                    j = 0;
                    jCurrentTimeMillis = 0;
                    iElapsedRealtime = -1;
                }
                gVar.I(new com.google.android.gms.common.internal.o(this.f3533b, i3, iG, j, jCurrentTimeMillis, null, null, iD, iElapsedRealtime), iA0, i, i2);
            }
        }
    }
}
