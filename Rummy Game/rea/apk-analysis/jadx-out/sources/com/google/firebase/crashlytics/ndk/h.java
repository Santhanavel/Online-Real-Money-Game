package com.google.firebase.crashlytics.ndk;

import java.io.File;

/* JADX INFO: compiled from: SessionFilesProvider.java */
/* JADX INFO: loaded from: classes2.dex */
class h implements com.google.firebase.crashlytics.h.g {
    private final g a;

    h(g gVar) {
        this.a = gVar;
    }

    @Override // com.google.firebase.crashlytics.h.g
    public File a() {
        return this.a.d;
    }

    @Override // com.google.firebase.crashlytics.h.g
    public File b() {
        return this.a.f;
    }

    @Override // com.google.firebase.crashlytics.h.g
    public File c() {
        return this.a.f4664e;
    }

    @Override // com.google.firebase.crashlytics.h.g
    public File d() {
        return this.a.a;
    }

    @Override // com.google.firebase.crashlytics.h.g
    public File e() {
        return this.a.c;
    }

    @Override // com.google.firebase.crashlytics.h.g
    public File f() {
        return this.a.f4663b;
    }
}
