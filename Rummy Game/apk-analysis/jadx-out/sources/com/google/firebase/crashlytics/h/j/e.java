package com.google.firebase.crashlytics.h.j;

import java.io.File;

/* JADX INFO: compiled from: LogFileManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static final b c = new b();
    private final com.google.firebase.crashlytics.h.l.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f4483b;

    /* JADX INFO: compiled from: LogFileManager.java */
    private static final class b implements c {
        private b() {
        }

        @Override // com.google.firebase.crashlytics.h.j.c
        public void a() {
        }

        @Override // com.google.firebase.crashlytics.h.j.c
        public String b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.h.j.c
        public byte[] c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.h.j.c
        public void d() {
        }

        @Override // com.google.firebase.crashlytics.h.j.c
        public void e(long j, String str) {
        }
    }

    public e(com.google.firebase.crashlytics.h.l.f fVar) {
        this.a = fVar;
        this.f4483b = c;
    }

    private File d(String str) {
        return this.a.o(str, "userlog");
    }

    public void a() {
        this.f4483b.d();
    }

    public byte[] b() {
        return this.f4483b.c();
    }

    public String c() {
        return this.f4483b.b();
    }

    public final void e(String str) {
        this.f4483b.a();
        this.f4483b = c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    void f(File file, int i) {
        this.f4483b = new h(file, i);
    }

    public void g(long j, String str) {
        this.f4483b.e(j, str);
    }

    public e(com.google.firebase.crashlytics.h.l.f fVar, String str) {
        this(fVar);
        e(str);
    }
}
