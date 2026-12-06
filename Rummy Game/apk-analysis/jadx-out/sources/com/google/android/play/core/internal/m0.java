package com.google.android.play.core.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class m0 implements u {
    m0() {
    }

    @Override // com.google.android.play.core.internal.u
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return l0.d(classLoader, file, file2, z);
    }

    @Override // com.google.android.play.core.internal.u
    public final void b(ClassLoader classLoader, Set<File> set) {
        l0.c(classLoader, set);
    }
}
