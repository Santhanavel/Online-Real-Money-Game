package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.cs;
import com.xiaomi.push.ct;
import com.xiaomi.push.cu;
import com.xiaomi.push.cw;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private v a = new v();

    public static String a(az.b bVar) {
        StringBuilder sb;
        String str;
        if ("9".equals(bVar.g)) {
            sb = new StringBuilder();
            sb.append(bVar.f731a);
            str = ".permission.MIMC_RECEIVE";
        } else {
            sb = new StringBuilder();
            sb.append(bVar.f731a);
            str = ".permission.MIPUSH_RECEIVE";
        }
        sb.append(str);
        return sb.toString();
    }

    private static void a(Context context, Intent intent, az.b bVar) {
        if ("com.xiaomi.xmsf".equals(context.getPackageName())) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, a(bVar));
        }
    }

    az.b a(com.xiaomi.push.bt btVar) {
        Collection<az.b> collectionM512a = az.a().m512a(Integer.toString(btVar.a()));
        if (collectionM512a.isEmpty()) {
            return null;
        }
        Iterator<az.b> it = collectionM512a.iterator();
        if (collectionM512a.size() == 1) {
            return it.next();
        }
        String strG = btVar.g();
        while (it.hasNext()) {
            az.b next = it.next();
            if (TextUtils.equals(strG, next.f734b)) {
                return next;
            }
        }
        return null;
    }

    az.b a(cu cuVar) {
        Collection<az.b> collectionM512a = az.a().m512a(cuVar.k());
        if (collectionM512a.isEmpty()) {
            return null;
        }
        Iterator<az.b> it = collectionM512a.iterator();
        if (collectionM512a.size() == 1) {
            return it.next();
        }
        String strM = cuVar.m();
        String strL = cuVar.l();
        while (it.hasNext()) {
            az.b next = it.next();
            if (TextUtils.equals(strM, next.f734b) || TextUtils.equals(strL, next.f734b)) {
                return next;
            }
        }
        return null;
    }

    @SuppressLint({"WrongConstant"})
    public void a(Context context) {
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.service_started");
        if (com.xiaomi.push.l.m442b()) {
            intent.addFlags(16777216);
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("[Bcst] send ***.push.service_started broadcast to inform push service has started.");
        context.sendBroadcast(intent);
    }

    @SuppressLint({"DefaultLocale"})
    public void a(Context context, az.b bVar, int i) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_closed");
        intent.setPackage(bVar.f731a);
        intent.putExtra(bd.f5518u, bVar.g);
        intent.putExtra("ext_reason", i);
        intent.putExtra(bd.r, bVar.f734b);
        intent.putExtra(bd.G, bVar.i);
        if (bVar.f725a == null || !"9".equals(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.m28a(String.format("[Bcst] notify channel closed. %s,%s,%d", bVar.g, bVar.f731a, Integer.valueOf(i)));
            a(context, intent, bVar);
            return;
        }
        try {
            bVar.f725a.send(Message.obtain(null, 17, intent));
        } catch (RemoteException unused) {
            bVar.f725a = null;
            StringBuilder sb = new StringBuilder();
            sb.append("peer may died: ");
            String str = bVar.f734b;
            sb.append(str.substring(str.lastIndexOf(64)));
            com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
        }
    }

    public void a(Context context, az.b bVar, String str, String str2) {
        if (bVar == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify kick by server!");
            return;
        }
        if ("5".equalsIgnoreCase(bVar.g)) {
            com.xiaomi.channel.commonutils.logger.b.d("mipush kicked by server");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.kicked");
        intent.setPackage(bVar.f731a);
        intent.putExtra("ext_kick_type", str);
        intent.putExtra("ext_kick_reason", str2);
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(bd.r, bVar.f734b);
        intent.putExtra(bd.G, bVar.i);
        com.xiaomi.channel.commonutils.logger.b.m28a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", bVar.g, bVar.f731a, str2));
        a(context, intent, bVar);
    }

    @SuppressLint({"DefaultLocale"})
    public void a(Context context, az.b bVar, boolean z, int i, String str) {
        if ("5".equalsIgnoreCase(bVar.g)) {
            this.a.a(context, bVar, z, i, str);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.channel_opened");
        intent.setPackage(bVar.f731a);
        intent.putExtra("ext_succeeded", z);
        if (!z) {
            intent.putExtra("ext_reason", i);
        }
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("ext_reason_msg", str);
        }
        intent.putExtra("ext_chid", bVar.g);
        intent.putExtra(bd.r, bVar.f734b);
        intent.putExtra(bd.G, bVar.i);
        com.xiaomi.channel.commonutils.logger.b.m28a(String.format("[Bcst] notify channel open result. %s,%s,%b,%d", bVar.g, bVar.f731a, Boolean.valueOf(z), Integer.valueOf(i)));
        a(context, intent, bVar);
    }

    public void a(XMPushService xMPushService, String str, com.xiaomi.push.bt btVar) {
        az.b bVarA = a(btVar);
        if (bVarA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("error while notify channel closed! channel " + str + " not registered");
            return;
        }
        if ("5".equalsIgnoreCase(str)) {
            this.a.a(xMPushService, btVar, bVarA);
            return;
        }
        String str2 = bVarA.f731a;
        Intent intent = new Intent();
        intent.setAction("com.xiaomi.push.new_msg");
        intent.setPackage(str2);
        intent.putExtra("ext_rcv_timestamp", SystemClock.elapsedRealtime());
        intent.putExtra("ext_chid", str);
        intent.putExtra("ext_raw_packet", btVar.m221a(bVarA.h));
        intent.putExtra(bd.G, bVarA.i);
        intent.putExtra(bd.y, bVarA.h);
        if (bVarA.f725a != null) {
            try {
                bVarA.f725a.send(Message.obtain(null, 17, intent));
                com.xiaomi.channel.commonutils.logger.b.m28a("message was sent by messenger for chid=" + str);
                return;
            } catch (RemoteException unused) {
                bVarA.f725a = null;
                StringBuilder sb = new StringBuilder();
                sb.append("peer may died: ");
                String str3 = bVarA.f734b;
                sb.append(str3.substring(str3.lastIndexOf(64)));
                com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
            }
        }
        if ("com.xiaomi.xmsf".equals(str2)) {
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a(String.format("[Bcst] notify packet(blob) arrival. %s,%s,%s", bVarA.g, bVarA.f731a, btVar.e()));
        a(xMPushService, intent, bVarA);
    }

    public void a(XMPushService xMPushService, String str, cu cuVar) {
        String str2;
        String str3;
        az.b bVarA = a(cuVar);
        if (bVarA != null) {
            if ("5".equalsIgnoreCase(str)) {
                this.a.a(xMPushService, cuVar, bVarA);
                return;
            }
            String str4 = bVarA.f731a;
            if (cuVar instanceof ct) {
                str3 = "com.xiaomi.push.new_msg";
            } else if (cuVar instanceof cs) {
                str3 = "com.xiaomi.push.new_iq";
            } else if (cuVar instanceof cw) {
                str3 = "com.xiaomi.push.new_pres";
            } else {
                str2 = "unknown packet type, drop it";
            }
            Intent intent = new Intent();
            intent.setAction(str3);
            intent.setPackage(str4);
            intent.putExtra("ext_chid", str);
            intent.putExtra("ext_packet", cuVar.a());
            intent.putExtra(bd.G, bVarA.i);
            intent.putExtra(bd.y, bVarA.h);
            com.xiaomi.channel.commonutils.logger.b.m28a(String.format("[Bcst] notify packet arrival. %s,%s,%s", bVarA.g, bVarA.f731a, cuVar.j()));
            a(xMPushService, intent, bVarA);
            return;
        }
        str2 = "error while notify channel closed! channel " + str + " not registered";
        com.xiaomi.channel.commonutils.logger.b.d(str2);
    }
}
