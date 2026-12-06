package com.google.android.play.core.internal;

import java.io.File;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class c0 implements u {
    c0() {
    }

    @Override // com.google.android.play.core.internal.u
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return b0.d(classLoader, file, file2, z, b0.f(), "zip", b0.g());
    }

    @Override // com.google.android.play.core.internal.u
    public final void b(ClassLoader classLoader, Set<File> set) {
        b0.c(classLoader, set);
    }
}
