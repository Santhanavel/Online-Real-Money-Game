package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.xe;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class f5 implements xe {
    final /* synthetic */ i5 a;

    f5(i5 i5Var) {
        this.a = i5Var;
    }

    @Override // com.google.android.gms.internal.measurement.xe
    public final void a(int i, String str, List list, boolean z, boolean z2) {
        c4 c4VarQ;
        int i2 = i - 1;
        if (i2 == 0) {
            c4VarQ = this.a.a.b().q();
        } else if (i2 != 1) {
            if (i2 == 3) {
                c4VarQ = this.a.a.b().v();
            } else if (i2 != 4) {
                c4VarQ = this.a.a.b().u();
            } else if (z) {
                c4VarQ = this.a.a.b().y();
            } else {
                c4VarQ = !z2 ? this.a.a.b().x() : this.a.a.b().w();
            }
        } else if (z) {
            c4VarQ = this.a.a.b().t();
        } else {
            c4VarQ = !z2 ? this.a.a.b().s() : this.a.a.b().r();
        }
        int size = list.size();
        if (size == 1) {
            c4VarQ.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            c4VarQ.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c4VarQ.a(str);
        } else {
            c4VarQ.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
