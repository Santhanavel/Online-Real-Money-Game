package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
class bc extends XMPushService.j {
    final /* synthetic */ az.b.c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bc(az.b.c cVar, int i) {
        super(i);
        this.a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "check peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        az azVarA = az.a();
        az.b bVar = this.a.f738a;
        if (azVarA.a(bVar.g, bVar.f734b).f725a == null) {
            XMPushService xMPushService = az.b.this.f727a;
            az.b bVar2 = this.a.f738a;
            xMPushService.a(bVar2.g, bVar2.f734b, 2, null, null);
        }
    }
}
