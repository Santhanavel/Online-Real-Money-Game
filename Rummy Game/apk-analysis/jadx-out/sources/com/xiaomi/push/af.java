package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes3.dex */
class af extends Handler {
    final /* synthetic */ ae a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    af(ae aeVar, Looper looper) {
        super(looper);
        this.a = aeVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        ae.b bVar = (ae.b) message.obj;
        int i = message.what;
        if (i == 0) {
            bVar.a();
        } else if (i == 1) {
            bVar.c();
        }
        super.handleMessage(message);
    }
}
