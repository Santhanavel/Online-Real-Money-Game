package com.xiaomi.push;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
class bu {
    private static final boolean a = Log.isLoggable("BCompressed", 3);

    static byte[] a(bt btVar, byte[] bArr) {
        try {
            byte[] bArrA = bx.a.a(bArr);
            if (a) {
                com.xiaomi.channel.commonutils.logger.b.m29a("BCompressed", "decompress " + bArr.length + " to " + bArrA.length + " for " + btVar);
                if (btVar.f215a == 1) {
                    com.xiaomi.channel.commonutils.logger.b.m29a("BCompressed", "decompress not support upStream");
                }
            }
            return bArrA;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m29a("BCompressed", "decompress error " + e2);
            return bArr;
        }
    }
}
