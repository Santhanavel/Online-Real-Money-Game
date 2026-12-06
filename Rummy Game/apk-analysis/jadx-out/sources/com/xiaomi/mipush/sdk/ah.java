package com.xiaomi.mipush.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class ah extends Handler {
    final /* synthetic */ ag a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ah(ag agVar, Looper looper) {
        super(looper);
        this.a = agVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        ag agVar;
        am amVar;
        HashMap<String, String> mapM72a;
        ag agVar2;
        am amVar2;
        if (message.what != 19) {
            return;
        }
        String str = (String) message.obj;
        int i = message.arg1;
        synchronized (x.class) {
            if (x.a(this.a.f56a).m83a(str)) {
                if (x.a(this.a.f56a).a(str) < 10) {
                    if (am.DISABLE_PUSH.ordinal() == i && "syncing".equals(x.a(this.a.f56a).a(am.DISABLE_PUSH))) {
                        agVar2 = this.a;
                        amVar2 = am.DISABLE_PUSH;
                    } else {
                        if (am.ENABLE_PUSH.ordinal() == i && "syncing".equals(x.a(this.a.f56a).a(am.ENABLE_PUSH))) {
                            agVar2 = this.a;
                            amVar2 = am.ENABLE_PUSH;
                        } else {
                            if (am.UPLOAD_HUAWEI_TOKEN.ordinal() == i && "syncing".equals(x.a(this.a.f56a).a(am.UPLOAD_HUAWEI_TOKEN))) {
                                agVar = this.a;
                                amVar = am.UPLOAD_HUAWEI_TOKEN;
                                mapM72a = g.m72a(this.a.f56a, c.ASSEMBLE_PUSH_HUAWEI);
                            } else if (am.UPLOAD_FCM_TOKEN.ordinal() == i && "syncing".equals(x.a(this.a.f56a).a(am.UPLOAD_FCM_TOKEN))) {
                                agVar = this.a;
                                amVar = am.UPLOAD_FCM_TOKEN;
                                mapM72a = g.m72a(this.a.f56a, c.ASSEMBLE_PUSH_FCM);
                            } else if (am.UPLOAD_COS_TOKEN.ordinal() == i && "syncing".equals(x.a(this.a.f56a).a(am.UPLOAD_COS_TOKEN))) {
                                agVar = this.a;
                                amVar = am.UPLOAD_COS_TOKEN;
                                mapM72a = g.m72a(this.a.f56a, c.ASSEMBLE_PUSH_COS);
                            } else if (am.UPLOAD_FTOS_TOKEN.ordinal() == i && "syncing".equals(x.a(this.a.f56a).a(am.UPLOAD_FTOS_TOKEN))) {
                                agVar = this.a;
                                amVar = am.UPLOAD_FTOS_TOKEN;
                                mapM72a = g.m72a(this.a.f56a, c.ASSEMBLE_PUSH_FTOS);
                            }
                            agVar.a(str, amVar, false, (HashMap<String, String>) mapM72a);
                        }
                        x.a(this.a.f56a).b(str);
                    }
                    agVar2.a(str, amVar2, true, (HashMap<String, String>) null);
                    x.a(this.a.f56a).b(str);
                } else {
                    x.a(this.a.f56a).c(str);
                }
            }
        }
    }
}
