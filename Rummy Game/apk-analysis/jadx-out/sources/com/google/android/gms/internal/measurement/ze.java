package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class ze extends j {
    private final xe c;

    public ze(xe xeVar) {
        super("internal.logger");
        this.c = xeVar;
        this.f3715b.put("log", new ye(this, false, true));
        this.f3715b.put("silent", new od(this, "silent"));
        ((j) this.f3715b.get("silent")).d("log", new ye(this, true, true));
        this.f3715b.put("unmonitored", new pe(this, "unmonitored"));
        ((j) this.f3715b.get("unmonitored")).d("log", new ye(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.j
    public final q c(v4 v4Var, List list) {
        return q.G;
    }
}
