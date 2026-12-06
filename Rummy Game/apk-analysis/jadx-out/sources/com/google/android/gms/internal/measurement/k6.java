package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class k6 {
    private static final u.b.a a = new u.b.a();

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized Uri a(String str) {
        Uri uri = (Uri) a.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        a.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }
}
