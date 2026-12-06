package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: WithinAppServiceBinder.java */
/* JADX INFO: loaded from: classes2.dex */
class h1 extends Binder {
    private final a a;

    /* JADX INFO: compiled from: WithinAppServiceBinder.java */
    interface a {
        Task<Void> a(Intent intent);
    }

    h1(a aVar) {
        this.a = aVar;
    }

    void b(final i1.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "service received new intent via bind strategy");
        }
        this.a.a(aVar.a).c(d0.a, new OnCompleteListener() { // from class: com.google.firebase.messaging.a0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                aVar.b();
            }
        });
    }
}
