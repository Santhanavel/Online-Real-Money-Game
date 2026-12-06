package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.co;
import com.xiaomi.push.cu;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.dv;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import com.xiaomi.push.eu;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class ad {
    static com.xiaomi.push.bt a(XMPushService xMPushService, byte[] bArr) {
        eb ebVar = new eb();
        try {
            ep.a(ebVar, bArr);
            return a(r.m555a((Context) xMPushService), xMPushService, ebVar);
        } catch (eu e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            return null;
        }
    }

    static com.xiaomi.push.bt a(q qVar, Context context, eb ebVar) {
        try {
            com.xiaomi.push.bt btVar = new com.xiaomi.push.bt();
            btVar.a(5);
            btVar.c(qVar.f797a);
            btVar.b(a(ebVar));
            btVar.a("SECMSG", "message");
            String str = qVar.f797a;
            ebVar.f441a.f370a = str.substring(0, str.indexOf("@"));
            ebVar.f441a.f374c = str.substring(str.indexOf("/") + 1);
            btVar.a(ep.a(ebVar), qVar.c);
            btVar.a((short) 1);
            com.xiaomi.channel.commonutils.logger.b.m28a("try send mi push message. packagename:" + ebVar.f446b + " action:" + ebVar.f439a);
            return btVar;
        } catch (NullPointerException e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            return null;
        }
    }

    static eb a(String str, String str2) {
        ee eeVar = new ee();
        eeVar.b(str2);
        eeVar.c("package uninstalled");
        eeVar.a(cu.i());
        eeVar.a(false);
        return a(str, str2, eeVar, dk.Notification);
    }

    static <T extends eq<T, ?>> eb a(String str, String str2, T t2, dk dkVar) {
        return a(str, str2, t2, dkVar, true);
    }

    private static <T extends eq<T, ?>> eb a(String str, String str2, T t2, dk dkVar, boolean z) {
        byte[] bArrA = ep.a(t2);
        eb ebVar = new eb();
        dv dvVar = new dv();
        dvVar.f369a = 5L;
        dvVar.f370a = "fakeid";
        ebVar.a(dvVar);
        ebVar.a(ByteBuffer.wrap(bArrA));
        ebVar.a(dkVar);
        ebVar.b(z);
        ebVar.b(str);
        ebVar.a(false);
        ebVar.a(str2);
        return ebVar;
    }

    private static String a(eb ebVar) {
        Map<String, String> map;
        dt dtVar = ebVar.f440a;
        if (dtVar != null && (map = dtVar.f360b) != null) {
            String str = map.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ebVar.f446b;
    }

    static String a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }

    static void a(XMPushService xMPushService) {
        q qVarM555a = r.m555a(xMPushService.getApplicationContext());
        if (qVarM555a != null) {
            az.b bVarA = r.m555a(xMPushService.getApplicationContext()).a(xMPushService);
            com.xiaomi.channel.commonutils.logger.b.m28a("prepare account. " + bVarA.f731a);
            a(xMPushService, bVarA);
            az.a().a(bVarA);
            bp.a(xMPushService).a(new ae("GAID", 172800L, xMPushService, qVarM555a));
        }
    }

    static void a(XMPushService xMPushService, eb ebVar) {
        com.xiaomi.push.ce ceVarM468a = xMPushService.m468a();
        if (ceVarM468a == null) {
            throw new co("try send msg while connection is null.");
        }
        if (!ceVarM468a.mo249a()) {
            throw new co("Don't support XMPP connection.");
        }
        com.xiaomi.push.bt btVarA = a(r.m555a((Context) xMPushService), xMPushService, ebVar);
        if (btVarA != null) {
            ceVarM468a.b(btVarA);
        }
    }

    static void a(XMPushService xMPushService, az.b bVar) {
        bVar.a((Messenger) null);
        bVar.a(new af(xMPushService));
    }

    static void a(XMPushService xMPushService, String str, byte[] bArr) throws co {
        com.xiaomi.push.ce ceVarM468a = xMPushService.m468a();
        if (ceVarM468a == null) {
            throw new co("try send msg while connection is null.");
        }
        if (!ceVarM468a.mo249a()) {
            throw new co("Don't support XMPP connection.");
        }
        com.xiaomi.push.bt btVarA = a(xMPushService, bArr);
        if (btVarA != null) {
            ceVarM468a.b(btVarA);
        } else {
            u.a(xMPushService, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "not a valid message");
        }
    }

    static eb b(String str, String str2) {
        ee eeVar = new ee();
        eeVar.b(str2);
        eeVar.c(dq.AppDataCleared.f321a);
        eeVar.a(aw.a());
        eeVar.a(false);
        return a(str, str2, eeVar, dk.Notification);
    }

    static <T extends eq<T, ?>> eb b(String str, String str2, T t2, dk dkVar) {
        return a(str, str2, t2, dkVar, false);
    }
}
