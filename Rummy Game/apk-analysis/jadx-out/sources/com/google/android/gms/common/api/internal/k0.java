package com.google.android.gms.common.api.internal;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class k0 extends r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<com.google.android.gms.common.api.a.f, h0> f3501b;
    final /* synthetic */ s0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(s0 s0Var, Map<com.google.android.gms.common.api.a.f, h0> map) {
        super(s0Var, null);
        this.c = s0Var;
        this.f3501b = map;
    }

    @Override // com.google.android.gms.common.api.internal.r0
    public final void a() {
        com.google.android.gms.common.internal.o0 o0Var = new com.google.android.gms.common.internal.o0(this.c.d);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.google.android.gms.common.api.a.f fVar : this.f3501b.keySet()) {
            if (!fVar.k() || this.f3501b.get(fVar).c) {
                arrayList2.add(fVar);
            } else {
                arrayList.add(fVar);
            }
        }
        int iB = -1;
        int i = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i < size) {
                iB = o0Var.b(this.c.c, (com.google.android.gms.common.api.a.f) arrayList.get(i));
                i++;
                if (iB != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i < size2) {
                iB = o0Var.b(this.c.c, (com.google.android.gms.common.api.a.f) arrayList2.get(i));
                i++;
                if (iB == 0) {
                    break;
                }
            }
        }
        if (iB != 0) {
            com.google.android.gms.common.b bVar = new com.google.android.gms.common.b(iB, null);
            s0 s0Var = this.c;
            s0Var.a.q(new i0(this, s0Var, bVar));
            return;
        }
        s0 s0Var2 = this.c;
        if (s0Var2.m && s0Var2.k != null) {
            s0Var2.k.t();
        }
        for (com.google.android.gms.common.api.a.f fVar2 : this.f3501b.keySet()) {
            h0 h0Var = this.f3501b.get(fVar2);
            if (!fVar2.k() || o0Var.b(this.c.c, fVar2) == 0) {
                fVar2.h(h0Var);
            } else {
                s0 s0Var3 = this.c;
                s0Var3.a.q(new j0(this, s0Var3, h0Var));
            }
        }
    }
}
