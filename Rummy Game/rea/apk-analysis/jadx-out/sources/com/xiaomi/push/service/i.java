package com.xiaomi.push.service;

import com.xiaomi.push.ee;

/* JADX INFO: loaded from: classes3.dex */
public class i {
    private static a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static b f776a;

    public interface a {
        boolean a(ee eeVar);
    }

    public interface b {
    }

    public static void a(b bVar) {
        f776a = bVar;
    }

    public static boolean a(ee eeVar) {
        String str;
        if (a == null || eeVar == null) {
            str = "rc params is null, not cpra";
        } else {
            if (com.xiaomi.push.l.m439a(com.xiaomi.push.r.m444a())) {
                return a.a(eeVar);
            }
            str = "rc app not permission to cpra";
        }
        com.xiaomi.channel.commonutils.logger.b.m28a(str);
        return false;
    }
}
