package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.clevertap.android.xps.BuildConfig;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class az {
    private static az a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ConcurrentHashMap<String, HashMap<String, b>> f722a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f721a = new ArrayList();

    public interface a {
        void a();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Context f723a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Messenger f725a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService f727a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public j f730a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f731a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f733a;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f734b;
        public String c;
        public String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f5511e;
        public String f;
        public String g;
        public String h;
        public String i;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        c f729a = c.unbind;
        private int a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<a> f732a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f5510b = null;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f735b = false;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private XMPushService.c f726a = new XMPushService.c(this);

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        IBinder.DeathRecipient f724a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final C0312b f728a = new C0312b();

        public interface a {
            void a(c cVar, c cVar2, int i);
        }

        /* JADX INFO: renamed from: com.xiaomi.push.service.az$b$b, reason: collision with other inner class name */
        class C0312b extends XMPushService.j {

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            String f736a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5512b;

            /* JADX INFO: renamed from: b, reason: collision with other field name */
            String f737b;
            int c;

            public C0312b() {
                super(0);
            }

            public XMPushService.j a(int i, int i2, String str, String str2) {
                this.f5512b = i;
                this.c = i2;
                this.f737b = str2;
                this.f736a = str;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            public String a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.j
            /* JADX INFO: renamed from: a */
            public void mo267a() {
                if (b.this.a(this.f5512b, this.c, this.f737b)) {
                    b.this.a(this.f5512b, this.c, this.f736a, this.f737b);
                    return;
                }
                com.xiaomi.channel.commonutils.logger.b.b(" ignore notify client :" + b.this.g);
            }
        }

        class c implements IBinder.DeathRecipient {
            final Messenger a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            final b f738a;

            c(b bVar, Messenger messenger) {
                this.f738a = bVar;
                this.a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                com.xiaomi.channel.commonutils.logger.b.b("peer died, chid = " + this.f738a.g);
                b.this.f727a.a(new bb(this, 0), 0L);
                if ("9".equals(this.f738a.g) && "com.xiaomi.xmsf".equals(b.this.f727a.getPackageName())) {
                    b.this.f727a.a(new bc(this, 0), 60000L);
                }
            }
        }

        public b() {
        }

        public b(XMPushService xMPushService) {
            this.f727a = xMPushService;
            a(new ba(this));
        }

        public static String a(String str) {
            int iLastIndexOf;
            return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf("/")) == -1) ? "" : str.substring(iLastIndexOf + 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(int i, int i2, String str, String str2) {
            c cVar = this.f729a;
            this.f5510b = cVar;
            if (i == 2) {
                this.f730a.a(this.f723a, this, i2);
                return;
            }
            if (i == 3) {
                this.f730a.a(this.f723a, this, str2, str);
                return;
            }
            if (i == 1) {
                boolean z = cVar == c.binded;
                if (!z && "wait".equals(str2)) {
                    this.a++;
                } else if (z) {
                    this.a = 0;
                    if (this.f725a != null) {
                        try {
                            this.f725a.send(Message.obtain(null, 16, this.f727a.f651a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f730a.a(this.f727a, this, z, i2, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(int i, int i2, String str) {
            boolean z;
            StringBuilder sb;
            String str2;
            c cVar = this.f5510b;
            if (cVar == null || !(z = this.f735b)) {
                return true;
            }
            if (cVar == this.f729a) {
                sb = new StringBuilder();
                str2 = " status recovered, don't notify client:";
            } else {
                if (this.f725a != null && z) {
                    com.xiaomi.channel.commonutils.logger.b.b("Peer alive notify status to client:" + this.g);
                    return true;
                }
                sb = new StringBuilder();
                str2 = "peer died, ignore notify ";
            }
            sb.append(str2);
            sb.append(this.g);
            com.xiaomi.channel.commonutils.logger.b.b(sb.toString());
            return false;
        }

        private boolean b(int i, int i2, String str) {
            if (i == 1) {
                return (this.f729a == c.binded || !this.f727a.m476c() || i2 == 21 || (i2 == 7 && "wait".equals(str))) ? false : true;
            }
            if (i == 2) {
                return this.f727a.m476c();
            }
            if (i != 3) {
                return false;
            }
            return !"wait".equals(str);
        }

        public long a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((long) ((this.a + 1) * 15))) * 1000;
        }

        public String a(int i) {
            if (i == 1) {
                return "OPEN";
            }
            if (i != 2) {
                return i != 3 ? "unknown" : "KICK";
            }
            return "CLOSE";
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        void m518a() {
            try {
                Messenger messenger = this.f725a;
                if (messenger != null && this.f724a != null) {
                    messenger.getBinder().unlinkToDeath(this.f724a, 0);
                }
            } catch (Exception unused) {
            }
            this.f5510b = null;
        }

        void a(Messenger messenger) {
            m518a();
            try {
                if (messenger != null) {
                    this.f725a = messenger;
                    this.f735b = true;
                    this.f724a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f724a, 0);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.b("peer linked with old sdk chid = " + this.g);
                }
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.b("peer linkToDeath err: " + e2.getMessage());
                this.f725a = null;
                this.f735b = false;
            }
        }

        public void a(a aVar) {
            synchronized (this.f732a) {
                this.f732a.add(aVar);
            }
        }

        public void a(c cVar, int i, int i2, String str, String str2) {
            boolean z;
            synchronized (this.f732a) {
                Iterator<a> it = this.f732a.iterator();
                while (it.hasNext()) {
                    it.next().a(this.f729a, cVar, i2);
                }
            }
            c cVar2 = this.f729a;
            int i3 = 0;
            if (cVar2 != cVar) {
                com.xiaomi.channel.commonutils.logger.b.m28a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, a(i), bd.a(i2), str, str2, this.g));
                this.f729a = cVar;
            }
            if (this.f730a == null) {
                com.xiaomi.channel.commonutils.logger.b.d("status changed while the client dispatcher is missing");
                return;
            }
            if (cVar == c.binding) {
                return;
            }
            if (this.f5510b != null && (z = this.f735b)) {
                i3 = (this.f725a == null || !z) ? BuildConfig.VERSION_CODE : RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
            }
            this.f727a.b(this.f728a);
            if (b(i, i2, str2)) {
                a(i, i2, str, str2);
            } else {
                this.f727a.a(this.f728a.a(i, i2, str, str2), i3);
            }
        }
    }

    public enum c {
        unbind,
        binding,
        binded
    }

    private az() {
    }

    public static synchronized az a() {
        if (a == null) {
            a = new az();
        }
        return a;
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("@");
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized int m510a() {
        return this.f722a.size();
    }

    public synchronized b a(String str, String str2) {
        HashMap<String, b> map = this.f722a.get(str);
        if (map == null) {
            return null;
        }
        return map.get(a(str2));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized ArrayList<b> m511a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        Iterator<HashMap<String, b>> it = this.f722a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized Collection<b> m512a(String str) {
        if (this.f722a.containsKey(str)) {
            return ((HashMap) this.f722a.get(str).clone()).values();
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<String> m513a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<HashMap<String, b>> it = this.f722a.values().iterator();
        while (it.hasNext()) {
            for (b bVar : it.next().values()) {
                if (str.equals(bVar.f731a)) {
                    arrayList.add(bVar.g);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m514a() {
        Iterator<b> it = m511a().iterator();
        while (it.hasNext()) {
            it.next().m518a();
        }
        this.f722a.clear();
    }

    public synchronized void a(Context context) {
        Iterator<HashMap<String, b>> it = this.f722a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(Context context, int i) {
        Iterator<HashMap<String, b>> it = this.f722a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().a(c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    public synchronized void a(a aVar) {
        this.f721a.add(aVar);
    }

    public synchronized void a(b bVar) {
        HashMap<String, b> map = this.f722a.get(bVar.g);
        if (map == null) {
            map = new HashMap<>();
            this.f722a.put(bVar.g, map);
        }
        map.put(a(bVar.f734b), bVar);
        com.xiaomi.channel.commonutils.logger.b.m28a("add active client. " + bVar.f731a);
        Iterator<a> it = this.f721a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m515a(String str) {
        HashMap<String, b> map = this.f722a.get(str);
        if (map != null) {
            Iterator<b> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().m518a();
            }
            map.clear();
            this.f722a.remove(str);
        }
        Iterator<a> it2 = this.f721a.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m516a(String str, String str2) {
        HashMap<String, b> map = this.f722a.get(str);
        if (map != null) {
            b bVar = map.get(a(str2));
            if (bVar != null) {
                bVar.m518a();
            }
            map.remove(a(str2));
            if (map.isEmpty()) {
                this.f722a.remove(str);
            }
        }
        Iterator<a> it = this.f721a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public synchronized void b() {
        this.f721a.clear();
    }
}
