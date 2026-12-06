package com.google.android.play.core.splitcompat;

import java.io.IOException;
import java.util.Set;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
final class g implements i {
    final /* synthetic */ Set a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ r f4408b;
    final /* synthetic */ l c;

    g(l lVar, Set set, r rVar) {
        this.c = lVar;
        this.a = set;
        this.f4408b = rVar;
    }

    @Override // com.google.android.play.core.splitcompat.i
    public final void a(ZipFile zipFile, Set<k> set) throws IOException {
        this.a.addAll(l.d(this.c, set, this.f4408b, zipFile));
    }
}
