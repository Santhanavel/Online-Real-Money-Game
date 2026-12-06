package com.fingerprintjs.android.fingerprint.info_providers;

import com.facebook.react.modules.appstate.AppStateModule;

/* JADX INFO: compiled from: DeviceSecurityInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class n {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(int i) {
        if (i == 0) {
            return "unsupported";
        }
        if (i == 1) {
            return "inactive";
        }
        if (i == 2) {
            return "activating";
        }
        if (i != 3) {
            return i != 5 ? "" : "active_per_user";
        }
        return AppStateModule.APP_STATE_ACTIVE;
    }
}
