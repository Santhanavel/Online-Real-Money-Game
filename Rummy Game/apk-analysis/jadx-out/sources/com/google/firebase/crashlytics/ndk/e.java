package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.crashlytics.internal.model.b0;

/* JADX INFO: compiled from: FirebaseCrashlyticsNdk.java */
/* JADX INFO: loaded from: classes2.dex */
class e implements com.google.firebase.crashlytics.h.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static e f4661e;
    private final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4662b;
    private String c;
    private a d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: FirebaseCrashlyticsNdk.java */
    interface a {
        void a();
    }

    e(d dVar, boolean z) {
        this.a = dVar;
        this.f4662b = z;
    }

    static e e(Context context, boolean z) {
        e eVar = new e(new d(context, new JniNativeApi(context), new com.google.firebase.crashlytics.h.l.f(context)), z);
        f4661e = eVar;
        return eVar;
    }

    @Override // com.google.firebase.crashlytics.h.c
    public com.google.firebase.crashlytics.h.g a(String str) {
        return new h(this.a.a(str));
    }

    @Override // com.google.firebase.crashlytics.h.c
    public boolean b() {
        String str = this.c;
        return str != null && d(str);
    }

    @Override // com.google.firebase.crashlytics.h.c
    public synchronized void c(final String str, final String str2, final long j, final b0 b0Var) {
        this.c = str;
        a aVar = new a() { // from class: com.google.firebase.crashlytics.ndk.b
            @Override // com.google.firebase.crashlytics.ndk.e.a
            public final void a() {
                this.a.f(str, str2, j, b0Var);
            }
        };
        this.d = aVar;
        if (this.f4662b) {
            aVar.a();
        }
    }

    @Override // com.google.firebase.crashlytics.h.c
    public boolean d(String str) {
        return this.a.c(str);
    }

    public /* synthetic */ void f(String str, String str2, long j, b0 b0Var) {
        com.google.firebase.crashlytics.h.f.f().b("Initializing native session: " + str);
        if (this.a.d(str, str2, j, b0Var)) {
            return;
        }
        com.google.firebase.crashlytics.h.f.f().k("Failed to initialize Crashlytics NDK for session " + str);
    }
}
