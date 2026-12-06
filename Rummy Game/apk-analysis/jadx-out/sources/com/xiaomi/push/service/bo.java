package com.xiaomi.push.service;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class bo extends com.xiaomi.push.ae.b {
    final /* synthetic */ bn a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    boolean f754a = false;

    bo(bn bnVar) {
        this.a = bnVar;
    }

    @Override // com.xiaomi.push.ae.b
    public void b() {
        try {
            a.a(com.xiaomi.push.r.m444a()).a();
            com.xiaomi.push.bg.a aVarA = com.xiaomi.push.bg.a.a(Base64.decode(com.xiaomi.push.bb.a(com.xiaomi.push.r.m444a(), "https://resolver.msg.global.xiaomi.net/psc/?t=a", (List<com.xiaomi.push.ak>) null), 10));
            if (aVarA != null) {
                this.a.f752a = aVarA;
                this.f754a = true;
                this.a.e();
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("fetch config failure: " + e2.getMessage());
        }
    }

    @Override // com.xiaomi.push.ae.b
    public void c() {
        bn.a[] aVarArr;
        this.a.f751a = null;
        if (this.f754a) {
            synchronized (this.a) {
                aVarArr = (bn.a[]) this.a.f753a.toArray(new bn.a[this.a.f753a.size()]);
            }
            for (bn.a aVar : aVarArr) {
                aVar.a(this.a.f752a);
            }
        }
    }
}
