package com.google.android.play.core.common;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private final Map<String, Object> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f4379b = new AtomicBoolean(false);

    private final synchronized void b() {
        this.a.put("assetOnlyUpdates", Boolean.FALSE);
    }

    public final synchronized boolean a() {
        if (!this.f4379b.get()) {
            b();
        }
        Object obj = this.a.get("assetOnlyUpdates");
        if (!(obj instanceof Boolean)) {
            return false;
        }
        return ((Boolean) obj).booleanValue();
    }
}
