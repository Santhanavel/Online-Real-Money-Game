package com.swmansion.rnscreens;

import android.content.Context;
import androidx.appcompat.widget.Toolbar;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: CustomToolbar.kt */
/* JADX INFO: loaded from: classes3.dex */
public class b extends Toolbar {
    private final l h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, l lVar) {
        super(context);
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        kotlin.u.d.l.e(lVar, PaymentConstants.Category.CONFIG);
        this.h0 = lVar;
    }

    public final l getConfig() {
        return this.h0;
    }
}
