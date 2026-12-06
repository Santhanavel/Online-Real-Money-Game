package com.fingerprintjs.android.fingerprint;

import com.fingerprintjs.android.fingerprint.signal_providers.StabilityLevel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FingerprinterImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements f {
    private final com.fingerprintjs.android.fingerprint.signal_providers.h.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.fingerprintjs.android.fingerprint.signal_providers.j.b f3241b;
    private final com.fingerprintjs.android.fingerprint.signal_providers.f.a c;
    private final com.fingerprintjs.android.fingerprint.signal_providers.i.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.fingerprintjs.android.fingerprint.signal_providers.g.b f3242e;
    private final c f;
    private final ExecutorService g;
    private d h;
    private e i;

    /* JADX INFO: compiled from: FingerprinterImpl.kt */
    public static final class a implements e {
        private final String a;
        final /* synthetic */ StringBuilder c;

        a(StringBuilder sb) {
            this.c = sb;
            com.fingerprintjs.android.fingerprint.j.b.a aVarA = h.this.f.a();
            String string = this.c.toString();
            l.d(string, "fingerprintSb.toString()");
            this.a = aVarA.a(string);
        }

        @Override // com.fingerprintjs.android.fingerprint.e
        public String a() {
            return this.a;
        }
    }

    public h(com.fingerprintjs.android.fingerprint.signal_providers.h.b bVar, com.fingerprintjs.android.fingerprint.signal_providers.j.b bVar2, com.fingerprintjs.android.fingerprint.signal_providers.f.a aVar, com.fingerprintjs.android.fingerprint.signal_providers.i.b bVar3, com.fingerprintjs.android.fingerprint.signal_providers.g.b bVar4, c cVar) {
        l.e(bVar, "hardwareSignalProvider");
        l.e(bVar2, "osBuildSignalProvider");
        l.e(aVar, "deviceIdProvider");
        l.e(bVar3, "installedAppsSignalProvider");
        l.e(bVar4, "deviceStateSignalProvider");
        l.e(cVar, "configuration");
        this.a = bVar;
        this.f3241b = bVar2;
        this.c = aVar;
        this.d = bVar3;
        this.f3242e = bVar4;
        this.f = cVar;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        l.d(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.g = executorServiceNewSingleThreadExecutor;
    }

    private final void d(final StabilityLevel stabilityLevel, final kotlin.u.c.l<? super e, q> lVar) {
        e eVar = this.i;
        if (eVar == null) {
            this.g.execute(new Runnable() { // from class: com.fingerprintjs.android.fingerprint.b
                @Override // java.lang.Runnable
                public final void run() {
                    h.e(lVar, this, stabilityLevel);
                }
            });
        } else {
            lVar.invoke(eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(kotlin.u.c.l lVar, h hVar, StabilityLevel stabilityLevel) {
        l.e(lVar, "$listener");
        l.e(hVar, "this$0");
        l.e(stabilityLevel, "$stabilityLevel");
        StringBuilder sb = new StringBuilder();
        sb.append(hVar.a.b(stabilityLevel));
        sb.append(hVar.f3241b.b(stabilityLevel));
        sb.append(hVar.f3242e.b(stabilityLevel));
        sb.append(hVar.d.b(stabilityLevel));
        lVar.invoke(hVar.new a(sb));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(h hVar, kotlin.u.c.l lVar) {
        l.e(hVar, "this$0");
        l.e(lVar, "$listener");
        d dVar = new d(com.fingerprintjs.android.fingerprint.signal_providers.e.c(hVar.c, null, 1, null), hVar.c.e().e().a(), hVar.c.e().d().a(), hVar.c.e().f().a());
        hVar.h = dVar;
        lVar.invoke(dVar);
    }

    @Override // com.fingerprintjs.android.fingerprint.f
    public void a(kotlin.u.c.l<? super e, q> lVar) {
        l.e(lVar, "listener");
        g(StabilityLevel.OPTIMAL, lVar);
    }

    @Override // com.fingerprintjs.android.fingerprint.f
    public void b(final kotlin.u.c.l<? super d, q> lVar) {
        l.e(lVar, "listener");
        d dVar = this.h;
        if (dVar == null) {
            this.g.execute(new Runnable() { // from class: com.fingerprintjs.android.fingerprint.a
                @Override // java.lang.Runnable
                public final void run() {
                    h.f(this.a, lVar);
                }
            });
        } else {
            lVar.invoke(dVar);
        }
    }

    public void g(StabilityLevel stabilityLevel, kotlin.u.c.l<? super e, q> lVar) {
        l.e(stabilityLevel, "stabilityLevel");
        l.e(lVar, "listener");
        d(stabilityLevel, lVar);
    }
}
