package com.google.android.play.core.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class l0 implements u {
    l0() {
    }

    static void c(ClassLoader classLoader, Set<File> set) {
        g0.c(classLoader, set, new j0());
    }

    static boolean d(ClassLoader classLoader, File file, File file2, boolean z) {
        return b0.d(classLoader, file, file2, z, g0.d(), "path", new k0());
    }

    @Override // com.google.android.play.core.internal.u
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return d(classLoader, file, file2, z);
    }

    @Override // com.google.android.play.core.internal.u
    public final void b(ClassLoader classLoader, Set<File> set) {
        c(classLoader, set);
    }
}
