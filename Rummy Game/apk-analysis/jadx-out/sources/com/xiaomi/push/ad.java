package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class ad extends ab.b {
    final /* synthetic */ ab a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ad(ab abVar, ab.a aVar) {
        super(aVar);
        this.a = abVar;
    }

    @Override // com.xiaomi.push.ab.b
    void b() {
        synchronized (this.a.f86a) {
            this.a.f87a.remove(super.a.a());
        }
    }
}
