package com.xiaomi.push;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class dj extends ae.b {
    final /* synthetic */ Context a;

    dj(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.ae.b
    public void b() {
        ArrayList arrayList;
        synchronized (di.f298a) {
            arrayList = new ArrayList(di.f300a);
            di.f300a.clear();
        }
        di.b(this.a, arrayList);
    }
}
