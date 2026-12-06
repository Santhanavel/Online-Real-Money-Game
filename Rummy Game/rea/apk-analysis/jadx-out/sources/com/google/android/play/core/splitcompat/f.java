package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
final class f implements i {
    final /* synthetic */ r a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Set f4407b;
    final /* synthetic */ AtomicBoolean c;
    final /* synthetic */ l d;

    f(l lVar, r rVar, Set set, AtomicBoolean atomicBoolean) {
        this.d = lVar;
        this.a = rVar;
        this.f4407b = set;
        this.c = atomicBoolean;
    }

    @Override // com.google.android.play.core.splitcompat.i
    public final void a(ZipFile zipFile, Set<k> set) throws IOException {
        this.d.f(this.a, set, new e(this));
    }
}
