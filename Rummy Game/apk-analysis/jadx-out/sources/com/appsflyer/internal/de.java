package com.appsflyer.internal;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class de extends dc {
    de(String str, String str2, Runnable runnable) {
        super(str, str2, runnable);
    }

    final void values(Context context, as<Map<String, Object>> asVar) {
        ab.AFKeystoreWrapper();
        if (ab.values(ab.values(context), false) > 0 || !asVar.AFInAppEventParameterName()) {
            return;
        }
        asVar.valueOf.AFInAppEventType().execute(asVar.AFInAppEventParameterName);
        this.afErrorLog = System.currentTimeMillis();
        this.AFKeystoreWrapper = dc.d.STARTED;
        addObserver(new dc.AnonymousClass1());
    }
}
