package org.greenrobot.eventbus;

/* JADX INFO: compiled from: PendingPostQueue.java */
/* JADX INFO: loaded from: classes4.dex */
final class j {
    private i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f6782b;

    j() {
    }

    synchronized void a(i iVar) {
        try {
            if (iVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            if (this.f6782b != null) {
                this.f6782b.c = iVar;
                this.f6782b = iVar;
            } else {
                if (this.a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f6782b = iVar;
                this.a = iVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized i b() {
        i iVar;
        iVar = this.a;
        if (this.a != null) {
            i iVar2 = this.a.c;
            this.a = iVar2;
            if (iVar2 == null) {
                this.f6782b = null;
            }
        }
        return iVar;
    }

    synchronized i c(int i) throws InterruptedException {
        if (this.a == null) {
            wait(i);
        }
        return b();
    }
}
