package com.google.android.play.core.splitcompat;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class e implements j {
    final /* synthetic */ f a;

    e(f fVar) {
        this.a = fVar;
    }

    @Override // com.google.android.play.core.splitcompat.j
    public final void a(k kVar, File file, boolean z) throws IOException {
        this.a.f4407b.add(file);
        if (z) {
            return;
        }
        this.a.c.set(false);
    }
}
