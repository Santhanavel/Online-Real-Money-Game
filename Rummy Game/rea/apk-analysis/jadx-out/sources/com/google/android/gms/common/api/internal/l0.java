package com.google.android.gms.common.api.internal;

import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class l0 extends r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.google.android.gms.common.api.a.f> f3506b;
    final /* synthetic */ s0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(s0 s0Var, ArrayList<com.google.android.gms.common.api.a.f> arrayList) {
        super(s0Var, null);
        this.c = s0Var;
        this.f3506b = arrayList;
    }

    @Override // com.google.android.gms.common.api.internal.r0
    public final void a() {
        s0 s0Var = this.c;
        s0Var.a.n.p = s0.y(s0Var);
        ArrayList<com.google.android.gms.common.api.a.f> arrayList = this.f3506b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            com.google.android.gms.common.api.a.f fVar = arrayList.get(i);
            s0 s0Var2 = this.c;
            fVar.d(s0Var2.o, s0Var2.a.n.p);
        }
    }
}
