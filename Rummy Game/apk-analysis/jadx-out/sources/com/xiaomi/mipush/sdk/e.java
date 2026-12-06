package com.xiaomi.mipush.sdk;

import com.xiaomi.push.service.at;

/* JADX INFO: loaded from: classes3.dex */
class e extends at.a {
    final /* synthetic */ d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e(d dVar, int i, String str) {
        super(i, str);
        this.a = dVar;
    }

    @Override // com.xiaomi.push.service.at.a
    protected void a() {
        if (!this.a.f72a) {
            this.a.f72a = true;
            g.b(this.a.f69a);
        }
    }
}
