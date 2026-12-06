package com.facebook.react.devsupport.interfaces;

import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes2.dex */
public enum ErrorType {
    JS(PaymentConstants.Category.JS),
    NATIVE("Native");

    private final String name;

    ErrorType(String str) {
        this.name = str;
    }

    public String getName() {
        return this.name;
    }
}
