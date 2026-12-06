package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class m extends k<List<String>> {
    final /* synthetic */ p c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(p pVar, com.google.android.play.core.tasks.p<List<String>> pVar2) {
        super(pVar, pVar2);
        this.c = pVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.assetpacks.k, com.google.android.play.core.internal.s1
    public final void B1(List<Bundle> list) {
        super.B1(list);
        this.a.e((T) p.u(this.c, list));
    }
}
