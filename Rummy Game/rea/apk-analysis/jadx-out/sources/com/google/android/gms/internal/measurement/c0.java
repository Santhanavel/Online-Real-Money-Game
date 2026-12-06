package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class c0 implements Comparator {
    final /* synthetic */ j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ v4 f3673b;

    c0(j jVar, v4 v4Var) {
        this.a = jVar;
        this.f3673b = v4Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        q qVar = (q) obj;
        q qVar2 = (q) obj2;
        j jVar = this.a;
        v4 v4Var = this.f3673b;
        if (qVar instanceof v) {
            return !(qVar2 instanceof v) ? 1 : 0;
        }
        if (qVar2 instanceof v) {
            return -1;
        }
        return jVar == null ? qVar.h().compareTo(qVar2.h()) : (int) v5.a(jVar.c(v4Var, Arrays.asList(qVar, qVar2)).g().doubleValue());
    }
}
