package com.google.android.play.core.internal;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements Runnable {
    private final com.google.android.play.core.tasks.p<?> a;

    h() {
        this.a = null;
    }

    public h(com.google.android.play.core.tasks.p<?> pVar) {
        this.a = pVar;
    }

    protected abstract void a();

    final com.google.android.play.core.tasks.p<?> b() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e2) {
            com.google.android.play.core.tasks.p<?> pVar = this.a;
            if (pVar != null) {
                pVar.d(e2);
            }
        }
    }
}
