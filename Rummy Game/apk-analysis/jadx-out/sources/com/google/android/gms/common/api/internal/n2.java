package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class n2 implements com.google.android.gms.tasks.a<Boolean, Void> {
    n2() {
    }

    @Override // com.google.android.gms.tasks.a
    public final /* bridge */ /* synthetic */ Void a(Task<Boolean> task) throws Exception {
        if (task.n().booleanValue()) {
            return null;
        }
        throw new ApiException(new Status(13, "listener already unregistered"));
    }
}
