package com.google.android.gms.common.api;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class AvailabilityException extends Exception {
    private final u.b.a<com.google.android.gms.common.api.internal.b<?>, com.google.android.gms.common.b> a;

    public AvailabilityException(u.b.a<com.google.android.gms.common.api.internal.b<?>, com.google.android.gms.common.b> aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (com.google.android.gms.common.api.internal.b<?> bVar : this.a.keySet()) {
            com.google.android.gms.common.b bVar2 = this.a.get(bVar);
            com.google.android.gms.common.internal.r.k(bVar2);
            com.google.android.gms.common.b bVar3 = bVar2;
            z &= !bVar3.a0();
            String strB = bVar.b();
            String strValueOf = String.valueOf(bVar3);
            StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 2 + String.valueOf(strValueOf).length());
            sb.append(strB);
            sb.append(": ");
            sb.append(strValueOf);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        if (z) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }
}
