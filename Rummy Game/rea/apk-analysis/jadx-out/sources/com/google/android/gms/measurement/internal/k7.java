package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.react.views.scroll.ReactScrollViewHelper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class k7 implements bb {
    final /* synthetic */ w7 a;

    k7(w7 w7Var) {
        this.a = w7Var;
    }

    @Override // com.google.android.gms.measurement.internal.bb
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.a.s(ReactScrollViewHelper.AUTO, "_err", bundle);
        } else {
            this.a.u(ReactScrollViewHelper.AUTO, "_err", bundle, str);
            throw null;
        }
    }
}
