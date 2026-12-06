package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.IntentSender;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class ResolvableApiException extends ApiException {
    public ResolvableApiException(Status status) {
        super(status);
    }

    public void c(Activity activity, int i) throws IntentSender.SendIntentException {
        a().i0(activity, i);
    }
}
