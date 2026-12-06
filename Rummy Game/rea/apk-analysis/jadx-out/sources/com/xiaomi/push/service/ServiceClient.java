package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.cr;
import com.xiaomi.push.cs;
import com.xiaomi.push.ct;
import com.xiaomi.push.cw;
import com.xiaomi.push.df;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;

/* JADX INFO: loaded from: classes3.dex */
public class ServiceClient {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ServiceClient f639a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f640a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f641a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f644a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private Messenger f645b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f5496b = df.a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
    private static long a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f642a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f643a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private boolean f646b = false;

    private ServiceClient(Context context) {
        this.f644a = false;
        this.f641a = context.getApplicationContext();
        if (m452a()) {
            com.xiaomi.channel.commonutils.logger.b.c("use miui push service");
            this.f644a = true;
        }
    }

    private Intent a() {
        if (!isMiuiPushServiceEnabled()) {
            Intent intent = new Intent(this.f641a, (Class<?>) XMPushService.class);
            intent.putExtra(bd.C, this.f641a.getPackageName());
            b();
            return intent;
        }
        Intent intent2 = new Intent();
        intent2.setPackage("com.xiaomi.xmsf");
        intent2.setClassName("com.xiaomi.xmsf", m448a());
        intent2.putExtra(bd.C, this.f641a.getPackageName());
        m450a();
        return intent2;
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m448a() {
        try {
            return this.f641a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    private String a(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(entry.getValue());
            if (i < map.size()) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i++;
        }
        return sb.toString();
    }

    private Map<String, String> a(List<NameValuePair> list) {
        HashMap map = new HashMap();
        if (list != null && list.size() > 0) {
            for (NameValuePair nameValuePair : list) {
                if (nameValuePair != null) {
                    map.put(nameValuePair.getName(), nameValuePair.getValue());
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m450a() {
        this.f641a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f641a, (Class<?>) XMPushService.class), 2, 1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private synchronized void m451a(Intent intent) {
        if (this.f646b) {
            Message messageA = a(intent);
            if (this.f643a.size() >= 50) {
                this.f643a.remove(0);
            }
            this.f643a.add(messageA);
            return;
        }
        if (this.f645b == null) {
            this.f641a.bindService(intent, new bm(this), 1);
            this.f646b = true;
            this.f643a.clear();
            this.f643a.add(a(intent));
        } else {
            try {
                this.f645b.send(a(intent));
            } catch (RemoteException unused) {
                this.f645b = null;
                this.f646b = false;
            }
        }
    }

    private void a(Intent intent, String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        intent.putExtra(bd.r, str);
        intent.putExtra(bd.f5518u, str2);
        intent.putExtra(bd.w, str3);
        intent.putExtra(bd.y, str5);
        intent.putExtra(bd.x, str4);
        intent.putExtra(bd.z, z);
        intent.putExtra(bd.G, f640a);
        intent.putExtra(bd.K, this.f642a);
        if (map != null && map.size() > 0) {
            String strA = a(map);
            if (!TextUtils.isEmpty(strA)) {
                intent.putExtra(bd.A, strA);
            }
        }
        if (map2 == null || map2.size() <= 0) {
            return;
        }
        String strA2 = a(map2);
        if (TextUtils.isEmpty(strA2)) {
            return;
        }
        intent.putExtra(bd.B, strA2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m452a() {
        if (com.xiaomi.push.w.f5536e) {
            return false;
        }
        try {
            PackageInfo packageInfo = this.f641a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            return packageInfo != null && packageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    private void b() {
        this.f641a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f641a, (Class<?>) XMPushService.class), 1, 1);
    }

    public static ServiceClient getInstance(Context context) {
        if (f639a == null) {
            f639a = new ServiceClient(context);
        }
        return f639a;
    }

    public static String getSession() {
        return f640a;
    }

    public static void setSession(String str) {
        f640a = str;
    }

    public boolean batchSendMessage(ct[] ctVarArr, boolean z) {
        if (!com.xiaomi.push.al.m94a(this.f641a)) {
            return false;
        }
        Intent intentA = a();
        int length = ctVarArr.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i = 0; i < ctVarArr.length; i++) {
            String strA = com.xiaomi.push.bm.a();
            if (!TextUtils.isEmpty(strA)) {
                cr crVar = new cr("pf", null, null, null);
                cr crVar2 = new cr("sent", null, null, null);
                crVar2.m270a(strA);
                crVar.a(crVar2);
                ctVarArr[i].a(crVar);
            }
            com.xiaomi.channel.commonutils.logger.b.c("SEND:" + ctVarArr[i].mo272a());
            bundleArr[i] = ctVarArr[i].a();
        }
        if (length <= 0) {
            return false;
        }
        intentA.setAction(bd.g);
        intentA.putExtra(bd.G, f640a);
        intentA.putExtra("ext_packets", bundleArr);
        intentA.putExtra("ext_encrypt", z);
        return startServiceSafely(intentA);
    }

    public void checkAlive() {
        Intent intentA = a();
        intentA.setAction("com.xiaomi.push.check_alive");
        startServiceSafely(intentA);
    }

    public boolean closeChannel() {
        Intent intentA = a();
        intentA.setAction(bd.i);
        return startServiceSafely(intentA);
    }

    public boolean closeChannel(String str) {
        Intent intentA = a();
        intentA.setAction(bd.i);
        intentA.putExtra(bd.f5518u, str);
        return startServiceSafely(intentA);
    }

    public boolean closeChannel(String str, String str2) {
        Intent intentA = a();
        intentA.setAction(bd.i);
        intentA.putExtra(bd.f5518u, str);
        intentA.putExtra(bd.r, str2);
        return startServiceSafely(intentA);
    }

    @Deprecated
    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return forceReconnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public boolean forceReconnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(bd.j);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        return startServiceSafely(intentA);
    }

    public boolean isMiuiPushServiceEnabled() {
        return this.f644a;
    }

    public int openChannel(String str, String str2, String str3, String str4, String str5, Map<String, String> map, Map<String, String> map2, boolean z) {
        Intent intentA = a();
        intentA.setAction(bd.d);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(intentA);
        return 0;
    }

    @Deprecated
    public int openChannel(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        return openChannel(str, str2, str3, str4, str5, a(list), a(list2), z);
    }

    @Deprecated
    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, List<NameValuePair> list, List<NameValuePair> list2) {
        resetConnection(str, str2, str3, str4, str5, z, a(list), a(list2));
    }

    public void resetConnection(String str, String str2, String str3, String str4, String str5, boolean z, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(bd.k);
        a(intentA, str, str2, str3, str4, str5, z, map, map2);
        startServiceSafely(intentA);
    }

    public boolean sendIQ(cs csVar) {
        if (!com.xiaomi.push.al.m94a(this.f641a)) {
            return false;
        }
        Intent intentA = a();
        Bundle bundleA = csVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + csVar.mo272a());
        intentA.setAction(bd.f);
        intentA.putExtra(bd.G, f640a);
        intentA.putExtra("ext_packet", bundleA);
        return startServiceSafely(intentA);
    }

    public boolean sendMessage(ct ctVar, boolean z) {
        if (!com.xiaomi.push.al.m94a(this.f641a)) {
            return false;
        }
        Intent intentA = a();
        String strA = com.xiaomi.push.bm.a();
        if (!TextUtils.isEmpty(strA)) {
            cr crVar = new cr("pf", null, null, null);
            cr crVar2 = new cr("sent", null, null, null);
            crVar2.m270a(strA);
            crVar.a(crVar2);
            ctVar.a(crVar);
        }
        Bundle bundleA = ctVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + ctVar.mo272a());
        intentA.setAction(bd.f5516e);
        intentA.putExtra(bd.G, f640a);
        intentA.putExtra("ext_packet", bundleA);
        intentA.putExtra("ext_encrypt", z);
        return startServiceSafely(intentA);
    }

    public boolean sendMessage(byte[] bArr, String str, String str2) {
        String strSubstring;
        if (!com.xiaomi.push.al.m94a(this.f641a) || bArr == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Failed to send message: message|userId|chid may be empty, or the network is unavailable.");
            return false;
        }
        Intent intentA = a();
        if (bArr == null) {
            return false;
        }
        intentA.setAction(bd.f5516e);
        intentA.putExtra(bd.G, f640a);
        intentA.putExtra("ext_raw_packet", bArr);
        int iIndexOf = str.indexOf("@");
        String strSubstring2 = null;
        String strSubstring3 = iIndexOf != -1 ? str.substring(0, iIndexOf) : null;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            strSubstring2 = str.substring(iIndexOf + 1, iLastIndexOf);
            strSubstring = str.substring(iLastIndexOf + 1);
        } else {
            strSubstring = null;
        }
        intentA.putExtra(bd.r, strSubstring3);
        intentA.putExtra(bd.s, strSubstring2);
        intentA.putExtra(bd.f5517t, strSubstring);
        StringBuilder sb = new StringBuilder();
        sb.append(f5496b);
        long j = a;
        a = 1 + j;
        sb.append(j);
        String string = sb.toString();
        intentA.putExtra("ext_pkt_id", string);
        intentA.putExtra("ext_chid", str2);
        com.xiaomi.channel.commonutils.logger.b.e("SEND: chid=" + str2 + ", packetId=" + string);
        return startServiceSafely(intentA);
    }

    public boolean sendPresence(cw cwVar) {
        if (!com.xiaomi.push.al.m94a(this.f641a)) {
            return false;
        }
        Intent intentA = a();
        Bundle bundleA = cwVar.a();
        if (bundleA == null) {
            return false;
        }
        com.xiaomi.channel.commonutils.logger.b.c("SEND:" + cwVar.mo272a());
        intentA.setAction(bd.h);
        intentA.putExtra(bd.G, f640a);
        intentA.putExtra("ext_packet", bundleA);
        return startServiceSafely(intentA);
    }

    public void setMessenger(Messenger messenger) {
        this.f642a = messenger;
    }

    public boolean startServiceSafely(Intent intent) {
        try {
            if (com.xiaomi.push.l.m438a() || Build.VERSION.SDK_INT < 26) {
                this.f641a.startService(intent);
                return true;
            }
            m451a(intent);
            return true;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            return false;
        }
    }

    @Deprecated
    public void updateChannelInfo(String str, List<NameValuePair> list, List<NameValuePair> list2) {
        updateChannelInfo(str, a(list), a(list2));
    }

    public void updateChannelInfo(String str, Map<String, String> map, Map<String, String> map2) {
        Intent intentA = a();
        intentA.setAction(bd.l);
        if (map != null) {
            String strA = a(map);
            if (!TextUtils.isEmpty(strA)) {
                intentA.putExtra(bd.A, strA);
            }
        }
        if (map2 != null) {
            String strA2 = a(map2);
            if (!TextUtils.isEmpty(strA2)) {
                intentA.putExtra(bd.B, strA2);
            }
        }
        intentA.putExtra(bd.f5518u, str);
        startServiceSafely(intentA);
    }
}
