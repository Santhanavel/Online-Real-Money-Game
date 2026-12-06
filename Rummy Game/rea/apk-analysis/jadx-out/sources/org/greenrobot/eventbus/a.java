package org.greenrobot.eventbus;

/* JADX INFO: compiled from: AsyncPoster.java */
/* JADX INFO: loaded from: classes4.dex */
class a implements Runnable, k {
    private final j a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f6772b;

    a(c cVar) {
        this.f6772b = cVar;
    }

    @Override // org.greenrobot.eventbus.k
    public void a(p pVar, Object obj) {
        this.a.a(i.a(pVar, obj));
        this.f6772b.d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVarB = this.a.b();
        if (iVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f6772b.g(iVarB);
    }
}
