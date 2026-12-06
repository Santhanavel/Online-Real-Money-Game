package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
class ac extends ab.b {
    final /* synthetic */ ab a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f89a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f90a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ac(ab abVar, ab.a aVar, boolean z, String str) {
        super(aVar);
        this.a = abVar;
        this.f90a = z;
        this.f89a = str;
    }

    @Override // com.xiaomi.push.ab.b
    void a() {
        super.a();
    }

    @Override // com.xiaomi.push.ab.b
    void b() {
        if (this.f90a) {
            return;
        }
        this.a.f85a.edit().putLong(this.f89a, System.currentTimeMillis()).commit();
    }
}
