package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class o6 extends u6 {
    o6(r6 r6Var, String str, Boolean bool, boolean z) {
        super(r6Var, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.u6
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        if (u5.c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (u5.d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.c() + ": " + ((String) obj));
        return null;
    }
}
