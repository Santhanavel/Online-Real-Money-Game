package com.google.firebase.crashlytics.h.h;

import android.os.Bundle;

/* JADX INFO: compiled from: CrashlyticsOriginAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements a {
    private final com.google.firebase.analytics.a.a a;

    public e(com.google.firebase.analytics.a.a aVar) {
        this.a = aVar;
    }

    @Override // com.google.firebase.crashlytics.h.h.a
    public void a(String str, Bundle bundle) {
        this.a.c("clx", str, bundle);
    }
}
