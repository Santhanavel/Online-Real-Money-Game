package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.push.ap;
import com.xiaomi.push.dk;
import com.xiaomi.push.dl;
import com.xiaomi.push.dm;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.el;
import com.xiaomi.push.ep;
import com.xiaomi.push.eq;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.aw;
import com.xiaomi.push.service.bd;
import com.xiaomi.push.service.bf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ag {
    private static ag a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final ArrayList<a> f55a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f5344b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f56a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f58a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Messenger f59a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f63a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<Message> f62a = new ArrayList();
    private boolean c = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Intent f57a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Integer f60a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f61a = null;

    static class a<T extends eq<T, ?>> {
        dk a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        T f64a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f65a;

        a() {
        }
    }

    private ag(Context context) {
        this.f63a = false;
        this.f58a = null;
        this.f56a = context.getApplicationContext();
        this.f63a = m58c();
        f5344b = m59d();
        this.f58a = new ah(this, Looper.getMainLooper());
        if (com.xiaomi.push.l.m439a(context)) {
            com.xiaomi.push.service.i.a(new ai(this));
        }
        Intent intentB = b();
        if (intentB != null) {
            m57a(intentB);
        }
    }

    private synchronized int a() {
        return this.f56a.getSharedPreferences("mipush_extra", 0).getInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, -1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private Intent m52a() {
        return (!m62a() || "com.xiaomi.xmsf".equals(this.f56a.getPackageName())) ? e() : d();
    }

    private Message a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    public static synchronized ag a(Context context) {
        if (a == null) {
            a = new ag(context);
        }
        return a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private String m55a() {
        try {
            return this.f56a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m57a(Intent intent) {
        try {
            if (com.xiaomi.push.l.m438a() || Build.VERSION.SDK_INT < 26) {
                this.f56a.startService(intent);
            } else {
                c(intent);
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0071  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x0112  */
    public void a(String str, am amVar, boolean z, HashMap<String, String> map) {
        ee eeVar;
        ee eeVar2;
        byte[] bArrA;
        String str2;
        if (com.xiaomi.mipush.sdk.a.m34a(this.f56a).m41b() && com.xiaomi.push.al.m94a(this.f56a)) {
            ee eeVar3 = new ee();
            eeVar3.a(true);
            Intent intentM52a = m52a();
            if (!TextUtils.isEmpty(str)) {
                eeVar3.a(str);
                if (z) {
                    eeVar2 = new ee(str, true);
                } else {
                    eeVar = null;
                }
                switch (al.a[amVar.ordinal()]) {
                    case 1:
                        eeVar3.c(dq.DisablePushMessage.f321a);
                        eeVar.c(dq.DisablePushMessage.f321a);
                        if (map != null) {
                            eeVar3.a(map);
                            eeVar.a(map);
                        }
                        str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                        intentM52a.setAction(str2);
                        break;
                    case 2:
                        eeVar3.c(dq.EnablePushMessage.f321a);
                        eeVar.c(dq.EnablePushMessage.f321a);
                        if (map != null) {
                            eeVar3.a(map);
                            eeVar.a(map);
                        }
                        str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                        intentM52a.setAction(str2);
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        eeVar3.c(dq.ThirdPartyRegUpdate.f321a);
                        if (map != null) {
                            eeVar3.a(map);
                        }
                        break;
                }
                com.xiaomi.channel.commonutils.logger.b.e("type:" + amVar + ", " + str);
                eeVar3.b(com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
                eeVar3.d(this.f56a.getPackageName());
                a(eeVar3, dk.Notification, false, (dt) null);
                if (z) {
                    eeVar.b(com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
                    eeVar.d(this.f56a.getPackageName());
                    Context context = this.f56a;
                    bArrA = ep.a(aa.a(context, eeVar, dk.Notification, false, context.getPackageName(), com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a()));
                    if (bArrA != null) {
                        intentM52a.putExtra("mipush_payload", bArrA);
                        intentM52a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                        intentM52a.putExtra("mipush_app_id", com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
                        intentM52a.putExtra("mipush_app_token", com.xiaomi.mipush.sdk.a.m34a(this.f56a).b());
                        b(intentM52a);
                    }
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 19;
                int iOrdinal = amVar.ordinal();
                messageObtain.obj = str;
                messageObtain.arg1 = iOrdinal;
                this.f58a.sendMessageDelayed(messageObtain, 5000L);
            }
            str = aw.a();
            eeVar3.a(str);
            eeVar2 = z ? new ee(str, true) : null;
            synchronized (x.class) {
                x.a(this.f56a).m82a(str);
            }
            eeVar = eeVar2;
            switch (al.a[amVar.ordinal()]) {
                case 1:
                    eeVar3.c(dq.DisablePushMessage.f321a);
                    eeVar.c(dq.DisablePushMessage.f321a);
                    if (map != null) {
                        eeVar3.a(map);
                        eeVar.a(map);
                    }
                    str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                    intentM52a.setAction(str2);
                    break;
                case 2:
                    eeVar3.c(dq.EnablePushMessage.f321a);
                    eeVar.c(dq.EnablePushMessage.f321a);
                    if (map != null) {
                        eeVar3.a(map);
                        eeVar.a(map);
                    }
                    str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                    intentM52a.setAction(str2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    eeVar3.c(dq.ThirdPartyRegUpdate.f321a);
                    if (map != null) {
                        eeVar3.a(map);
                    }
                    break;
            }
            com.xiaomi.channel.commonutils.logger.b.e("type:" + amVar + ", " + str);
            eeVar3.b(com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
            eeVar3.d(this.f56a.getPackageName());
            a(eeVar3, dk.Notification, false, (dt) null);
            if (z) {
                eeVar.b(com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
                eeVar.d(this.f56a.getPackageName());
                Context context2 = this.f56a;
                bArrA = ep.a(aa.a(context2, eeVar, dk.Notification, false, context2.getPackageName(), com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a()));
                if (bArrA != null) {
                    intentM52a.putExtra("mipush_payload", bArrA);
                    intentM52a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    intentM52a.putExtra("mipush_app_id", com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
                    intentM52a.putExtra("mipush_app_token", com.xiaomi.mipush.sdk.a.m34a(this.f56a).b());
                    b(intentM52a);
                }
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 19;
            int iOrdinal2 = amVar.ordinal();
            messageObtain2.obj = str;
            messageObtain2.arg1 = iOrdinal2;
            this.f58a.sendMessageDelayed(messageObtain2, 5000L);
        }
    }

    private Intent b() {
        if (!"com.xiaomi.xmsf".equals(this.f56a.getPackageName())) {
            return c();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel xmsf create own channel");
        return e();
    }

    private void b(Intent intent) {
        int iA = at.a(this.f56a).a(dm.ServiceBootMode.a(), dl.START.a());
        int iA2 = a();
        boolean z = iA == dl.BIND.a() && f5344b;
        int iA3 = (z ? dl.BIND : dl.START).a();
        if (iA3 != iA2) {
            m63a(iA3);
        }
        if (z) {
            c(intent);
        } else {
            m57a(intent);
        }
    }

    private Intent c() {
        if (m62a()) {
            com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start miui channel");
            return d();
        }
        com.xiaomi.channel.commonutils.logger.b.c("pushChannel app start  own channel");
        return e();
    }

    private synchronized void c(int i) {
        this.f56a.getSharedPreferences("mipush_extra", 0).edit().putInt(Constants.EXTRA_KEY_BOOT_SERVICE_MODE, i).commit();
    }

    private synchronized void c(Intent intent) {
        if (this.c) {
            Message messageA = a(intent);
            if (this.f62a.size() >= 50) {
                this.f62a.remove(0);
            }
            this.f62a.add(messageA);
            return;
        }
        if (this.f59a == null) {
            this.f56a.bindService(intent, new ak(this), 1);
            this.c = true;
            this.f62a.clear();
            this.f62a.add(a(intent));
        } else {
            try {
                this.f59a.send(a(intent));
            } catch (RemoteException unused) {
                this.f59a = null;
                this.c = false;
            }
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m58c() {
        try {
            PackageInfo packageInfo = this.f56a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            return packageInfo != null && packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    private Intent d() {
        Intent intent = new Intent();
        String packageName = this.f56a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m55a());
        intent.putExtra("mipush_app_package", packageName);
        f();
        return intent;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private boolean m59d() {
        if (m62a()) {
            try {
                return this.f56a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private Intent e() {
        Intent intent = new Intent();
        String packageName = this.f56a.getPackageName();
        g();
        intent.setComponent(new ComponentName(this.f56a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m60e() {
        String packageName = this.f56a.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f56a.getApplicationInfo().flags & 1) != 0;
    }

    private void f() {
        try {
            PackageManager packageManager = this.f56a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f56a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    private void g() {
        try {
            PackageManager packageManager = this.f56a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f56a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m61a() {
        m57a(m52a());
    }

    public void a(int i) {
        a(i, 0);
    }

    void a(int i, int i2) {
        Intent intentM52a = m52a();
        intentM52a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM52a.putExtra(bd.C, this.f56a.getPackageName());
        intentM52a.putExtra(bd.D, i);
        intentM52a.putExtra(bd.E, i2);
        b(intentM52a);
    }

    void a(int i, String str) {
        Intent intentM52a = m52a();
        intentM52a.setAction("com.xiaomi.mipush.thirdparty");
        intentM52a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        intentM52a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        m57a(intentM52a);
    }

    public final void a(ef efVar, boolean z) {
        this.f57a = null;
        com.xiaomi.mipush.sdk.a.m34a(this.f56a).f45a = efVar.a();
        Intent intentM52a = m52a();
        byte[] bArrA = ep.a(aa.a(this.f56a, efVar, dk.Registration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m28a("register fail, because msgBytes is null.");
            return;
        }
        intentM52a.setAction("com.xiaomi.mipush.REGISTER_APP");
        intentM52a.putExtra("mipush_app_id", com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
        intentM52a.putExtra("mipush_payload", bArrA);
        intentM52a.putExtra("mipush_session", this.f61a);
        intentM52a.putExtra("mipush_env_chanage", z);
        intentM52a.putExtra("mipush_env_type", com.xiaomi.mipush.sdk.a.m34a(this.f56a).a());
        if (com.xiaomi.push.al.m94a(this.f56a) && m65b()) {
            b(intentM52a);
        } else {
            this.f57a = intentM52a;
        }
    }

    public final void a(el elVar) {
        byte[] bArrA = ep.a(aa.a(this.f56a, elVar, dk.UnRegistration));
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m28a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent intentM52a = m52a();
        intentM52a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        intentM52a.putExtra("mipush_app_id", com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
        intentM52a.putExtra("mipush_payload", bArrA);
        b(intentM52a);
    }

    public final <T extends eq<T, ?>> void a(T t2, dk dkVar, dt dtVar) {
        a(t2, dkVar, !dkVar.equals(dk.Registration), dtVar);
    }

    public <T extends eq<T, ?>> void a(T t2, dk dkVar, boolean z) {
        a aVar = new a();
        aVar.f64a = t2;
        aVar.a = dkVar;
        aVar.f65a = z;
        synchronized (f55a) {
            f55a.add(aVar);
            if (f55a.size() > 10) {
                f55a.remove(0);
            }
        }
    }

    public final <T extends eq<T, ?>> void a(T t2, dk dkVar, boolean z, dt dtVar) {
        a(t2, dkVar, z, true, dtVar, true);
    }

    public final <T extends eq<T, ?>> void a(T t2, dk dkVar, boolean z, dt dtVar, boolean z2) {
        a(t2, dkVar, z, true, dtVar, z2);
    }

    public final <T extends eq<T, ?>> void a(T t2, dk dkVar, boolean z, boolean z2, dt dtVar, boolean z3) {
        a(t2, dkVar, z, z2, dtVar, z3, this.f56a.getPackageName(), com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
    }

    public final <T extends eq<T, ?>> void a(T t2, dk dkVar, boolean z, boolean z2, dt dtVar, boolean z3, String str, String str2) {
        a(t2, dkVar, z, z2, dtVar, z3, str, str2, true);
    }

    public final <T extends eq<T, ?>> void a(T t2, dk dkVar, boolean z, boolean z2, dt dtVar, boolean z3, String str, String str2, boolean z4) {
        a(t2, dkVar, z, z2, dtVar, z3, str, str2, z4, true);
    }

    public final <T extends eq<T, ?>> void a(T t2, dk dkVar, boolean z, boolean z2, dt dtVar, boolean z3, String str, String str2, boolean z4, boolean z5) {
        if (z5 && !com.xiaomi.mipush.sdk.a.m34a(this.f56a).m43c()) {
            if (z2) {
                a(t2, dkVar, z);
                return;
            } else {
                com.xiaomi.channel.commonutils.logger.b.m28a("drop the message before initialization.");
                return;
            }
        }
        eb ebVarA = z4 ? aa.a(this.f56a, t2, dkVar, z, str, str2) : aa.b(this.f56a, t2, dkVar, z, str, str2);
        if (dtVar != null) {
            ebVarA.a(dtVar);
        }
        byte[] bArrA = ep.a(ebVarA);
        if (bArrA == null) {
            com.xiaomi.channel.commonutils.logger.b.m28a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intentM52a = m52a();
        intentM52a.setAction("com.xiaomi.mipush.SEND_MESSAGE");
        intentM52a.putExtra("mipush_payload", bArrA);
        intentM52a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
        b(intentM52a);
    }

    public final void a(String str, am amVar, c cVar) {
        x.a(this.f56a).a(amVar, "syncing");
        a(str, amVar, false, g.m72a(this.f56a, cVar));
    }

    public void a(String str, String str2) {
        Intent intentM52a = m52a();
        intentM52a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM52a.putExtra(bd.C, this.f56a.getPackageName());
        intentM52a.putExtra(bd.I, str);
        intentM52a.putExtra(bd.J, str2);
        b(intentM52a);
    }

    public final void a(boolean z) {
        a(z, (String) null);
    }

    public final void a(boolean z, String str) {
        am amVar;
        if (z) {
            x.a(this.f56a).a(am.DISABLE_PUSH, "syncing");
            x.a(this.f56a).a(am.ENABLE_PUSH, "");
            amVar = am.DISABLE_PUSH;
        } else {
            x.a(this.f56a).a(am.ENABLE_PUSH, "syncing");
            x.a(this.f56a).a(am.DISABLE_PUSH, "");
            amVar = am.ENABLE_PUSH;
        }
        a(str, amVar, true, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m62a() {
        return this.f63a && 1 == com.xiaomi.mipush.sdk.a.m34a(this.f56a).a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m63a(int i) {
        if (!com.xiaomi.mipush.sdk.a.m34a(this.f56a).m41b()) {
            return false;
        }
        c(i);
        ee eeVar = new ee();
        eeVar.a(aw.a());
        eeVar.b(com.xiaomi.mipush.sdk.a.m34a(this.f56a).m35a());
        eeVar.d(this.f56a.getPackageName());
        eeVar.c(dq.ClientABTest.f321a);
        HashMap map = new HashMap();
        eeVar.f458a = map;
        map.put("boot_mode", i + "");
        a(this.f56a).a(eeVar, dk.Notification, false, (dt) null);
        return true;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public final void m64b() {
        Intent intentM52a = m52a();
        intentM52a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        b(intentM52a);
    }

    public void b(int i) {
        Intent intentM52a = m52a();
        intentM52a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM52a.putExtra(bd.C, this.f56a.getPackageName());
        intentM52a.putExtra(bd.F, i);
        intentM52a.putExtra(bd.H, ap.b(this.f56a.getPackageName() + i));
        b(intentM52a);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m65b() {
        if (!m62a() || !m60e()) {
            return true;
        }
        if (this.f60a == null) {
            Integer numValueOf = Integer.valueOf(bf.a(this.f56a).a());
            this.f60a = numValueOf;
            if (numValueOf.intValue() == 0) {
                this.f56a.getContentResolver().registerContentObserver(bf.a(this.f56a).m519a(), false, new aj(this, new Handler(Looper.getMainLooper())));
            }
        }
        return this.f60a.intValue() != 0;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m66c() {
        Intent intent = this.f57a;
        if (intent != null) {
            b(intent);
            this.f57a = null;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m67d() {
        synchronized (f55a) {
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            for (a aVar : f55a) {
                a(aVar.f64a, aVar.a, aVar.f65a, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f55a.clear();
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public void m68e() {
        Intent intentM52a = m52a();
        intentM52a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM52a.putExtra(bd.C, this.f56a.getPackageName());
        intentM52a.putExtra(bd.H, ap.b(this.f56a.getPackageName()));
        b(intentM52a);
    }
}
