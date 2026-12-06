package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.dk;
import com.xiaomi.push.dn;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.dy;
import com.xiaomi.push.ee;
import com.xiaomi.push.ep;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.au;

/* JADX INFO: loaded from: classes3.dex */
public class w extends com.xiaomi.push.ab.a {
    private Context a;

    public w(Context context) {
        this.a = context;
    }

    @Override // com.xiaomi.push.ab.a
    public String a() {
        return "2";
    }

    @Override // java.lang.Runnable
    public void run() {
        at atVarA = at.a(this.a);
        dy dyVar = new dy();
        dyVar.a(au.a(atVarA, dn.MISC_CONFIG));
        dyVar.b(au.a(atVarA, dn.PLUGIN_CONFIG));
        ee eeVar = new ee("-1", false);
        eeVar.c(dq.DailyCheckClientConfig.f321a);
        eeVar.a(ep.a(dyVar));
        ag.a(this.a).a(eeVar, dk.Notification, (dt) null);
    }
}
