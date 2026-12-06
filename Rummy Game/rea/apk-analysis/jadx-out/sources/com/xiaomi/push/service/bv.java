package com.xiaomi.push.service;

import android.content.Context;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.dq;
import com.xiaomi.push.ee;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bv implements XMPushService.n {
    private static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final boolean f765a = Log.isLoggable("UNDatas", 3);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Map<Integer, Map<String, List<String>>> f764a = new HashMap();

    public bv(Context context) {
        a = context;
    }

    private static ee a(String str, String str2, String str3, String str4) {
        ee eeVar = new ee();
        if (str3 != null) {
            eeVar.c(str3);
        }
        if (str != null) {
            eeVar.b(str);
        }
        if (str2 != null) {
            eeVar.a(str2);
        }
        if (str4 != null) {
            eeVar.d(str4);
        }
        eeVar.a(false);
        return eeVar;
    }

    private static void a(Context context, ee eeVar) {
        if (f765a) {
            com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload message notification:" + eeVar);
        }
        com.xiaomi.push.ab.a(context).a(new bw(eeVar));
    }

    private static void b() {
        HashMap map = new HashMap();
        map.putAll(f764a);
        if (map.size() > 0) {
            for (Integer num : map.keySet()) {
                Map map2 = (Map) map.get(num);
                if (map2 != null && map2.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (String str : map2.keySet()) {
                        sb.append(str);
                        sb.append(Constants.COLON_SEPARATOR);
                        List list = (List) map2.get(str);
                        if (!com.xiaomi.push.s.a(list)) {
                            for (int i = 0; i < list.size(); i++) {
                                if (i != 0) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                sb.append((String) list.get(i));
                            }
                        }
                        sb.append(";");
                    }
                    ee eeVarA = a(null, aw.a(), dq.NotificationRemoved.f321a, null);
                    eeVarA.a("removed_reason", String.valueOf(num));
                    eeVarA.a("all_delete_msgId_appId", sb.toString());
                    com.xiaomi.channel.commonutils.logger.b.b("UNDatas upload all removed messages reason: " + num + " allIds: " + sb.toString());
                    a(a, eeVarA);
                }
                f764a.remove(num);
            }
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.n
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo532a() {
        if (f764a.size() > 0) {
            synchronized (f764a) {
                b();
            }
        }
    }
}
