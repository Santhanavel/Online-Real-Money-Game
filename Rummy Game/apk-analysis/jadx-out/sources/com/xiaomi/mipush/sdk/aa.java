package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.dk;
import com.xiaomi.push.dv;
import com.xiaomi.push.dw;
import com.xiaomi.push.dx;
import com.xiaomi.push.ea;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;
import com.xiaomi.push.eg;
import com.xiaomi.push.eh;
import com.xiaomi.push.ei;
import com.xiaomi.push.ek;
import com.xiaomi.push.em;
import com.xiaomi.push.eo;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class aa {
    protected static <T extends eq<T, ?>> eb a(Context context, T t2, dk dkVar) {
        return a(context, t2, dkVar, !dkVar.equals(dk.Registration), context.getPackageName(), a.m34a(context).m35a());
    }

    protected static <T extends eq<T, ?>> eb a(Context context, T t2, dk dkVar, boolean z, String str, String str2) {
        return a(context, t2, dkVar, z, str, str2, true);
    }

    protected static <T extends eq<T, ?>> eb a(Context context, T t2, dk dkVar, boolean z, String str, String str2, boolean z2) {
        String str3;
        byte[] bArrA = ep.a(t2);
        if (bArrA != null) {
            eb ebVar = new eb();
            if (z) {
                String strD = a.m34a(context).d();
                if (TextUtils.isEmpty(strD)) {
                    str3 = "regSecret is empty, return null";
                } else {
                    try {
                        bArrA = com.xiaomi.push.h.b(com.xiaomi.push.an.a(strD), bArrA);
                    } catch (Exception unused) {
                        com.xiaomi.channel.commonutils.logger.b.d("encryption error. ");
                    }
                }
            }
            dv dvVar = new dv();
            dvVar.f369a = 5L;
            dvVar.f370a = "fakeid";
            ebVar.a(dvVar);
            ebVar.a(ByteBuffer.wrap(bArrA));
            ebVar.a(dkVar);
            ebVar.b(z2);
            ebVar.b(str);
            ebVar.a(z);
            ebVar.a(str2);
            return ebVar;
        }
        str3 = "invoke convertThriftObjectToBytes method, return null.";
        com.xiaomi.channel.commonutils.logger.b.m28a(str3);
        return null;
    }

    public static eq a(Context context, eb ebVar) {
        byte[] bArrM348a;
        if (ebVar.m350b()) {
            byte[] bArrA = g.a(context, ebVar, c.ASSEMBLE_PUSH_FCM);
            if (bArrA == null) {
                bArrA = com.xiaomi.push.an.a(a.m34a(context).d());
            }
            try {
                bArrM348a = com.xiaomi.push.h.a(bArrA, ebVar.m348a());
            } catch (Exception e2) {
                throw new o("the aes decrypt failed.", e2);
            }
        } else {
            bArrM348a = ebVar.m348a();
        }
        eq eqVarA = a(ebVar.a(), ebVar.f447b);
        if (eqVarA != null) {
            ep.a(eqVarA, bArrM348a);
        }
        return eqVarA;
    }

    private static eq a(dk dkVar, boolean z) {
        switch (ab.a[dkVar.ordinal()]) {
            case 1:
                return new eg();
            case 2:
                return new em();
            case 3:
                return new ek();
            case 4:
                return new eo();
            case 5:
                return new ei();
            case 6:
                return new dw();
            case 7:
                return new ea();
            case 8:
                return new eh();
            case 9:
                if (z) {
                    return new ee();
                }
                dx dxVar = new dx();
                dxVar.a(true);
                return dxVar;
            case 10:
                return new ea();
            default:
                return null;
        }
    }

    protected static <T extends eq<T, ?>> eb b(Context context, T t2, dk dkVar, boolean z, String str, String str2) {
        return a(context, t2, dkVar, z, str, str2, false);
    }
}
