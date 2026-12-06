package org.greenrobot.eventbus;

import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.logging.Level;

/* JADX INFO: compiled from: BackgroundPoster.java */
/* JADX INFO: loaded from: classes4.dex */
final class b implements Runnable, k {
    private final j a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f6773b;
    private volatile boolean c;

    b(c cVar) {
        this.f6773b = cVar;
    }

    @Override // org.greenrobot.eventbus.k
    public void a(p pVar, Object obj) {
        i iVarA = i.a(pVar, obj);
        synchronized (this) {
            this.a.a(iVarA);
            if (!this.c) {
                this.c = true;
                this.f6773b.d().execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    i iVarC = this.a.c(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
                    if (iVarC == null) {
                        synchronized (this) {
                            iVarC = this.a.b();
                            if (iVarC == null) {
                                this.c = false;
                                this.c = false;
                                return;
                            }
                        }
                    }
                    this.f6773b.g(iVarC);
                } catch (InterruptedException e2) {
                    this.f6773b.e().b(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e2);
                    this.c = false;
                    return;
                }
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }
}
