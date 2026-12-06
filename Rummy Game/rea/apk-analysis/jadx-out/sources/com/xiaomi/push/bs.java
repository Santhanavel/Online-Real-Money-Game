package com.xiaomi.push;

import android.text.TextUtils;
import com.gameskraft.rummyculture.BuildConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
class bs {
    public static void a(com.xiaomi.push.service.az.b bVar, String str, ce ceVar) {
        String strA;
        bh.c cVar = new bh.c();
        if (!TextUtils.isEmpty(bVar.c)) {
            cVar.a(bVar.c);
        }
        if (!TextUtils.isEmpty(bVar.f5511e)) {
            cVar.d(bVar.f5511e);
        }
        if (!TextUtils.isEmpty(bVar.f)) {
            cVar.e(bVar.f);
        }
        cVar.b(bVar.f733a ? BuildConfig.DISABLE_CONSOLE : "0");
        if (TextUtils.isEmpty(bVar.d)) {
            cVar.c("XIAOMI-SASL");
        } else {
            cVar.c(bVar.d);
        }
        bt btVar = new bt();
        btVar.c(bVar.f734b);
        btVar.a(Integer.parseInt(bVar.g));
        btVar.b(bVar.f731a);
        btVar.a("BIND", (String) null);
        btVar.a(btVar.e());
        com.xiaomi.channel.commonutils.logger.b.m28a("[Slim]: bind id=" + btVar.e());
        HashMap map = new HashMap();
        map.put("challenge", str);
        map.put("token", bVar.c);
        map.put("chid", bVar.g);
        map.put("from", bVar.f734b);
        map.put("id", btVar.e());
        map.put("to", "xiaomi.com");
        if (bVar.f733a) {
            map.put("kick", BuildConfig.DISABLE_CONSOLE);
        } else {
            map.put("kick", "0");
        }
        if (TextUtils.isEmpty(bVar.f5511e)) {
            map.put("client_attrs", "");
        } else {
            map.put("client_attrs", bVar.f5511e);
        }
        if (TextUtils.isEmpty(bVar.f)) {
            map.put("cloud_attrs", "");
        } else {
            map.put("cloud_attrs", bVar.f);
        }
        if (bVar.d.equals("XIAOMI-PASS") || bVar.d.equals("XMPUSH-PASS")) {
            strA = ao.a(bVar.d, null, map, bVar.h);
        } else {
            bVar.d.equals("XIAOMI-SASL");
            strA = null;
        }
        cVar.f(strA);
        btVar.a(cVar.m335a(), (String) null);
        ceVar.b(btVar);
    }

    public static void a(String str, String str2, ce ceVar) {
        bt btVar = new bt();
        btVar.c(str2);
        btVar.a(Integer.parseInt(str));
        btVar.a("UBND", (String) null);
        ceVar.b(btVar);
    }
}
