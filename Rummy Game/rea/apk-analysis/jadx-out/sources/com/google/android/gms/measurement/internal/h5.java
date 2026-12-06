package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.nc;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class h5 implements nc {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i5 f3904b;

    h5(i5 i5Var, String str) {
        this.f3904b = i5Var;
        this.a = str;
    }

    @Override // com.google.android.gms.internal.measurement.nc
    public final String a(String str) {
        Map map = (Map) this.f3904b.d.get(this.a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
