package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.R$bool;
import androidx.work.WorkerParameters;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.m;
import androidx.work.n;
import androidx.work.o;
import androidx.work.p;
import androidx.work.s;
import androidx.work.t;
import androidx.work.u;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: WorkManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends t {
    private static j j;
    private static j k;
    private static final Object l;
    private Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.a f1797b;
    private WorkDatabase c;
    private androidx.work.impl.utils.p.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<e> f1798e;
    private d f;
    private androidx.work.impl.utils.e g;
    private boolean h;
    private BroadcastReceiver.PendingResult i;

    static {
        m.f("WorkManagerImpl");
        j = null;
        k = null;
        l = new Object();
    }

    public j(Context context, androidx.work.a aVar, androidx.work.impl.utils.p.a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(R$bool.workmanager_test_configuration));
    }

    public static void k(Context context, androidx.work.a aVar) {
        synchronized (l) {
            if (j != null && k != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
            if (j == null) {
                Context applicationContext = context.getApplicationContext();
                if (k == null) {
                    k = new j(applicationContext, aVar, new androidx.work.impl.utils.p.b(aVar.l()));
                }
                j = k;
            }
        }
    }

    @Deprecated
    public static j r() {
        synchronized (l) {
            if (j != null) {
                return j;
            }
            return k;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static j s(Context context) {
        j jVarR;
        synchronized (l) {
            jVarR = r();
            if (jVarR == null) {
                Context applicationContext = context.getApplicationContext();
                if (!(applicationContext instanceof androidx.work.a.c)) {
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
                k(applicationContext, ((androidx.work.a.c) applicationContext).a());
                jVarR = s(applicationContext);
            }
        }
        return jVarR;
    }

    private void y(Context context, androidx.work.a aVar, androidx.work.impl.utils.p.a aVar2, WorkDatabase workDatabase, List<e> list, d dVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f1797b = aVar;
        this.d = aVar2;
        this.c = workDatabase;
        this.f1798e = list;
        this.f = dVar;
        this.g = new androidx.work.impl.utils.e(workDatabase);
        this.h = false;
        if (Build.VERSION.SDK_INT >= 24 && applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.d.b(new ForceStopRunnable(applicationContext, this));
    }

    public void A() {
        if (Build.VERSION.SDK_INT >= 23) {
            androidx.work.impl.background.systemjob.b.b(p());
        }
        w().J().v();
        f.b(q(), w(), v());
    }

    public void B(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (l) {
            this.i = pendingResult;
            if (this.h) {
                pendingResult.finish();
                this.i = null;
            }
        }
    }

    public void C(String str) {
        D(str, null);
    }

    public void D(String str, WorkerParameters.a aVar) {
        this.d.b(new androidx.work.impl.utils.i(this, str, aVar));
    }

    public void E(String str) {
        this.d.b(new androidx.work.impl.utils.j(this, str, true));
    }

    public void F(String str) {
        this.d.b(new androidx.work.impl.utils.j(this, str, false));
    }

    @Override // androidx.work.t
    public s b(List<n> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
        }
        return new g(this, list);
    }

    @Override // androidx.work.t
    public o c(String str) {
        androidx.work.impl.utils.a aVarD = androidx.work.impl.utils.a.d(str, this);
        this.d.b(aVarD);
        return aVarD.e();
    }

    @Override // androidx.work.t
    public o d(String str) {
        androidx.work.impl.utils.a aVarC = androidx.work.impl.utils.a.c(str, this, true);
        this.d.b(aVarC);
        return aVarC.e();
    }

    @Override // androidx.work.t
    public o f(List<? extends u> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new g(this, list).a();
    }

    @Override // androidx.work.t
    public o g(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, p pVar) {
        return o(str, existingPeriodicWorkPolicy, pVar).a();
    }

    @Override // androidx.work.t
    public o i(String str, ExistingWorkPolicy existingWorkPolicy, List<n> list) {
        return new g(this, str, existingWorkPolicy, list).a();
    }

    @Override // androidx.work.t
    public o l() {
        androidx.work.impl.utils.g gVar = new androidx.work.impl.utils.g(this);
        this.d.b(gVar);
        return gVar.a();
    }

    public o m(UUID uuid) {
        androidx.work.impl.utils.a aVarB = androidx.work.impl.utils.a.b(uuid, this);
        this.d.b(aVarB);
        return aVarB.e();
    }

    public List<e> n(Context context, androidx.work.a aVar, androidx.work.impl.utils.p.a aVar2) {
        return Arrays.asList(f.a(context, this), new androidx.work.impl.l.a.b(context, aVar, aVar2, this));
    }

    public g o(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, p pVar) {
        return new g(this, str, existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP ? ExistingWorkPolicy.KEEP : ExistingWorkPolicy.REPLACE, Collections.singletonList(pVar));
    }

    public Context p() {
        return this.a;
    }

    public androidx.work.a q() {
        return this.f1797b;
    }

    public androidx.work.impl.utils.e t() {
        return this.g;
    }

    public d u() {
        return this.f;
    }

    public List<e> v() {
        return this.f1798e;
    }

    public WorkDatabase w() {
        return this.c;
    }

    public androidx.work.impl.utils.p.a x() {
        return this.d;
    }

    public void z() {
        synchronized (l) {
            this.h = true;
            if (this.i != null) {
                this.i.finish();
                this.i = null;
            }
        }
    }

    public j(Context context, androidx.work.a aVar, androidx.work.impl.utils.p.a aVar2, boolean z) {
        this(context, aVar, aVar2, WorkDatabase.A(context.getApplicationContext(), aVar2.c(), z));
    }

    public j(Context context, androidx.work.a aVar, androidx.work.impl.utils.p.a aVar2, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        m.e(new m.a(aVar.j()));
        List<e> listN = n(applicationContext, aVar, aVar2);
        y(context, aVar, aVar2, workDatabase, listN, new d(context, aVar, aVar2, workDatabase, listN));
    }
}
