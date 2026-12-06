package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.p;
import com.google.firebase.crashlytics.internal.common.v;
import com.google.firebase.crashlytics.internal.common.w;
import com.google.firebase.crashlytics.internal.common.y;
import com.google.firebase.h;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class FirebaseCrashlytics {
    final p a;

    class a implements com.google.android.gms.tasks.a<Void, Object> {
        a() {
        }

        @Override // com.google.android.gms.tasks.a
        public Object a(Task<Void> task) throws Exception {
            if (task.r()) {
                return null;
            }
            com.google.firebase.crashlytics.h.f.f().e("Error fetching settings.", task.m());
            return null;
        }
    }

    class b implements Callable<Void> {
        final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f4472b;
        final /* synthetic */ com.google.firebase.crashlytics.internal.settings.e c;

        b(boolean z, p pVar, com.google.firebase.crashlytics.internal.settings.e eVar) {
            this.a = z;
            this.f4472b = pVar;
            this.c = eVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (!this.a) {
                return null;
            }
            this.f4472b.j(this.c);
            return null;
        }
    }

    private FirebaseCrashlytics(p pVar) {
        this.a = pVar;
    }

    static FirebaseCrashlytics a(h hVar, com.google.firebase.installations.h hVar2, com.google.firebase.m.a<com.google.firebase.crashlytics.h.c> aVar, com.google.firebase.m.a<com.google.firebase.analytics.a.a> aVar2) {
        Context contextJ = hVar.j();
        String packageName = contextJ.getPackageName();
        com.google.firebase.crashlytics.h.f.f().g("Initializing Firebase Crashlytics " + p.l() + " for " + packageName);
        com.google.firebase.crashlytics.h.l.f fVar = new com.google.firebase.crashlytics.h.l.f(contextJ);
        v vVar = new v(hVar);
        y yVar = new y(contextJ, packageName, hVar2, vVar);
        com.google.firebase.crashlytics.h.d dVar = new com.google.firebase.crashlytics.h.d(aVar);
        e eVar = new e(aVar2);
        p pVar = new p(hVar, yVar, dVar, vVar, eVar.b(), eVar.a(), fVar, w.c("Crashlytics Exception Handler"));
        String strC = hVar.o().c();
        String strN = CommonUtils.n(contextJ);
        com.google.firebase.crashlytics.h.f.f().b("Mapping file ID is: " + strN);
        try {
            com.google.firebase.crashlytics.internal.common.h hVarA = com.google.firebase.crashlytics.internal.common.h.a(contextJ, yVar, strC, strN, new com.google.firebase.crashlytics.h.e(contextJ));
            com.google.firebase.crashlytics.h.f.f().i("Installer package name is: " + hVarA.c);
            ExecutorService executorServiceC = w.c("com.google.firebase.crashlytics.startup");
            com.google.firebase.crashlytics.internal.settings.e eVarL = com.google.firebase.crashlytics.internal.settings.e.l(contextJ, strC, yVar, new com.google.firebase.crashlytics.h.k.b(), hVarA.f4516e, hVarA.f, fVar, vVar);
            eVarL.p(executorServiceC).k(executorServiceC, new a());
            com.google.android.gms.tasks.h.d(executorServiceC, new b(pVar.r(hVarA, eVarL), pVar, eVarL));
            return new FirebaseCrashlytics(pVar);
        } catch (PackageManager.NameNotFoundException e2) {
            com.google.firebase.crashlytics.h.f.f().e("Error retrieving app package info.", e2);
            return null;
        }
    }

    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) h.l().h(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public Task<Boolean> checkForUnsentReports() {
        return this.a.e();
    }

    public void deleteUnsentReports() {
        this.a.f();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.a.g();
    }

    public void log(String str) {
        this.a.n(str);
    }

    public void recordException(Throwable th) {
        if (th == null) {
            com.google.firebase.crashlytics.h.f.f().k("A null value was passed to recordException. Ignoring.");
        } else {
            this.a.o(th);
        }
    }

    public void sendUnsentReports() {
        this.a.s();
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
        this.a.t(Boolean.valueOf(z));
    }

    public void setCustomKey(String str, boolean z) {
        this.a.u(str, Boolean.toString(z));
    }

    public void setCustomKeys(g gVar) {
        this.a.v(gVar.a);
    }

    public void setUserId(String str) {
        this.a.w(str);
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.a.t(bool);
    }

    public void setCustomKey(String str, double d) {
        this.a.u(str, Double.toString(d));
    }

    public void setCustomKey(String str, float f) {
        this.a.u(str, Float.toString(f));
    }

    public void setCustomKey(String str, int i) {
        this.a.u(str, Integer.toString(i));
    }

    public void setCustomKey(String str, long j) {
        this.a.u(str, Long.toString(j));
    }

    public void setCustomKey(String str, String str2) {
        this.a.u(str, str2);
    }
}
