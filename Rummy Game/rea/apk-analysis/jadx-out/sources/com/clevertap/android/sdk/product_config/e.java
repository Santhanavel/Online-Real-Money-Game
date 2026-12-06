package com.clevertap.android.sdk.product_config;

import com.clevertap.android.sdk.n;

/* JADX INFO: compiled from: ProductConfigUtil.java */
/* JADX INFO: loaded from: classes.dex */
class e {
    static String a(n nVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(nVar != null ? nVar.d() : "");
        sb.append("[Product Config]");
        return sb.toString();
    }

    static boolean b(Object obj) {
        return (obj instanceof String) || (obj instanceof Number) || (obj instanceof Boolean);
    }
}
