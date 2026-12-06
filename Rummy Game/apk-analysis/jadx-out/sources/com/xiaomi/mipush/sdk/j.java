package com.xiaomi.mipush.sdk;

import com.xiaomi.push.dm;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static HashMap<c, a> a = new HashMap<>();

    static class a {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5348b;

        public a(String str, String str2) {
            this.a = str;
            this.f5348b = str2;
        }
    }

    static {
        a(c.ASSEMBLE_PUSH_HUAWEI, new a("com.xiaomi.assemble.control.HmsPushManager", "newInstance"));
        a(c.ASSEMBLE_PUSH_FCM, new a("com.xiaomi.assemble.control.FCMPushManager", "newInstance"));
        a(c.ASSEMBLE_PUSH_COS, new a("com.xiaomi.assemble.control.COSPushManager", "newInstance"));
        a(c.ASSEMBLE_PUSH_FTOS, new a("com.xiaomi.assemble.control.FTOSPushManager", "newInstance"));
    }

    public static am a(c cVar) {
        int i = k.a[cVar.ordinal()];
        if (i == 1) {
            return am.UPLOAD_HUAWEI_TOKEN;
        }
        if (i == 2) {
            return am.UPLOAD_FCM_TOKEN;
        }
        if (i == 3) {
            return am.UPLOAD_COS_TOKEN;
        }
        if (i != 4) {
            return null;
        }
        return am.UPLOAD_FTOS_TOKEN;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static a m79a(c cVar) {
        return a.get(cVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static dm m80a(c cVar) {
        return null;
    }

    private static void a(c cVar, a aVar) {
        if (aVar != null) {
            a.put(cVar, aVar);
        }
    }
}
