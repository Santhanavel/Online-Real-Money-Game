package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class u {
    public static void a(Status status, com.google.android.gms.tasks.f<Void> fVar) {
        b(status, null, fVar);
    }

    public static <TResult> void b(Status status, TResult tresult, com.google.android.gms.tasks.f<TResult> fVar) {
        if (status.a0()) {
            fVar.c(tresult);
        } else {
            fVar.b(new ApiException(status));
        }
    }

    @Deprecated
    public static Task<Void> c(Task<Boolean> task) {
        return task.j(new n2());
    }
}
