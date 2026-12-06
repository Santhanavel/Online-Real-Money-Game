package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.eb;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ac {
    private static a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static b f691a;

    public interface a {
        Map<String, String> a(Context context, eb ebVar);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        void m480a(Context context, eb ebVar);

        boolean a(Context context, eb ebVar, boolean z);
    }

    public interface b {
        void a(eb ebVar);

        void a(String str);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        boolean m481a(eb ebVar);
    }

    public static Map<String, String> a(Context context, eb ebVar) {
        a aVar = a;
        if (aVar != null && ebVar != null) {
            return aVar.a(context, ebVar);
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("pepa listener or container is null");
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m478a(Context context, eb ebVar) {
        a aVar = a;
        if (aVar == null || ebVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m28a("handle msg wrong");
        } else {
            aVar.m480a(context, ebVar);
        }
    }

    public static void a(eb ebVar) {
        b bVar = f691a;
        if (bVar == null || ebVar == null) {
            com.xiaomi.channel.commonutils.logger.b.m28a("pepa clearMessage is null");
        } else {
            bVar.a(ebVar);
        }
    }

    public static void a(String str) {
        b bVar = f691a;
        if (bVar == null || str == null) {
            com.xiaomi.channel.commonutils.logger.b.m28a("pepa clearMessage is null");
        } else {
            bVar.a(str);
        }
    }

    public static boolean a(Context context, eb ebVar, boolean z) {
        a aVar = a;
        if (aVar != null && ebVar != null) {
            return aVar.a(context, ebVar, z);
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("pepa judement listener or container is null");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m479a(eb ebVar) {
        b bVar = f691a;
        if (bVar != null && ebVar != null) {
            return bVar.m481a(ebVar);
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("pepa handleReceiveMessage is null");
        return false;
    }
}
