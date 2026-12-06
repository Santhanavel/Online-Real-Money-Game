package com.google.android.gms.internal.crash;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crash.FirebaseCrash;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements Runnable {
    private final FirebaseCrash.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3646b;
    private final com.google.android.gms.tasks.f<Void> c = new com.google.android.gms.tasks.f<>();

    c(Context context, FirebaseCrash.a aVar) {
        this.a = aVar;
        this.f3646b = context.getApplicationContext();
    }

    protected abstract String a();

    public Task<Void> b() {
        return this.c.a();
    }

    protected abstract void c(k kVar) throws RemoteException;

    protected boolean d() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            k kVarG = this.a.g();
            if (kVarG == null) {
                throw new IllegalStateException("Firebase Crash api is not available");
            }
            if (!kVarG.F() && d()) {
                throw new IllegalStateException("Firebase Crash reporting is not enabled");
            }
            c(kVarG);
            this.c.c(null);
        } catch (RemoteException | RuntimeException e2) {
            com.google.android.gms.common.util.h.a(this.f3646b, e2);
            Log.e("FirebaseCrash", a(), e2);
            this.c.b(e2);
        }
    }
}
