package com.xiaomi.push;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class ep {
    public static short a(Context context, eb ebVar) {
        return a(context, ebVar.f446b);
    }

    public static short a(Context context, String str) {
        return (short) (g.a(context, str, false).a() + 0 + (aa.b(context) ? 4 : 0) + (aa.a(context) ? 8 : 0) + (com.xiaomi.push.service.aq.m498a(context) ? 16 : 0));
    }

    public static <T extends eq<T, ?>> void a(T t2, byte[] bArr) {
        if (bArr == null) {
            throw new eu("the message byte is empty.");
        }
        new et(new fg.a(true, true, bArr.length)).a(t2, bArr);
    }

    public static <T extends eq<T, ?>> byte[] a(T t2) {
        if (t2 == null) {
            return null;
        }
        try {
            return new ev(new ew.a()).a(t2);
        } catch (eu e2) {
            com.xiaomi.channel.commonutils.logger.b.a("convertThriftObjectToBytes catch TException.", e2);
            return null;
        }
    }
}
