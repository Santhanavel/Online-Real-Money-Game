package com.google.firebase.crashlytics.ndk;

import java.io.File;

/* JADX INFO: compiled from: SessionFiles.java */
/* JADX INFO: loaded from: classes2.dex */
final class g {
    public final File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f4663b;
    public final File c;
    public final File d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f4664e;
    public final File f;

    /* JADX INFO: compiled from: SessionFiles.java */
    static final class b {
        private File a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f4665b;
        private File c;
        private File d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private File f4666e;
        private File f;
        private File g;

        b() {
        }

        b h(File file) {
            this.f4666e = file;
            return this;
        }

        g i() {
            return new g(this);
        }

        b j(File file) {
            this.f = file;
            return this;
        }

        b k(File file) {
            this.c = file;
            return this;
        }

        b l(File file) {
            this.a = file;
            return this;
        }

        b m(File file) {
            this.g = file;
            return this;
        }

        b n(File file) {
            this.d = file;
            return this;
        }
    }

    private g(b bVar) {
        this.a = bVar.a;
        File unused = bVar.f4665b;
        this.f4663b = bVar.c;
        this.c = bVar.d;
        this.d = bVar.f4666e;
        this.f4664e = bVar.f;
        this.f = bVar.g;
    }
}
