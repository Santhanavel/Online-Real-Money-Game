package org.webrtc;

import android.content.Context;

/* JADX INFO: compiled from: ContextUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class i0 {
    private static Context a;

    @Deprecated
    public static Context a() {
        return a;
    }

    public static void b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Application context cannot be null for ContextUtils.initialize.");
        }
        a = context;
    }
}
