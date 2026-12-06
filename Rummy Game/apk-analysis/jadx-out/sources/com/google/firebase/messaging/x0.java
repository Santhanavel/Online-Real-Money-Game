package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestDeduplicator.java */
/* JADX INFO: loaded from: classes2.dex */
class x0 {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Task<String>> f4797b = new u.b.a();

    /* JADX INFO: compiled from: RequestDeduplicator.java */
    interface a {
        Task<String> start();
    }

    x0(Executor executor) {
        this.a = executor;
    }

    synchronized Task<String> a(final String str, a aVar) {
        Task<String> task = this.f4797b.get(str);
        if (task != null) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + str);
            }
            return task;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Making new request for: " + str);
        }
        Task taskL = aVar.start().l(this.a, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.messaging.x
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task2) {
                return this.a.b(str, task2);
            }
        });
        this.f4797b.put(str, (Task<String>) taskL);
        return taskL;
    }

    public /* synthetic */ Task b(String str, Task task) throws Exception {
        synchronized (this) {
            this.f4797b.remove(str);
        }
        return task;
    }
}
