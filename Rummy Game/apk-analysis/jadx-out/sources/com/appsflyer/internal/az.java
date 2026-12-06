package com.appsflyer.internal;

import com.appsflyer.PurchaseHandler;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public interface az {
    ba AFInAppEventParameterName();

    ExecutorService AFInAppEventType();

    au AFKeystoreWrapper();

    by AFLogger();

    dg afDebugLog();

    aj afErrorLog();

    cm afInfoLog();

    cd afRDLog();

    o init();

    PurchaseHandler valueOf();

    bz values();
}
