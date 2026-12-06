package com.clevertap.android.sdk.product_config;

import android.content.Context;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.s;
import com.clevertap.android.sdk.u;

/* JADX INFO: compiled from: CTProductConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static CTProductConfigController a(Context context, u uVar, n nVar, com.clevertap.android.sdk.c cVar, s sVar, com.clevertap.android.sdk.d dVar) {
        String strZ = uVar.z();
        com.clevertap.android.sdk.p0.b bVar = new com.clevertap.android.sdk.p0.b(context, nVar);
        return new CTProductConfigController(context, nVar, cVar, sVar, dVar, new d(strZ, nVar, bVar), bVar);
    }
}
