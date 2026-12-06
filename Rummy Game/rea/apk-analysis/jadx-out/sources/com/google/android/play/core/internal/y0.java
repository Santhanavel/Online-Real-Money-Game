package com.google.android.play.core.internal;

/* JADX INFO: loaded from: classes2.dex */
final class y0 extends v0 {
    private final x0 a = new x0();

    y0() {
    }

    @Override // com.google.android.play.core.internal.v0
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        if (th2 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.a.a(th).add(th2);
    }
}
