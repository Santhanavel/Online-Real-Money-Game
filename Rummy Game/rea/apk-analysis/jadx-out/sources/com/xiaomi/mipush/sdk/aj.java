package com.xiaomi.mipush.sdk;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.service.bf;

/* JADX INFO: loaded from: classes3.dex */
class aj extends ContentObserver {
    final /* synthetic */ ag a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aj(ag agVar, Handler handler) {
        super(handler);
        this.a = agVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        ag agVar = this.a;
        agVar.f60a = Integer.valueOf(bf.a(agVar.f56a).a());
        if (this.a.f60a.intValue() != 0) {
            this.a.f56a.getContentResolver().unregisterContentObserver(this);
            if (com.xiaomi.push.al.m94a(this.a.f56a)) {
                this.a.m66c();
            }
        }
    }
}
