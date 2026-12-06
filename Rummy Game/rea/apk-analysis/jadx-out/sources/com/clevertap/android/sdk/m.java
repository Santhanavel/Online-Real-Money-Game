package com.clevertap.android.sdk;

import android.content.Context;
import com.clevertap.android.sdk.inapp.InAppController;
import com.clevertap.android.sdk.validation.Validator;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: CleverTapFactory.java */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: compiled from: CleverTapFactory.java */
    class a implements Callable<Void> {
        final /* synthetic */ t a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f2577b;
        final /* synthetic */ n c;
        final /* synthetic */ Context d;

        a(t tVar, r rVar, n nVar, Context context) {
            this.a = tVar;
            this.f2577b = rVar;
            this.c = nVar;
            this.d = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (this.a.j() == null || this.a.j().z() == null || this.f2577b.h() != null) {
                return null;
            }
            this.a.f().m().s(this.c.d() + ":async_deviceID", "Initializing InAppFC with device Id = " + this.a.j().z());
            this.f2577b.p(new x(this.d, this.c, this.a.j().z()));
            return null;
        }
    }

    /* JADX INFO: compiled from: CleverTapFactory.java */
    class b implements Callable<Void> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r f2578b;
        final /* synthetic */ n c;
        final /* synthetic */ u d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f2579e;
        final /* synthetic */ AnalyticsManager f;

        b(Context context, r rVar, n nVar, u uVar, d dVar, AnalyticsManager analyticsManager) {
            this.a = context;
            this.f2578b = rVar;
            this.c = nVar;
            this.d = uVar;
            this.f2579e = dVar;
            this.f = analyticsManager;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            m.b(this.a, this.f2578b, this.c, this.d, this.f2579e, this.f);
            return null;
        }
    }

    static t a(Context context, n nVar, String str) {
        t tVar = new t(context);
        s sVar = new s();
        tVar.y(sVar);
        Validator validator = new Validator();
        com.clevertap.android.sdk.validation.d dVar = new com.clevertap.android.sdk.validation.d();
        tVar.K(dVar);
        j jVar = new j();
        tVar.u(jVar);
        com.clevertap.android.sdk.task.e eVar = new com.clevertap.android.sdk.task.e();
        tVar.G(eVar);
        n nVar2 = new n(nVar);
        tVar.w(nVar2);
        com.clevertap.android.sdk.events.c cVar = new com.clevertap.android.sdk.events.c(context, nVar2, sVar);
        tVar.B(cVar);
        b0 b0Var = new b0(context, nVar2);
        tVar.D(b0Var);
        u uVar = new u(context, nVar2, str, sVar);
        tVar.A(uVar);
        l lVar = new l(nVar2, uVar);
        tVar.v(lVar);
        f0 f0Var = new f0(nVar2, sVar, validator, b0Var);
        tVar.J(f0Var);
        com.clevertap.android.sdk.db.b bVar = new com.clevertap.android.sdk.db.b(nVar2, jVar);
        tVar.z(bVar);
        r rVar = new r(context, nVar2, jVar, lVar, uVar, bVar);
        tVar.x(rVar);
        com.clevertap.android.sdk.task.a.a(nVar2).a().d("initFCManager", new a(tVar, rVar, nVar2, context));
        com.clevertap.android.sdk.n0.b bVar2 = new com.clevertap.android.sdk.n0.b(context, nVar2, uVar, sVar, dVar, rVar, bVar, lVar, jVar, validator, b0Var);
        tVar.H(bVar2);
        com.clevertap.android.sdk.events.d dVar2 = new com.clevertap.android.sdk.events.d(bVar, context, nVar2, cVar, f0Var, lVar, eVar, uVar, dVar, bVar2, sVar, jVar, b0Var);
        tVar.t(dVar2);
        AnalyticsManager analyticsManager = new AnalyticsManager(context, nVar2, dVar2, validator, dVar, sVar, b0Var, uVar, lVar, rVar, jVar);
        tVar.s(analyticsManager);
        InAppController inAppController = new InAppController(context, nVar2, eVar, rVar, lVar, analyticsManager, sVar);
        tVar.C(inAppController);
        tVar.g().o(inAppController);
        com.clevertap.android.sdk.task.a.a(nVar2).a().d("initFeatureFlags", new b(context, rVar, nVar2, uVar, lVar, analyticsManager));
        tVar.E(new c0(context, nVar2, sVar, dVar2));
        com.clevertap.android.sdk.pushnotification.k kVarM = com.clevertap.android.sdk.pushnotification.k.M(context, nVar2, bVar, dVar, analyticsManager, rVar);
        tVar.I(kVarM);
        tVar.r(new com.clevertap.android.sdk.a(context, nVar2, analyticsManager, sVar, f0Var, kVarM, lVar, inAppController, dVar2));
        tVar.F(new com.clevertap.android.sdk.m0.f(context, nVar2, uVar, dVar, dVar2, analyticsManager, sVar, rVar, f0Var, b0Var, lVar, bVar, jVar));
        return tVar;
    }

    static void b(Context context, r rVar, n nVar, u uVar, d dVar, AnalyticsManager analyticsManager) {
        nVar.m().s(nVar.d() + ":async_deviceID", "Initializing Feature Flags with device Id = " + uVar.z());
        if (nVar.o()) {
            nVar.m().f(nVar.d(), "Feature Flag is not enabled for this instance");
            return;
        }
        rVar.l(com.clevertap.android.sdk.k0.b.a(context, uVar.z(), nVar, dVar, analyticsManager));
        nVar.m().s(nVar.d() + ":async_deviceID", "Feature Flags initialized");
    }
}
