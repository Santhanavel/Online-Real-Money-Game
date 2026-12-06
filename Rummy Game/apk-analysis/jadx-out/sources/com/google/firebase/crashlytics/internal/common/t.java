package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
/* JADX INFO: loaded from: classes2.dex */
class t implements Thread.UncaughtExceptionHandler {
    private final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.settings.h f4541b;
    private final Thread.UncaughtExceptionHandler c;
    private final com.google.firebase.crashlytics.h.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f4542e = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
    interface a {
        void a(com.google.firebase.crashlytics.internal.settings.h hVar, Thread thread, Throwable th);
    }

    public t(a aVar, com.google.firebase.crashlytics.internal.settings.h hVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, com.google.firebase.crashlytics.h.c cVar) {
        this.a = aVar;
        this.f4541b = hVar;
        this.c = uncaughtExceptionHandler;
        this.d = cVar;
    }

    private boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            com.google.firebase.crashlytics.h.f.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            com.google.firebase.crashlytics.h.f.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.d.b()) {
            return true;
        }
        com.google.firebase.crashlytics.h.f.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    boolean a() {
        return this.f4542e.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.firebase.crashlytics.h.f] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.firebase.crashlytics.h.f] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.atomic.AtomicBoolean] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        ?? r0 = "Completed exception processing. Invoking default exception handler.";
        this.f4542e.set(true);
        try {
            try {
                if (b(thread, th)) {
                    this.a.a(this.f4541b, thread, th);
                } else {
                    com.google.firebase.crashlytics.h.f.f().b("Uncaught exception will not be recorded by Crashlytics.");
                }
            } catch (Exception e2) {
                com.google.firebase.crashlytics.h.f.f().e("An error occurred in the uncaught exception handler", e2);
            }
        } finally {
            com.google.firebase.crashlytics.h.f.f().b(r0);
            this.c.uncaughtException(thread, th);
            this.f4542e.set(false);
        }
    }
}
