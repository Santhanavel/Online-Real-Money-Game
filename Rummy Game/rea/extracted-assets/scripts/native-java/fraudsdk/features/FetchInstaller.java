package com.gameskraft.fraudsdk.features;

import android.content.Context;
import android.os.Build;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FetchInstaller.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class FetchInstaller {
    public final String getInstaller(Context context) throws Exception {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        try {
            return Build.VERSION.SDK_INT > 29 ? context.getPackageManager().getInstallSourceInfo(context.getPackageName()).toString() : context.getPackageManager().getInstallerPackageName(context.getPackageName());
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }
}
