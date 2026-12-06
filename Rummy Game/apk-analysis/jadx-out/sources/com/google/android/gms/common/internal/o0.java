package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {
    private final SparseIntArray a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.gms.common.f f3590b;

    public o0(com.google.android.gms.common.f fVar) {
        r.k(fVar);
        this.f3590b = fVar;
    }

    public final int a(Context context, int i) {
        return this.a.get(i, -1);
    }

    public final int b(Context context, com.google.android.gms.common.api.a.f fVar) {
        r.k(context);
        r.k(fVar);
        int i = 0;
        if (!fVar.k()) {
            return 0;
        }
        int iM = fVar.m();
        int iA = a(context, iM);
        if (iA == -1) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.a.size()) {
                    i = -1;
                    break;
                }
                int iKeyAt = this.a.keyAt(i2);
                if (iKeyAt > iM && this.a.get(iKeyAt) == 0) {
                    break;
                }
                i2++;
            }
            iA = i == -1 ? this.f3590b.j(context, iM) : i;
            this.a.put(iM, iA);
        }
        return iA;
    }

    public final void c() {
        this.a.clear();
    }
}
