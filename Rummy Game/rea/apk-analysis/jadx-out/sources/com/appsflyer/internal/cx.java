package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFInAppEventType;

/* JADX INFO: loaded from: classes.dex */
public final class cx extends cs {
    public cx(Context context) {
        super(AFInAppEventType.PURCHASE, Boolean.TRUE, context);
    }

    @Override // com.appsflyer.internal.h
    public final h AFKeystoreWrapper(String str) {
        return super.AFKeystoreWrapper(AFInAppEventParameterName(str));
    }
}
