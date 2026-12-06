package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class n {
    private static volatile n a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Context f75a;

    private n(Context context) {
        this.f75a = context.getApplicationContext();
    }

    private static n a(Context context) {
        if (a == null) {
            synchronized (n.class) {
                if (a == null) {
                    a = new n(context);
                }
            }
        }
        return a;
    }

    public static void a(Context context, eb ebVar) {
        a(context).a(ebVar, 0, true);
    }

    public static void a(Context context, eb ebVar, boolean z) {
        a(context).a(ebVar, 1, z);
    }

    private void a(eb ebVar, int i, boolean z) {
        if (com.xiaomi.push.l.m439a(this.f75a) || !com.xiaomi.push.l.m438a() || ebVar == null || ebVar.f439a != dk.SendMessage || ebVar.m342a() == null || !z) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("click to start activity result:" + String.valueOf(i));
        ee eeVar = new ee(ebVar.m342a().m309a(), false);
        eeVar.c(dq.SDK_START_ACTIVITY.f321a);
        eeVar.b(ebVar.m343a());
        eeVar.d(ebVar.f446b);
        HashMap map = new HashMap();
        eeVar.f458a = map;
        map.put("result", String.valueOf(i));
        ag.a(this.f75a).a(eeVar, dk.Notification, false, false, null, true, ebVar.f446b, ebVar.f442a, true, false);
    }

    public static void b(Context context, eb ebVar, boolean z) {
        a(context).a(ebVar, 2, z);
    }

    public static void c(Context context, eb ebVar, boolean z) {
        a(context).a(ebVar, 3, z);
    }

    public static void d(Context context, eb ebVar, boolean z) {
        a(context).a(ebVar, 4, z);
    }

    public static void e(Context context, eb ebVar, boolean z) {
        n nVarA;
        int i;
        a aVarM34a = a.m34a(context);
        if (TextUtils.isEmpty(aVarM34a.m42c()) || TextUtils.isEmpty(aVarM34a.d())) {
            nVarA = a(context);
            i = 6;
        } else {
            boolean zM46f = aVarM34a.m46f();
            nVarA = a(context);
            i = zM46f ? 7 : 5;
        }
        nVarA.a(ebVar, i, z);
    }
}
