package com.google.android.play.core.internal;

import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class e0 implements f0 {
    e0() {
    }

    @Override // com.google.android.play.core.internal.f0
    public final Object[] a(Object obj, List<File> list, List<IOException> list2) {
        return (Object[]) q0.b(obj, "makePathElements", Object[].class, List.class, list, File.class, null, List.class, list2);
    }
}
