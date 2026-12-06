package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.co;
import com.xiaomi.push.cs;
import com.xiaomi.push.ct;
import com.xiaomi.push.cu;
import com.xiaomi.push.cw;
import com.xiaomi.push.di;
import com.xiaomi.push.dk;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.ep;
import com.xiaomi.push.eu;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class XMPushService extends Service implements com.xiaomi.push.cg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f5497b = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ContentObserver f650a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.ca f652a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.ce f653a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.cf f654a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f656a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private f f657a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private k f658a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private r f659a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private t f660a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bi f662a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.j f663a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f666a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ContentObserver f671b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f669a = false;
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private int f670b = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f649a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Class f665a = XMJobService.class;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ax f661a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.service.o f664a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    Messenger f651a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Collection<ak> f668a = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ArrayList<n> f667a = new ArrayList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.ci f655a = new bx(this);

    private class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final Object f672a;

        private a() {
            this.f672a = new Object();
        }

        /* synthetic */ a(XMPushService xMPushService, bx bxVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.notifyAll in the UI thread!");
                return;
            }
            synchronized (this.f672a) {
                try {
                    this.f672a.notifyAll();
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("[Alarm] notify lock. " + e2);
                }
            }
        }

        private void a(long j) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                com.xiaomi.channel.commonutils.logger.b.d("[Alarm] Cannot perform lock.wait in the UI thread!");
                return;
            }
            synchronized (this.f672a) {
                try {
                    this.f672a.wait(j);
                } catch (InterruptedException e2) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("[Alarm] interrupt from waiting state. " + e2);
                }
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.xiaomi.channel.commonutils.logger.b.c("[Alarm] heartbeat alarm has been triggered.");
            if (!bd.q.equals(intent.getAction())) {
                com.xiaomi.channel.commonutils.logger.b.m28a("[Alarm] cancel the old ping timer");
                com.xiaomi.push.bn.a();
                return;
            }
            if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
                com.xiaomi.channel.commonutils.logger.b.c("[Alarm] Ping XMChannelService on timer");
                try {
                    Intent intent2 = new Intent(context, (Class<?>) XMPushService.class);
                    intent2.putExtra("time_stamp", System.currentTimeMillis());
                    intent2.setAction("com.xiaomi.push.timer");
                    ServiceClient.getInstance(context).startServiceSafely(intent2);
                    a(3000L);
                    com.xiaomi.channel.commonutils.logger.b.m28a("[Alarm] heartbeat alarm finish in " + (System.currentTimeMillis() - jCurrentTimeMillis));
                } catch (Throwable unused) {
                }
            }
        }
    }

    class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f673a;

        public b(az.b bVar) {
            super(9);
            this.f673a = null;
            this.f673a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind the client. " + this.f673a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            String str;
            try {
                if (!XMPushService.this.m476c()) {
                    com.xiaomi.channel.commonutils.logger.b.d("trying bind while the connection is not created, quit!");
                    return;
                }
                az.b bVarA = az.a().a(this.f673a.g, this.f673a.f734b);
                if (bVarA == null) {
                    str = "ignore bind because the channel " + this.f673a.g + " is removed ";
                } else if (bVarA.f729a == az.c.unbind) {
                    bVarA.a(az.c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f653a.a(bVarA);
                    return;
                } else {
                    str = "trying duplicate bind, ingore! " + bVarA.f729a;
                }
                com.xiaomi.channel.commonutils.logger.b.m28a(str);
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.d("Meet error when trying to bind. " + e2);
                XMPushService.this.a(10, e2);
            } catch (Throwable unused) {
            }
        }
    }

    static class c extends j {
        private final az.b a;

        public c(az.b bVar) {
            super(12);
            this.a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "bind time out. chid=" + this.a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            this.a.a(az.c.unbind, 1, 21, (String) null, (String) null);
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return TextUtils.equals(((c) obj).a.g, this.a.g);
            }
            return false;
        }

        public int hashCode() {
            return this.a.g.hashCode();
        }
    }

    class d extends j {
        private com.xiaomi.push.bt a;

        public d(com.xiaomi.push.bt btVar) {
            super(8);
            this.a = null;
            this.a = btVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            XMPushService.this.f661a.a(this.a);
        }
    }

    public class e extends j {
        e() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            if (XMPushService.this.m471a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                    return;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("should not connect. quit the job.");
        }
    }

    class f extends BroadcastReceiver {
        f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.channel.commonutils.logger.b.m28a("network changed, " + com.xiaomi.push.l.a(intent));
            XMPushService.this.onStart(intent, 1);
        }
    }

    public class g extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Exception f675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5498b;

        g(int i, Exception exc) {
            super(2);
            this.f5498b = i;
            this.f675a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            XMPushService.this.a(this.f5498b, this.f675a);
        }
    }

    class h extends j {
        h() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            XMPushService.this.c();
        }
    }

    class i extends j {
        private Intent a;

        public i(Intent intent) {
            super(15);
            this.a = null;
            this.a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "Handle intent action = " + this.a.getAction();
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            XMPushService.this.d(this.a);
        }
    }

    public static abstract class j extends com.xiaomi.push.service.o.b {
        public j(int i) {
            super(i);
        }

        public abstract String a();

        /* JADX INFO: renamed from: a */
        public abstract void mo267a();

        @Override // java.lang.Runnable
        public void run() {
            int i = this.a;
            if (i != 4 && i != 8) {
                com.xiaomi.channel.commonutils.logger.b.m29a(com.xiaomi.channel.commonutils.logger.a.a, a());
            }
            mo267a();
        }
    }

    class k extends BroadcastReceiver {
        k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            com.xiaomi.channel.commonutils.logger.b.m28a("[HB] hold short heartbeat, " + com.xiaomi.push.l.a(intent));
            if (intent == null || intent.getExtras() == null) {
                return;
            }
            XMPushService.this.onStart(intent, 1);
        }
    }

    class l extends j {
        public l() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            XMPushService.this.f664a.m544a();
        }
    }

    class m extends j {
        private cu a;

        public m(cu cuVar) {
            super(8);
            this.a = null;
            this.a = cuVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            XMPushService.this.f661a.a(this.a);
        }
    }

    public interface n {
        /* JADX INFO: renamed from: a */
        void mo532a();
    }

    class o extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f678a;

        public o(boolean z) {
            super(4);
            this.f678a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            if (XMPushService.this.m476c()) {
                try {
                    XMPushService.this.f653a.b(this.f678a);
                } catch (co e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                    XMPushService.this.a(10, e2);
                }
            }
        }
    }

    class p extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f679a;

        public p(az.b bVar) {
            super(4);
            this.f679a = null;
            this.f679a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "rebind the client. " + this.f679a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            try {
                this.f679a.a(az.c.unbind, 1, 16, (String) null, (String) null);
                XMPushService.this.f653a.a(this.f679a.g, this.f679a.f734b);
                XMPushService.this.a(XMPushService.this.new b(this.f679a), 300L);
            } catch (co e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
                XMPushService.this.a(10, e2);
            }
        }
    }

    class q extends j {
        q() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            XMPushService.this.a(11, (Exception) null);
            if (XMPushService.this.m471a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.a(xMPushService.getApplicationContext())) {
                    XMPushService.this.f();
                }
            }
        }
    }

    class r extends BroadcastReceiver {
        r() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    class s extends j {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        az.b f680a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        String f681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5499b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        String f682b;

        public s(az.b bVar, int i, String str, String str2) {
            super(9);
            this.f680a = null;
            this.f680a = bVar;
            this.f5499b = i;
            this.f681a = str;
            this.f682b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        public String a() {
            return "unbind the channel. " + this.f680a.g;
        }

        @Override // com.xiaomi.push.service.XMPushService.j
        /* JADX INFO: renamed from: a */
        public void mo267a() {
            if (this.f680a.f729a != az.c.unbind && XMPushService.this.f653a != null) {
                try {
                    XMPushService.this.f653a.a(this.f680a.g, this.f680a.f734b);
                } catch (co e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                    XMPushService.this.a(10, e2);
                }
            }
            this.f680a.a(az.c.unbind, this.f5499b, 0, this.f682b, this.f681a);
        }
    }

    class t extends BroadcastReceiver {
        t() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!XMPushService.this.f669a) {
                XMPushService.this.f669a = true;
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("[HB] wifi changed, " + com.xiaomi.push.l.a(intent));
            XMPushService.this.onStart(intent, 1);
        }
    }

    private cu a(cu cuVar, String str, String str2) {
        StringBuilder sb;
        String str3;
        az azVarA = az.a();
        List<String> listM513a = azVarA.m513a(str);
        if (listM513a.isEmpty()) {
            sb = new StringBuilder();
            str3 = "open channel should be called first before sending a packet, pkg=";
        } else {
            cuVar.o(str);
            str = cuVar.k();
            if (TextUtils.isEmpty(str)) {
                str = listM513a.get(0);
                cuVar.l(str);
            }
            az.b bVarA = azVarA.a(str, cuVar.m());
            if (m476c()) {
                if (bVarA == null || bVarA.f729a != az.c.binded) {
                    sb = new StringBuilder();
                    str3 = "drop a packet as the channel is not opened, chid=";
                } else {
                    if (TextUtils.equals(str2, bVarA.i)) {
                        return cuVar;
                    }
                    sb = new StringBuilder();
                    sb.append("invalid session. ");
                    sb.append(str2);
                }
                com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
                return null;
            }
            sb = new StringBuilder();
            str3 = "drop a packet as the channel is not connected, chid=";
        }
        sb.append(str3);
        sb.append(str);
        com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
        return null;
    }

    private az.b a(String str, Intent intent) {
        az.b bVarA = az.a().a(str, intent.getStringExtra(bd.r));
        if (bVarA == null) {
            bVarA = new az.b(this);
        }
        bVarA.g = intent.getStringExtra(bd.f5518u);
        bVarA.f734b = intent.getStringExtra(bd.r);
        bVarA.c = intent.getStringExtra(bd.w);
        bVarA.f731a = intent.getStringExtra(bd.C);
        bVarA.f5511e = intent.getStringExtra(bd.A);
        bVarA.f = intent.getStringExtra(bd.B);
        bVarA.f733a = intent.getBooleanExtra(bd.z, false);
        bVarA.h = intent.getStringExtra(bd.y);
        bVarA.i = intent.getStringExtra(bd.G);
        bVarA.d = intent.getStringExtra(bd.x);
        bVarA.f730a = this.f663a;
        bVarA.a((Messenger) intent.getParcelableExtra(bd.K));
        bVarA.f723a = getApplicationContext();
        az.a().a(bVarA);
        return bVarA;
    }

    private String a() {
        String strM436a = com.xiaomi.push.l.m436a("ro.miui.region");
        return TextUtils.isEmpty(strM436a) ? com.xiaomi.push.l.m436a("ro.product.locale.region") : strM436a;
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }
    }

    private void a(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        com.xiaomi.push.service.n.a(getApplicationContext()).m540a(extras.getString("digest"));
    }

    private void a(Intent intent, int i2) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        ee eeVar = new ee();
        try {
            ep.a(eeVar, byteArrayExtra);
            com.xiaomi.push.ab.a(getApplicationContext()).a((com.xiaomi.push.ab.a) new com.xiaomi.push.service.b(eeVar, new WeakReference(this), booleanExtra), i2);
        } catch (eu unused) {
            com.xiaomi.channel.commonutils.logger.b.d("aw_ping : send help app ping  error");
        }
    }

    private void a(com.xiaomi.push.service.a aVar) {
        String str;
        String str2;
        if (aVar == null || !TextUtils.isEmpty(aVar.b()) || TextUtils.isEmpty(aVar.a())) {
            str = "no need to check country code";
        } else {
            String strA = "com.xiaomi.xmsf".equals(getPackageName()) ? a() : com.xiaomi.push.l.b();
            if (!TextUtils.isEmpty(strA)) {
                String strName = com.xiaomi.push.l.a(strA).name();
                if (TextUtils.equals(strName, aVar.a())) {
                    aVar.b(strA);
                    str2 = "update country code";
                } else {
                    str2 = "not update country code, because not equals " + strName;
                }
                com.xiaomi.channel.commonutils.logger.b.m28a(str2);
                return;
            }
            str = "check no country code";
        }
        com.xiaomi.channel.commonutils.logger.b.b(str);
    }

    private static void a(String str) {
        String str2;
        String str3;
        if (com.xiaomi.push.o.Global.name().equals(str)) {
            com.xiaomi.push.ax.a("app.chat.global.xiaomi.net", "app.chat.global.xiaomi.net");
            str2 = "resolver.msg.global.xiaomi.net";
            com.xiaomi.push.ax.a("resolver.msg.global.xiaomi.net", "47.241.174.254:443");
            str3 = "47.241.56.51:443";
        } else if (com.xiaomi.push.o.Europe.name().equals(str)) {
            com.xiaomi.push.ax.a("fr.app.chat.global.xiaomi.net", "fr.app.chat.global.xiaomi.net");
            str2 = "fr.resolver.msg.global.xiaomi.net";
            str3 = "fr-resolver-msg-global-xiaomi-n-916220403.eu-central-1.elb.amazonaws.com";
        } else if (com.xiaomi.push.o.Russia.name().equals(str)) {
            com.xiaomi.push.ax.a("ru.app.chat.global.xiaomi.net", "ru.app.chat.global.xiaomi.net");
            str2 = "ru.resolver.msg.global.xiaomi.net";
            str3 = "107.155.52.31:443";
        } else {
            if (!com.xiaomi.push.o.India.name().equals(str)) {
                return;
            }
            com.xiaomi.push.ax.a("ru.app.chat.global.xiaomi.net", "idmb.app.chat.global.xiaomi.net");
            str2 = "mb.resolver.msg.global.xiaomi.net";
            str3 = "resolver-msg-xiaomi-net-665721575.ap-south-1.elb.amazonaws.com";
        }
        com.xiaomi.push.ax.a(str2, str3);
    }

    private void a(String str, int i2) {
        Collection<az.b> collectionM512a = az.a().m512a(str);
        if (collectionM512a != null) {
            for (az.b bVar : collectionM512a) {
                if (bVar != null) {
                    a(new s(bVar, i2, null, null));
                }
            }
        }
        az.a().m515a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) {
        try {
            com.xiaomi.push.ah.a();
            for (int i2 = 100; i2 > 0; i2--) {
                if (com.xiaomi.push.al.b(context)) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("network connectivity ok.");
                    return true;
                }
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception unused2) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m459a(String str, Intent intent) {
        az.b bVarA = az.a().a(str, intent.getStringExtra(bd.r));
        boolean z = false;
        if (bVarA == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(bd.G);
        String stringExtra2 = intent.getStringExtra(bd.y);
        if (!TextUtils.isEmpty(bVarA.i) && !TextUtils.equals(stringExtra, bVarA.i)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("session changed. old session=" + bVarA.i + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(bVarA.h)) {
            return z;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("security changed. chid = " + str + " sechash = " + com.xiaomi.push.ap.a(stringExtra2));
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private int[] m460a() {
        String[] strArrSplit;
        if (!TextUtils.isEmpty("") && (strArrSplit = "".split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(strArrSplit[0]).intValue();
                iArr[1] = Integer.valueOf(strArrSplit[1]).intValue();
                if (iArr[0] >= 0 && iArr[0] <= 23 && iArr[1] >= 0 && iArr[1] <= 23 && iArr[0] != iArr[1]) {
                    return iArr;
                }
            } catch (NumberFormatException e2) {
                com.xiaomi.channel.commonutils.logger.b.d("parse falldown time range failure: " + e2);
            }
        }
        return null;
    }

    private String b() {
        String strB;
        com.xiaomi.push.ah.a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        String strName = null;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            bf bfVarA = bf.a(this);
            strB = null;
            while (true) {
                if (!TextUtils.isEmpty(strB) && bfVarA.a() != 0) {
                    break;
                }
                if (TextUtils.isEmpty(strB)) {
                    strB = a();
                }
                try {
                    synchronized (obj) {
                        try {
                            obj.wait(100L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException unused) {
                }
            }
        } else {
            strB = com.xiaomi.push.l.b();
        }
        if (!TextUtils.isEmpty(strB)) {
            com.xiaomi.push.service.a.a(getApplicationContext()).b(strB);
            strName = com.xiaomi.push.l.a(strB).name();
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("wait region :" + strName + " cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return strName;
    }

    private void b(Intent intent) {
        long j2;
        String stringExtra = intent.getStringExtra(bd.C);
        String stringExtra2 = intent.getStringExtra(bd.G);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        az azVarA = az.a();
        com.xiaomi.push.bt btVarA = null;
        if (bundleExtra != null) {
            ct ctVar = (ct) a(new ct(bundleExtra), stringExtra, stringExtra2);
            if (ctVar == null) {
                return;
            } else {
                btVarA = com.xiaomi.push.bt.a(ctVar, azVarA.a(ctVar.k(), ctVar.m()).h);
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j2 = Long.parseLong(intent.getStringExtra(bd.r));
                } catch (NumberFormatException unused) {
                    j2 = 0;
                }
                String stringExtra3 = intent.getStringExtra(bd.s);
                String stringExtra4 = intent.getStringExtra(bd.f5517t);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                az.b bVarA = azVarA.a(stringExtra5, String.valueOf(j2));
                if (bVarA != null) {
                    com.xiaomi.push.bt btVar = new com.xiaomi.push.bt();
                    try {
                        btVar.a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    btVar.a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    btVar.a(j2, stringExtra3, stringExtra4);
                    btVar.a(intent.getStringExtra("ext_pkt_id"));
                    btVar.a(byteArrayExtra, bVarA.h);
                    com.xiaomi.channel.commonutils.logger.b.m28a("send a message: chid=" + stringExtra5 + ", packetId=" + intent.getStringExtra("ext_pkt_id"));
                    btVarA = btVar;
                }
            }
        }
        if (btVarA != null) {
            c(new bl(this, btVarA));
        }
    }

    private void b(boolean z) {
        this.f649a = SystemClock.elapsedRealtime();
        if (m476c()) {
            if (com.xiaomi.push.al.m94a((Context) this)) {
                c(new o(z));
                return;
            }
            c(new g(17, null));
        }
        a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        String str;
        com.xiaomi.push.service.a aVarA = com.xiaomi.push.service.a.a(getApplicationContext());
        String strA = aVarA.a();
        com.xiaomi.channel.commonutils.logger.b.m28a("region of cache is " + strA);
        if (TextUtils.isEmpty(strA)) {
            strA = b();
        } else {
            a(aVarA);
        }
        if (TextUtils.isEmpty(strA)) {
            this.f666a = com.xiaomi.push.o.Global.name();
        } else {
            this.f666a = strA;
            aVarA.a(strA);
            if (com.xiaomi.push.o.Global.name().equals(this.f666a)) {
                com.xiaomi.push.cf.a("app.chat.global.xiaomi.net");
            } else {
                if (com.xiaomi.push.o.Europe.name().equals(this.f666a)) {
                    str = "fr.app.chat.global.xiaomi.net";
                } else if (com.xiaomi.push.o.Russia.name().equals(this.f666a)) {
                    str = "ru.app.chat.global.xiaomi.net";
                } else if (com.xiaomi.push.o.India.name().equals(this.f666a)) {
                    str = "idmb.app.chat.global.xiaomi.net";
                }
                com.xiaomi.push.cf.a(str);
            }
        }
        if (com.xiaomi.push.o.Global.name().equals(this.f666a)) {
            com.xiaomi.push.cf.a("app.chat.global.xiaomi.net");
        }
        a(this.f666a);
        if (m467i()) {
            cj cjVar = new cj(this, 11);
            a(cjVar);
            com.xiaomi.push.service.r.a(new ck(this, cjVar));
        }
        try {
            if (com.xiaomi.push.r.m446a()) {
                this.f663a.a(this);
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    private void c(Intent intent) {
        String stringExtra = intent.getStringExtra(bd.C);
        String stringExtra2 = intent.getStringExtra(bd.G);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        int length = parcelableArrayExtra.length;
        ct[] ctVarArr = new ct[length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i2 = 0; i2 < parcelableArrayExtra.length; i2++) {
            ctVarArr[i2] = new ct((Bundle) parcelableArrayExtra[i2]);
            ctVarArr[i2] = (ct) a(ctVarArr[i2], stringExtra, stringExtra2);
            if (ctVarArr[i2] == null) {
                return;
            }
        }
        az azVarA = az.a();
        com.xiaomi.push.bt[] btVarArr = new com.xiaomi.push.bt[length];
        for (int i3 = 0; i3 < length; i3++) {
            ct ctVar = ctVarArr[i3];
            btVarArr[i3] = com.xiaomi.push.bt.a(ctVar, azVarA.a(ctVar.k(), ctVar.m()).h);
        }
        c(new com.xiaomi.push.service.c(this, btVarArr));
    }

    private void c(j jVar) {
        this.f664a.a(jVar);
    }

    private void c(boolean z) {
        try {
            if (com.xiaomi.push.r.m446a()) {
                if (!z) {
                    sendBroadcast(new Intent("miui.intent.action.NETWORK_BLOCKED"));
                    return;
                }
                sendBroadcast(new Intent("miui.intent.action.NETWORK_CONNECTED"));
                for (ak akVar : (ak[]) this.f668a.toArray(new ak[0])) {
                    akVar.mo529a();
                }
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
        }
    }

    private void d() {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            activeNetworkInfo = null;
        }
        com.xiaomi.push.service.n.a(getApplicationContext()).a(activeNetworkInfo);
        if (activeNetworkInfo != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("network changed,");
            sb.append("[type: " + activeNetworkInfo.getTypeName() + "[" + activeNetworkInfo.getSubtypeName() + "], state: " + activeNetworkInfo.getState() + "/" + activeNetworkInfo.getDetailedState());
            com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
            NetworkInfo.State state = activeNetworkInfo.getState();
            if (state == NetworkInfo.State.SUSPENDED || state == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m28a("network changed, no active network");
        }
        di.m288a((Context) this);
        this.f652a.d();
        if (com.xiaomi.push.al.m94a((Context) this)) {
            if (m476c() && m464f()) {
                b(false);
            }
            if (!m476c() && !m477d()) {
                this.f664a.a(1);
                a(new e());
            }
        } else {
            a(new g(2, null));
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Intent intent) {
        String str;
        com.xiaomi.push.service.j jVar;
        boolean z;
        int i2;
        String str2;
        j pVar;
        int i3;
        String strB;
        SharedPreferences sharedPreferences;
        String str3;
        bl blVar;
        az azVarA = az.a();
        boolean z2 = true;
        int i4 = 0;
        if (bd.d.equalsIgnoreCase(intent.getAction()) || bd.j.equalsIgnoreCase(intent.getAction())) {
            String stringExtra = intent.getStringExtra(bd.f5518u);
            if (!TextUtils.isEmpty(intent.getStringExtra(bd.y))) {
                if (TextUtils.isEmpty(stringExtra)) {
                    str = "channel id is empty, do nothing!";
                    com.xiaomi.channel.commonutils.logger.b.d(str);
                    return;
                }
                boolean zM459a = m459a(stringExtra, intent);
                az.b bVarA = a(stringExtra, intent);
                if (com.xiaomi.push.al.b(this)) {
                    if (m476c()) {
                        az.c cVar = bVarA.f729a;
                        if (cVar == az.c.unbind) {
                            pVar = new b(bVarA);
                        } else if (zM459a) {
                            pVar = new p(bVarA);
                        } else if (cVar == az.c.binding) {
                            str2 = String.format("the client is binding. %1$s %2$s.", bVarA.g, az.b.a(bVarA.f734b));
                        } else {
                            if (cVar != az.c.binded) {
                                return;
                            }
                            jVar = this.f663a;
                            z = true;
                            i2 = 0;
                        }
                        c(pVar);
                        return;
                    }
                    a(true);
                    return;
                }
                jVar = this.f663a;
                z = false;
                i2 = 2;
                jVar.a(this, bVarA, z, i2, null);
                return;
            }
            str2 = "security is empty. ignore.";
            com.xiaomi.channel.commonutils.logger.b.m28a(str2);
            return;
        }
        if (bd.i.equalsIgnoreCase(intent.getAction())) {
            String stringExtra2 = intent.getStringExtra(bd.C);
            String stringExtra3 = intent.getStringExtra(bd.f5518u);
            String stringExtra4 = intent.getStringExtra(bd.r);
            com.xiaomi.channel.commonutils.logger.b.m28a("Service called close channel chid = " + stringExtra3 + " res = " + az.b.a(stringExtra4));
            if (TextUtils.isEmpty(stringExtra3)) {
                Iterator<String> it = azVarA.m513a(stringExtra2).iterator();
                while (it.hasNext()) {
                    a(it.next(), 2);
                }
                return;
            } else if (TextUtils.isEmpty(stringExtra4)) {
                a(stringExtra3, 2);
                return;
            } else {
                a(stringExtra3, stringExtra4, 2, null, null);
                return;
            }
        }
        if (bd.f5516e.equalsIgnoreCase(intent.getAction())) {
            b(intent);
            return;
        }
        if (bd.g.equalsIgnoreCase(intent.getAction())) {
            c(intent);
            return;
        }
        if (bd.f.equalsIgnoreCase(intent.getAction())) {
            cu cuVarA = a(new cs(intent.getBundleExtra("ext_packet")), intent.getStringExtra(bd.C), intent.getStringExtra(bd.G));
            if (cuVarA == null) {
                return;
            } else {
                blVar = new bl(this, com.xiaomi.push.bt.a(cuVarA, azVarA.a(cuVarA.k(), cuVarA.m()).h));
            }
        } else {
            if (!bd.h.equalsIgnoreCase(intent.getAction())) {
                if (!bd.k.equals(intent.getAction())) {
                    String string = null;
                    bVarA = null;
                    az.b bVarA2 = null;
                    string = null;
                    if (bd.l.equals(intent.getAction())) {
                        String stringExtra5 = intent.getStringExtra(bd.C);
                        List<String> listM513a = azVarA.m513a(stringExtra5);
                        if (!listM513a.isEmpty()) {
                            String stringExtra6 = intent.getStringExtra(bd.f5518u);
                            String stringExtra7 = intent.getStringExtra(bd.r);
                            if (TextUtils.isEmpty(stringExtra6)) {
                                stringExtra6 = listM513a.get(0);
                            }
                            if (TextUtils.isEmpty(stringExtra7)) {
                                Collection<az.b> collectionM512a = azVarA.m512a(stringExtra6);
                                if (collectionM512a != null && !collectionM512a.isEmpty()) {
                                    bVarA2 = collectionM512a.iterator().next();
                                }
                            } else {
                                bVarA2 = azVarA.a(stringExtra6, stringExtra7);
                            }
                            if (bVarA2 != null) {
                                if (intent.hasExtra(bd.A)) {
                                    bVarA2.f5511e = intent.getStringExtra(bd.A);
                                }
                                if (intent.hasExtra(bd.B)) {
                                    bVarA2.f = intent.getStringExtra(bd.B);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        str3 = "open channel should be called first before update info, pkg=" + stringExtra5;
                    } else {
                        if ("android.intent.action.SCREEN_ON".equals(intent.getAction()) || "android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                            if (!"android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction()) && j() && com.xiaomi.push.bn.m214a()) {
                                    com.xiaomi.channel.commonutils.logger.b.m28a("enter falldown mode, stop alarm.");
                                    com.xiaomi.push.bn.a();
                                    return;
                                }
                                return;
                            }
                            if (j()) {
                                return;
                            }
                            com.xiaomi.channel.commonutils.logger.b.m28a("exit falldown mode, activate alarm.");
                            e();
                            if (m476c() || m477d()) {
                                return;
                            }
                            a(true);
                            return;
                        }
                        if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                            if (bf.a(getApplicationContext()).m520a() && bf.a(getApplicationContext()).a() == 0) {
                                str3 = "register without being provisioned. " + intent.getStringExtra("mipush_app_package");
                            } else {
                                byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                                String stringExtra8 = intent.getStringExtra("mipush_app_package");
                                boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                                int intExtra = intent.getIntExtra("mipush_env_type", 1);
                                com.xiaomi.push.service.s.a(this).d(stringExtra8);
                                if (!booleanExtra || "com.xiaomi.xmsf".equals(getPackageName())) {
                                    a(byteArrayExtra, stringExtra8);
                                    return;
                                }
                                pVar = new by(this, 14, intExtra, stringExtra8, byteArrayExtra);
                            }
                        } else {
                            if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                String stringExtra9 = intent.getStringExtra("mipush_app_package");
                                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                                boolean booleanExtra2 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                                if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                    com.xiaomi.push.service.s.a(this).a(stringExtra9);
                                    if (com.xiaomi.push.l.m439a(getApplicationContext())) {
                                        ac.a(stringExtra9);
                                    }
                                }
                                a(stringExtra9, byteArrayExtra2, booleanExtra2);
                                return;
                            }
                            if (!bg.a.equals(intent.getAction())) {
                                if (bg.f5519b.equals(intent.getAction())) {
                                    String stringExtra10 = intent.getStringExtra("data_cleared_pkg_name");
                                    if (TextUtils.isEmpty(stringExtra10)) {
                                        return;
                                    }
                                    try {
                                        sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                                        if (sharedPreferences != null) {
                                            try {
                                                string = sharedPreferences.getString(stringExtra10, null);
                                            } catch (Throwable th) {
                                                th = th;
                                                com.xiaomi.channel.commonutils.logger.b.m28a("Fail to get sp or appId : " + th);
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sharedPreferences = null;
                                    }
                                    if (!TextUtils.isEmpty(string)) {
                                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                        editorEdit.remove(stringExtra10);
                                        editorEdit.commit();
                                        if (ag.m489b((Context) this, stringExtra10)) {
                                            ag.m488b((Context) this, stringExtra10);
                                        }
                                        ag.m484a((Context) this, stringExtra10);
                                        if (m476c()) {
                                            try {
                                                ad.a(this, ad.b(stringExtra10, string));
                                                com.xiaomi.channel.commonutils.logger.b.m28a("send app data cleared Message pkgName is : " + stringExtra10);
                                            } catch (co e2) {
                                                com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e2);
                                                a(10, e2);
                                            }
                                        }
                                    }
                                    am.a((Context) this, stringExtra10);
                                    if (com.xiaomi.push.l.m439a(getApplicationContext())) {
                                        ac.a(stringExtra10);
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                                    String stringExtra11 = intent.getStringExtra(bd.C);
                                    int intExtra2 = intent.getIntExtra(bd.D, -2);
                                    if (TextUtils.isEmpty(stringExtra11)) {
                                        return;
                                    }
                                    if (intExtra2 >= -1) {
                                        ag.a(this, stringExtra11, intExtra2, intent.getIntExtra(bd.E, -1));
                                        return;
                                    } else {
                                        ag.a(this, stringExtra11, intent.getStringExtra(bd.I), intent.getStringExtra(bd.J));
                                        return;
                                    }
                                }
                                if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                                    String stringExtra12 = intent.getStringExtra(bd.C);
                                    String stringExtra13 = intent.getStringExtra(bd.H);
                                    if (intent.hasExtra(bd.F)) {
                                        int intExtra3 = intent.getIntExtra(bd.F, 0);
                                        strB = com.xiaomi.push.ap.b(stringExtra12 + intExtra3);
                                        i4 = intExtra3;
                                        z2 = false;
                                    } else {
                                        strB = com.xiaomi.push.ap.b(stringExtra12);
                                    }
                                    if (!TextUtils.isEmpty(stringExtra12) && TextUtils.equals(stringExtra13, strB)) {
                                        if (z2) {
                                            ag.m488b((Context) this, stringExtra12);
                                            return;
                                        } else {
                                            ag.b(this, stringExtra12, i4);
                                            return;
                                        }
                                    }
                                    str = "invalid notification for " + stringExtra12;
                                    com.xiaomi.channel.commonutils.logger.b.d(str);
                                    return;
                                }
                                if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                                    String stringExtra14 = intent.getStringExtra("mipush_app_package");
                                    if (!TextUtils.isEmpty(stringExtra14)) {
                                        com.xiaomi.push.service.s.a(this).b(stringExtra14);
                                    }
                                    if ("com.xiaomi.xmsf".equals(getPackageName())) {
                                        return;
                                    }
                                    a(19, (Exception) null);
                                    e();
                                    stopSelf();
                                    return;
                                }
                                if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                    String stringExtra15 = intent.getStringExtra("mipush_app_package");
                                    byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                                    String stringExtra16 = intent.getStringExtra("mipush_app_id");
                                    String stringExtra17 = intent.getStringExtra("mipush_app_token");
                                    if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                        com.xiaomi.push.service.s.a(this).c(stringExtra15);
                                    }
                                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                        com.xiaomi.push.service.s.a(this).e(stringExtra15);
                                        com.xiaomi.push.service.s.a(this).f(stringExtra15);
                                    }
                                    if (byteArrayExtra3 == null) {
                                        u.a(this, stringExtra15, byteArrayExtra3, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
                                        return;
                                    }
                                    u.b(stringExtra15, byteArrayExtra3);
                                    a(new com.xiaomi.push.service.t(this, stringExtra15, stringExtra16, stringExtra17, byteArrayExtra3));
                                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction()) && this.f657a == null) {
                                        this.f657a = new f();
                                        registerReceiver(this.f657a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                                    return;
                                }
                                if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                                    com.xiaomi.channel.commonutils.logger.b.m28a("[Alarm] Service called on timer");
                                    if (!j()) {
                                        com.xiaomi.push.bn.a(false);
                                        if (m464f()) {
                                            b(false);
                                        }
                                    } else if (com.xiaomi.push.bn.m214a()) {
                                        com.xiaomi.channel.commonutils.logger.b.m28a("enter falldown mode, stop alarm");
                                        com.xiaomi.push.bn.a();
                                    }
                                    a aVar = this.f656a;
                                    if (aVar != null) {
                                        aVar.a();
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                                    com.xiaomi.channel.commonutils.logger.b.m28a("Service called on check alive.");
                                    if (m464f()) {
                                        b(false);
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                                    com.xiaomi.channel.commonutils.logger.b.m28a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                                    com.xiaomi.push.bn.a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
                                    return;
                                }
                                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                                    d();
                                    return;
                                }
                                if ("miui.net.wifi.DIGEST_INFORMATION_CHANGED".equals(intent.getAction())) {
                                    a(intent);
                                    return;
                                }
                                if ("com.xiaomi.xmsf.USE_INTELLIGENT_HB".equals(intent.getAction())) {
                                    if (intent.getExtras() == null || (i3 = intent.getExtras().getInt("effectivePeriod", 0)) <= 0 || i3 > 604800) {
                                        return;
                                    }
                                    com.xiaomi.push.service.n.a(getApplicationContext()).a(i3);
                                    return;
                                }
                                if ("action_cr_config".equals(intent.getAction())) {
                                    return;
                                }
                                if (!"action_help_ping".equals(intent.getAction())) {
                                    if (bd.n.equals(intent.getAction())) {
                                        com.xiaomi.push.service.m.a(getApplicationContext(), intent);
                                        return;
                                    }
                                    return;
                                }
                                boolean booleanExtra3 = intent.getBooleanExtra("extra_help_ping_switch", false);
                                int intExtra4 = intent.getIntExtra("extra_help_ping_frequency", 0);
                                if (intExtra4 >= 0 && intExtra4 < 30) {
                                    com.xiaomi.channel.commonutils.logger.b.c("aw_ping: frquency need > 30s.");
                                    intExtra4 = 30;
                                }
                                boolean z3 = intExtra4 >= 0 ? booleanExtra3 : false;
                                com.xiaomi.channel.commonutils.logger.b.m28a("aw_ping: receive a aw_ping message. switch: " + z3 + " frequency: " + intExtra4);
                                if (!z3 || intExtra4 <= 0 || "com.xiaomi.xmsf".equals(getPackageName())) {
                                    return;
                                }
                                a(intent, intExtra4);
                                return;
                            }
                            String stringExtra18 = intent.getStringExtra("uninstall_pkg_name");
                            if (stringExtra18 == null || TextUtils.isEmpty(stringExtra18.trim())) {
                                return;
                            }
                            try {
                                PackageInfo packageInfo = getPackageManager().getPackageInfo(stringExtra18, 0);
                                if (packageInfo == null || packageInfo.applicationInfo == null || !com.xiaomi.push.i.a(this, packageInfo.packageName)) {
                                    z2 = false;
                                } else {
                                    com.xiaomi.channel.commonutils.logger.b.m28a("dual space's app uninstalled " + stringExtra18);
                                }
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                            if (!"com.xiaomi.channel".equals(stringExtra18) || az.a().m512a(BuildConfig.DISABLE_CONSOLE).isEmpty() || !z2) {
                                SharedPreferences sharedPreferences2 = getSharedPreferences("pref_registered_pkg_names", 0);
                                String string2 = sharedPreferences2.getString(stringExtra18, null);
                                if (TextUtils.isEmpty(string2) || !z2) {
                                    return;
                                }
                                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                                editorEdit2.remove(stringExtra18);
                                editorEdit2.commit();
                                if (ag.m489b((Context) this, stringExtra18)) {
                                    ag.m488b((Context) this, stringExtra18);
                                }
                                ag.m484a((Context) this, stringExtra18);
                                am.a(getApplicationContext(), stringExtra18);
                                if (!m476c() || string2 == null) {
                                    return;
                                }
                                try {
                                    ad.a(this, ad.a(stringExtra18, string2));
                                    com.xiaomi.channel.commonutils.logger.b.m28a("uninstall " + stringExtra18 + " msg sent");
                                    return;
                                } catch (co e3) {
                                    com.xiaomi.channel.commonutils.logger.b.d("Fail to send Message: " + e3.getMessage());
                                    a(10, e3);
                                    return;
                                }
                            }
                            a(BuildConfig.DISABLE_CONSOLE, 0);
                            str3 = "close the miliao channel as the app is uninstalled.";
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.m28a(str3);
                    return;
                }
                String stringExtra19 = intent.getStringExtra(bd.f5518u);
                String stringExtra20 = intent.getStringExtra(bd.r);
                if (stringExtra19 == null) {
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.m28a("request reset connection from chid = " + stringExtra19);
                az.b bVarA3 = az.a().a(stringExtra19, stringExtra20);
                if (bVarA3 == null || !bVarA3.h.equals(intent.getStringExtra(bd.y)) || bVarA3.f729a != az.c.binded) {
                    return;
                }
                com.xiaomi.push.ce ceVarM468a = m468a();
                if (ceVarM468a != null && ceVarM468a.a(SystemClock.elapsedRealtime() - 15000)) {
                    return;
                } else {
                    pVar = new q();
                }
                c(pVar);
                return;
            }
            cu cuVarA2 = a(new cw(intent.getBundleExtra("ext_packet")), intent.getStringExtra(bd.C), intent.getStringExtra(bd.G));
            if (cuVarA2 == null) {
                return;
            } else {
                blVar = new bl(this, com.xiaomi.push.bt.a(cuVarA2, azVarA.a(cuVarA2.k(), cuVarA2.m()).h));
            }
        }
        c(blVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (!m471a()) {
            com.xiaomi.push.bn.a();
        } else {
            if (com.xiaomi.push.bn.m214a()) {
                return;
            }
            com.xiaomi.push.bn.a(true);
        }
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public static boolean m463e() {
        return f5497b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        String str;
        com.xiaomi.push.ce ceVar = this.f653a;
        if (ceVar == null || !ceVar.m259b()) {
            com.xiaomi.push.ce ceVar2 = this.f653a;
            if (ceVar2 == null || !ceVar2.m260c()) {
                this.f654a.b(com.xiaomi.push.al.m91a((Context) this));
                g();
                if (this.f653a == null) {
                    az.a().a(this);
                    c(false);
                    return;
                }
                return;
            }
            str = "try to connect while is connected.";
        } else {
            str = "try to connect while connecting.";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    private boolean m464f() {
        if (SystemClock.elapsedRealtime() - this.f649a < 30000) {
            return false;
        }
        return com.xiaomi.push.al.c(this);
    }

    private void g() {
        try {
            this.f652a.a(this.f655a, new cb(this));
            this.f652a.e();
            this.f653a = this.f652a;
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.a("fail to create Slim connection", e2);
            this.f652a.b(3, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g, reason: collision with other method in class */
    public boolean m465g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.Secure.getInt(getContentResolver(), "EXTREME_POWER_MODE_ENABLE", 0) == 1;
    }

    private void h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: collision with other method in class */
    public boolean m466h() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    private void i() {
        synchronized (this.f667a) {
            this.f667a.clear();
        }
    }

    /* JADX INFO: renamed from: i, reason: collision with other method in class */
    private boolean m467i() {
        return "com.xiaomi.xmsf".equals(getPackageName()) || !com.xiaomi.push.service.s.a(this).m559b(getPackageName());
    }

    private boolean j() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && k() && !com.xiaomi.push.i.m434b((Context) this) && !com.xiaomi.push.i.m433a(getApplicationContext());
    }

    private boolean k() {
        int iIntValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i2 = this.a;
        int i3 = this.f670b;
        if (i2 > i3) {
            if (iIntValue >= i2 || iIntValue < i3) {
                return true;
            }
        } else if (i2 < i3 && iIntValue >= i2 && iIntValue < i3) {
            return true;
        }
        return false;
    }

    private boolean l() {
        TextUtils.equals(getPackageName(), "com.xiaomi.xmsf");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.ce m468a() {
        return this.f653a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public com.xiaomi.push.service.j m469a() {
        return new com.xiaomi.push.service.j();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    void m470a() {
        if (SystemClock.elapsedRealtime() - this.f649a >= com.xiaomi.push.cj.a() && com.xiaomi.push.al.c(this)) {
            b(true);
        }
    }

    public void a(int i2) {
        this.f664a.a(i2);
    }

    public void a(int i2, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        com.xiaomi.push.ce ceVar = this.f653a;
        sb.append(ceVar == null ? null : Integer.valueOf(ceVar.hashCode()));
        com.xiaomi.channel.commonutils.logger.b.m28a(sb.toString());
        com.xiaomi.push.ce ceVar2 = this.f653a;
        if (ceVar2 != null) {
            ceVar2.b(i2, exc);
            this.f653a = null;
        }
        a(7);
        a(4);
        az.a().a(this, i2);
    }

    public void a(com.xiaomi.push.bt btVar) throws co {
        com.xiaomi.push.ce ceVar = this.f653a;
        if (ceVar == null) {
            throw new co("try send msg while connection is null.");
        }
        ceVar.b(btVar);
    }

    @Override // com.xiaomi.push.cg
    public void a(com.xiaomi.push.ce ceVar) {
        com.xiaomi.channel.commonutils.logger.b.c("begin to connect...");
    }

    @Override // com.xiaomi.push.cg
    public void a(com.xiaomi.push.ce ceVar, int i2, Exception exc) {
        if (j()) {
            return;
        }
        a(false);
    }

    @Override // com.xiaomi.push.cg
    public void a(com.xiaomi.push.ce ceVar, Exception exc) {
        c(false);
        if (j()) {
            return;
        }
        a(false);
    }

    public void a(j jVar) {
        a(jVar, 0L);
    }

    public void a(j jVar, long j2) {
        try {
            this.f664a.a(jVar, j2);
        } catch (IllegalStateException e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("can't execute job err = " + e2.getMessage());
        }
    }

    public void a(n nVar) {
        synchronized (this.f667a) {
            this.f667a.add(nVar);
        }
    }

    public void a(az.b bVar) {
        if (bVar != null) {
            long jA = bVar.a();
            com.xiaomi.channel.commonutils.logger.b.m28a("schedule rebind job in " + (jA / 1000));
            a(new b(bVar), jA);
        }
    }

    public void a(String str, String str2, int i2, String str3, String str4) {
        az.b bVarA = az.a().a(str, str2);
        if (bVarA != null) {
            a(new s(bVarA, i2, str4, str3));
        }
        az.a().m516a(str, str2);
    }

    void a(String str, byte[] bArr, boolean z) {
        Collection<az.b> collectionM512a = az.a().m512a("5");
        if (collectionM512a.isEmpty()) {
            if (!z) {
                return;
            }
        } else if (collectionM512a.iterator().next().f729a == az.c.binded) {
            a(new bz(this, 4, str, bArr));
            return;
        } else if (!z) {
            return;
        }
        u.b(str, bArr);
    }

    public void a(boolean z) {
        this.f662a.a(z);
    }

    public void a(byte[] bArr, String str) {
        if (bArr == null) {
            u.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "null payload");
            com.xiaomi.channel.commonutils.logger.b.m28a("register request without payload");
            return;
        }
        eb ebVar = new eb();
        try {
            ep.a(ebVar, bArr);
            if (ebVar.f439a == dk.Registration) {
                ef efVar = new ef();
                try {
                    ep.a(efVar, ebVar.m348a());
                    a(new com.xiaomi.push.service.t(this, ebVar.b(), efVar.b(), efVar.c(), bArr));
                } catch (eu e2) {
                    com.xiaomi.channel.commonutils.logger.b.d("app register error. " + e2);
                    u.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data action error.");
                }
            } else {
                u.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " registration action required.");
                com.xiaomi.channel.commonutils.logger.b.m28a("register request with invalid payload");
            }
        } catch (eu e3) {
            com.xiaomi.channel.commonutils.logger.b.d("app register fail. " + e3);
            u.a(this, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, " data container error.");
        }
    }

    public void a(com.xiaomi.push.bt[] btVarArr) throws co {
        com.xiaomi.push.ce ceVar = this.f653a;
        if (ceVar == null) {
            throw new co("try send msg while connection is null.");
        }
        ceVar.a(btVarArr);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m471a() {
        boolean zM94a = com.xiaomi.push.al.m94a((Context) this);
        boolean z = az.a().m510a() > 0;
        boolean z2 = !m475b();
        boolean zM467i = m467i();
        boolean z3 = !m466h();
        boolean z4 = !m465g();
        boolean z5 = zM94a && z && z2 && zM467i && z3 && z4;
        if (!z5) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;!eps=%s", Boolean.valueOf(zM94a), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(zM467i), Boolean.valueOf(z3), Boolean.valueOf(z4)));
        }
        return z5;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m472a(int i2) {
        return this.f664a.m546a(i2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public com.xiaomi.push.service.j m473b() {
        return this.f663a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    void m474b() {
        com.xiaomi.push.service.n.a(getApplicationContext()).m543d();
        Iterator it = new ArrayList(this.f667a).iterator();
        while (it.hasNext()) {
            ((n) it.next()).mo532a();
        }
    }

    @Override // com.xiaomi.push.cg
    public void b(com.xiaomi.push.ce ceVar) {
        c(true);
        this.f662a.m522a();
        if (!com.xiaomi.push.bn.m214a() && !j()) {
            com.xiaomi.channel.commonutils.logger.b.m28a("reconnection successful, reactivate alarm.");
            com.xiaomi.push.bn.a(true);
        }
        Iterator<az.b> it = az.a().m511a().iterator();
        while (it.hasNext()) {
            a(new b(it.next()));
        }
        if (this.f669a || !com.xiaomi.push.l.m439a(getApplicationContext())) {
            return;
        }
        com.xiaomi.push.ab.a(getApplicationContext()).a(new cc(this));
    }

    public void b(j jVar) {
        this.f664a.a(jVar.a, jVar);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m475b() {
        try {
            Class<?> clsA = com.xiaomi.push.r.a(this, "miui.os.Build");
            return clsA.getField("IS_CM_CUSTOMIZATION_TEST").getBoolean(null) || clsA.getField("IS_CU_CUSTOMIZATION_TEST").getBoolean(null) || clsA.getField("IS_CT_CUSTOMIZATION_TEST").getBoolean(null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m476c() {
        com.xiaomi.push.ce ceVar = this.f653a;
        return ceVar != null && ceVar.m260c();
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m477d() {
        com.xiaomi.push.ce ceVar = this.f653a;
        return ceVar != null && ceVar.m259b();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f651a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] strArrSplit;
        super.onCreate();
        com.xiaomi.channel.commonutils.logger.b.a(getApplicationContext());
        com.xiaomi.push.r.a((Context) this);
        com.xiaomi.push.service.q qVarM555a = com.xiaomi.push.service.r.m555a((Context) this);
        if (qVarM555a != null) {
            com.xiaomi.push.w.a(qVarM555a.a);
        }
        bx bxVar = null;
        if (com.xiaomi.push.l.m439a(getApplicationContext())) {
            HandlerThread handlerThread = new HandlerThread("hb-alarm");
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper());
            this.f656a = new a(this, bxVar);
            registerReceiver(this.f656a, new IntentFilter(bd.q), null, handler);
            f5497b = true;
            handler.post(new cd(this));
        }
        this.f651a = new Messenger(new ce(this));
        be.a(this);
        cf cfVar = new cf(this, null, 5222, "xiaomi.com", null);
        this.f654a = cfVar;
        cfVar.a(true);
        this.f652a = new com.xiaomi.push.ca(this, this.f654a);
        this.f663a = m469a();
        com.xiaomi.push.bn.a(this);
        this.f652a.a(this);
        this.f661a = new ax(this);
        this.f662a = new bi(this);
        new com.xiaomi.push.service.k().a();
        this.f664a = new com.xiaomi.push.service.o("Connection Controller Thread");
        az azVarA = az.a();
        azVarA.b();
        azVarA.a(new cg(this));
        if (l()) {
            h();
        }
        a(new bv(this));
        if (com.xiaomi.push.l.m439a((Context) this)) {
            a(new ay());
        }
        a(new h());
        this.f668a.add(bp.a(this));
        if (m467i()) {
            this.f657a = new f();
            registerReceiver(this.f657a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        if (com.xiaomi.push.l.m439a(getApplicationContext())) {
            this.f660a = new t();
            registerReceiver(this.f660a, new IntentFilter("miui.net.wifi.DIGEST_INFORMATION_CHANGED"), "miui.net.wifi.permission.ACCESS_WIFI_DIGEST_INFO", null);
            k kVar = new k();
            this.f658a = kVar;
            registerReceiver(kVar, new IntentFilter("com.xiaomi.xmsf.USE_INTELLIGENT_HB"), "com.xiaomi.xmsf.permission.INTELLIGENT_HB", null);
        }
        com.xiaomi.push.service.n.a(getApplicationContext()).m539a();
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.Secure.getUriFor("EXTREME_POWER_MODE_ENABLE");
            if (uriFor != null) {
                this.f650a = new ch(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f650a);
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("register observer err:" + th.getMessage());
                }
            }
            Uri uriFor2 = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor2 != null) {
                this.f671b = new ci(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor2, false, this.f671b);
                } catch (Throwable th2) {
                    com.xiaomi.channel.commonutils.logger.b.d("register super-power-mode observer err:" + th2.getMessage());
                }
            }
            int[] iArrM460a = m460a();
            if (iArrM460a != null) {
                this.f659a = new r();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                registerReceiver(this.f659a, intentFilter);
                this.a = iArrM460a[0];
                this.f670b = iArrM460a[1];
                com.xiaomi.channel.commonutils.logger.b.m28a("falldown initialized: " + this.a + Constants.ACCEPT_TIME_SEPARATOR_SP + this.f670b);
            }
        }
        String str = "";
        if (qVarM555a != null) {
            try {
                if (!TextUtils.isEmpty(qVarM555a.f797a) && (strArrSplit = qVarM555a.f797a.split("@")) != null && strArrSplit.length > 0) {
                    str = strArrSplit[0];
                }
            } catch (Exception unused) {
            }
        }
        com.xiaomi.channel.commonutils.logger.b.e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", vc=" + com.xiaomi.push.g.a(getApplicationContext(), getPackageName()) + ", uuid=" + str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        f fVar = this.f657a;
        if (fVar != null) {
            a(fVar);
            this.f657a = null;
        }
        t tVar = this.f660a;
        if (tVar != null) {
            a(tVar);
            this.f660a = null;
        }
        k kVar = this.f658a;
        if (kVar != null) {
            a(kVar);
            this.f658a = null;
        }
        r rVar = this.f659a;
        if (rVar != null) {
            a(rVar);
            this.f659a = null;
        }
        a aVar = this.f656a;
        if (aVar != null) {
            a(aVar);
            this.f656a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f650a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f650a);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m28a("unregister observer err:" + th.getMessage());
            }
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f671b != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f671b);
            } catch (Throwable th2) {
                com.xiaomi.channel.commonutils.logger.b.d("unregister super-power-mode err:" + th2.getMessage());
            }
        }
        this.f668a.clear();
        this.f664a.m547b();
        a(new ca(this, 2));
        a(new l());
        az.a().b();
        az.a().a(this, 15);
        az.a().m514a();
        this.f652a.b(this);
        bn.a().m527a();
        com.xiaomi.push.bn.a();
        i();
        super.onDestroy();
        com.xiaomi.channel.commonutils.logger.b.m28a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i2) {
        i iVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            com.xiaomi.channel.commonutils.logger.b.d("onStart() with intent NULL");
        } else {
            com.xiaomi.channel.commonutils.logger.b.m28a(String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), intent.getStringExtra(bd.f5518u), intent.getStringExtra(bd.C), intent.getStringExtra("mipush_app_package")));
        }
        if (intent != null && intent.getAction() != null) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f664a.m545a()) {
                    com.xiaomi.channel.commonutils.logger.b.d("ERROR, the job controller is blocked.");
                    az.a().a(this, 14);
                    stopSelf();
                } else {
                    iVar = new i(intent);
                    a(iVar);
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                iVar = new i(intent);
                a(iVar);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 50) {
            com.xiaomi.channel.commonutils.logger.b.c("[Prefs] spend " + jCurrentTimeMillis2 + " ms, too more times.");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i2, int i3) {
        onStart(intent, i3);
        return 1;
    }
}
