package com.google.android.play.core.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class bp extends RuntimeException {
    public bp(String str) {
        super(str);
    }

    public bp(Throwable th) {
        super("Failed to initialize FileStorage", th);
    }
}
