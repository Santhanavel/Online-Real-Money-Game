package com.google.android.play.core.internal;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
final class x implements y {
    x() {
    }

    @Override // com.google.android.play.core.internal.y
    public final boolean a(Object obj, File file, File file2) {
        return new File((String) q0.f(obj.getClass(), String.class, File.class, file, File.class, file2)).exists();
    }
}
