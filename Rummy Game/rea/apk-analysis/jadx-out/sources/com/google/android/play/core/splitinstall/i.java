package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    private static final AtomicReference<h> a = new AtomicReference<>(null);

    public static void a(h hVar) {
        a.compareAndSet(null, hVar);
    }
}
