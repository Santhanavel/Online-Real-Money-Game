package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements e {
    public static final l a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference<f> f4416b = new AtomicReference<>(null);

    private l() {
        super("INSTANCE", 0);
    }

    @Override // com.google.android.play.core.splitinstall.e
    public final f a() {
        return f4416b.get();
    }

    public final void b(f fVar) {
        f4416b.set(fVar);
    }
}
