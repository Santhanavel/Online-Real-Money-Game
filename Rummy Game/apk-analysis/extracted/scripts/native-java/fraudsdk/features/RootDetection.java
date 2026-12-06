package com.gameskraft.fraudsdk.features;

import android.content.Context;
import com.scottyab.rootbeer.b;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RootDetection.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class RootDetection {
    private Boolean isRooted;

    public final boolean isProbablyRootedMobile(Context context) throws Exception {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        try {
            Boolean bool = this.isRooted;
            if (bool != null) {
                return bool.booleanValue();
            }
            Boolean bool2 = new b(context).n() ? Boolean.TRUE : Boolean.FALSE;
            this.isRooted = bool2;
            return bool2.booleanValue();
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }
}
