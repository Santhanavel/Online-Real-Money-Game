package com.google.firebase.iid;

import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: classes2.dex */
class s {
    private final Executor a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Pair<String, String>, Task<l>> f4708b = new u.b.a();

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
    interface a {
        Task<l> start();
    }

    s(Executor executor) {
        this.a = executor;
    }

    synchronized Task<l> a(String str, String str2, a aVar) {
        final Pair<String, String> pair = new Pair<>(str, str2);
        Task<l> task = this.f4708b.get(pair);
        if (task != null) {
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                String strValueOf = String.valueOf(pair);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 29);
                sb.append("Joining ongoing request for: ");
                sb.append(strValueOf);
                Log.d("FirebaseInstanceId", sb.toString());
            }
            return task;
        }
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf2 = String.valueOf(pair);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 24);
            sb2.append("Making new request for: ");
            sb2.append(strValueOf2);
            Log.d("FirebaseInstanceId", sb2.toString());
        }
        Task taskL = aVar.start().l(this.a, new com.google.android.gms.tasks.a(this, pair) { // from class: com.google.firebase.iid.r
            private final s a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Pair f4707b;

            {
                this.a = this;
                this.f4707b = pair;
            }

            @Override // com.google.android.gms.tasks.a
            public Object a(Task task2) throws Exception {
                this.a.b(this.f4707b, task2);
                return task2;
            }
        });
        this.f4708b.put(pair, (Task<l>) taskL);
        return taskL;
    }

    final /* synthetic */ Task b(Pair pair, Task task) throws Exception {
        synchronized (this) {
            this.f4708b.remove(pair);
        }
        return task;
    }
}
