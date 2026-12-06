package com.google.firebase.crashlytics.h;

import com.google.firebase.crashlytics.internal.model.b0;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements c {
    private static final g c = new b();
    private final com.google.firebase.m.a<c> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<c> f4476b = new AtomicReference<>(null);

    /* JADX INFO: compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    private static final class b implements g {
        private b() {
        }

        @Override // com.google.firebase.crashlytics.h.g
        public File a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.h.g
        public File b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.h.g
        public File c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.h.g
        public File d() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.h.g
        public File e() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.h.g
        public File f() {
            return null;
        }
    }

    public d(com.google.firebase.m.a<c> aVar) {
        this.a = aVar;
        aVar.a(new com.google.firebase.m.a.InterfaceC0278a() { // from class: com.google.firebase.crashlytics.h.a
            @Override // com.google.firebase.m.a.InterfaceC0278a
            public final void a(com.google.firebase.m.b bVar) {
                this.a.e(bVar);
            }
        });
    }

    @Override // com.google.firebase.crashlytics.h.c
    public g a(String str) {
        c cVar = this.f4476b.get();
        return cVar == null ? c : cVar.a(str);
    }

    @Override // com.google.firebase.crashlytics.h.c
    public boolean b() {
        c cVar = this.f4476b.get();
        return cVar != null && cVar.b();
    }

    @Override // com.google.firebase.crashlytics.h.c
    public void c(final String str, final String str2, final long j, final b0 b0Var) {
        f.f().i("Deferring native open session: " + str);
        this.a.a(new com.google.firebase.m.a.InterfaceC0278a() { // from class: com.google.firebase.crashlytics.h.b
            @Override // com.google.firebase.m.a.InterfaceC0278a
            public final void a(com.google.firebase.m.b bVar) {
                ((c) bVar.get()).c(str, str2, j, b0Var);
            }
        });
    }

    @Override // com.google.firebase.crashlytics.h.c
    public boolean d(String str) {
        c cVar = this.f4476b.get();
        return cVar != null && cVar.d(str);
    }

    public /* synthetic */ void e(com.google.firebase.m.b bVar) {
        f.f().b("Crashlytics native component now available.");
        this.f4476b.set((c) bVar.get());
    }
}
