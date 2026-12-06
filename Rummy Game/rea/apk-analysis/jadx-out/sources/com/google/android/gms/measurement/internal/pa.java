package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class pa implements bb {
    final /* synthetic */ ua a;

    pa(ua uaVar) {
        this.a = uaVar;
    }

    @Override // com.google.android.gms.measurement.internal.bb
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.a.a().z(new oa(this, str, "_err", bundle));
            return;
        }
        ua uaVar = this.a;
        if (uaVar.l != null) {
            uaVar.l.b().r().b("AppId not known when logging event", "_err");
        }
    }
}
