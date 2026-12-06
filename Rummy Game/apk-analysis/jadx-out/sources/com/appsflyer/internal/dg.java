package com.appsflyer.internal;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dg {
    public final List<dc> AFKeystoreWrapper = new ArrayList();

    public final synchronized dc[] AFInAppEventParameterName() {
        return (dc[]) this.AFKeystoreWrapper.toArray(new dc[0]);
    }

    public final synchronized void values(dc dcVar) {
        this.AFKeystoreWrapper.add(dcVar);
    }
}
