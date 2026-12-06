package com.google.android.play.core.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class i0 implements u {
    i0() {
    }

    @Override // com.google.android.play.core.internal.u
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return g0.f(classLoader, file, file2, z);
    }

    @Override // com.google.android.play.core.internal.u
    public final void b(ClassLoader classLoader, Set<File> set) {
        g0.c(classLoader, set, g0.e());
    }
}
