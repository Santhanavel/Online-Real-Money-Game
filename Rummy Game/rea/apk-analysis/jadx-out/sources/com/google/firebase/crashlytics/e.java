package com.google.firebase.crashlytics;

import android.os.Bundle;
import com.google.logging.type.LogSeverity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AnalyticsDeferredProxy.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    private final com.google.firebase.m.a<com.google.firebase.analytics.a.a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.crashlytics.h.h.a f4473b;
    private volatile com.google.firebase.crashlytics.h.i.b c;
    private final List<com.google.firebase.crashlytics.h.i.a> d;

    public e(com.google.firebase.m.a<com.google.firebase.analytics.a.a> aVar) {
        this(aVar, new com.google.firebase.crashlytics.h.i.c(), new com.google.firebase.crashlytics.h.h.f());
    }

    private void c() {
        this.a.a(new com.google.firebase.m.a.InterfaceC0278a() { // from class: com.google.firebase.crashlytics.c
            @Override // com.google.firebase.m.a.InterfaceC0278a
            public final void a(com.google.firebase.m.b bVar) {
                this.a.f(bVar);
            }
        });
    }

    private static com.google.firebase.analytics.a.a.InterfaceC0244a g(com.google.firebase.analytics.a.a aVar, f fVar) {
        com.google.firebase.analytics.a.a.InterfaceC0244a interfaceC0244aG = aVar.g("clx", fVar);
        if (interfaceC0244aG == null) {
            com.google.firebase.crashlytics.h.f.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            interfaceC0244aG = aVar.g("crash", fVar);
            if (interfaceC0244aG != null) {
                com.google.firebase.crashlytics.h.f.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return interfaceC0244aG;
    }

    public com.google.firebase.crashlytics.h.h.a a() {
        return new com.google.firebase.crashlytics.h.h.a() { // from class: com.google.firebase.crashlytics.a
            @Override // com.google.firebase.crashlytics.h.h.a
            public final void a(String str, Bundle bundle) {
                this.a.d(str, bundle);
            }
        };
    }

    public com.google.firebase.crashlytics.h.i.b b() {
        return new com.google.firebase.crashlytics.h.i.b() { // from class: com.google.firebase.crashlytics.b
            @Override // com.google.firebase.crashlytics.h.i.b
            public final void a(com.google.firebase.crashlytics.h.i.a aVar) {
                this.a.e(aVar);
            }
        };
    }

    public /* synthetic */ void d(String str, Bundle bundle) {
        this.f4473b.a(str, bundle);
    }

    public /* synthetic */ void e(com.google.firebase.crashlytics.h.i.a aVar) {
        synchronized (this) {
            if (this.c instanceof com.google.firebase.crashlytics.h.i.c) {
                this.d.add(aVar);
            }
            this.c.a(aVar);
        }
    }

    public /* synthetic */ void f(com.google.firebase.m.b bVar) {
        com.google.firebase.crashlytics.h.f.f().b("AnalyticsConnector now available.");
        com.google.firebase.analytics.a.a aVar = (com.google.firebase.analytics.a.a) bVar.get();
        com.google.firebase.crashlytics.h.h.e eVar = new com.google.firebase.crashlytics.h.h.e(aVar);
        f fVar = new f();
        if (g(aVar, fVar) == null) {
            com.google.firebase.crashlytics.h.f.f().k("Could not register Firebase Analytics listener; a listener is already registered.");
            return;
        }
        com.google.firebase.crashlytics.h.f.f().b("Registered Firebase Analytics listener.");
        com.google.firebase.crashlytics.h.h.d dVar = new com.google.firebase.crashlytics.h.h.d();
        com.google.firebase.crashlytics.h.h.c cVar = new com.google.firebase.crashlytics.h.h.c(eVar, LogSeverity.ERROR_VALUE, TimeUnit.MILLISECONDS);
        synchronized (this) {
            Iterator<com.google.firebase.crashlytics.h.i.a> it = this.d.iterator();
            while (it.hasNext()) {
                dVar.a(it.next());
            }
            fVar.d(dVar);
            fVar.e(cVar);
            this.c = dVar;
            this.f4473b = cVar;
        }
    }

    public e(com.google.firebase.m.a<com.google.firebase.analytics.a.a> aVar, com.google.firebase.crashlytics.h.i.b bVar, com.google.firebase.crashlytics.h.h.a aVar2) {
        this.a = aVar;
        this.c = bVar;
        this.d = new ArrayList();
        this.f4473b = aVar2;
        c();
    }
}
