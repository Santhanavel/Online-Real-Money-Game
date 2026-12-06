package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.xiaomi.push.service.XMPushService;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ce {
    private static final AtomicInteger a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public static boolean f248a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected cf f251a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected XMPushService f253a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected int f249a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected long f250a = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected volatile long f258b = 0;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    protected volatile long f261c = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private LinkedList<Pair<Integer, Long>> f256a = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Collection<cg> f255a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected final Map<ci, a> f257a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected final Map<ci, a> f260b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected cp f252a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected String f254a = "";

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    protected String f259b = "";
    private int c = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f5391b = a.getAndIncrement();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f5392e = 0;
    protected long d = 0;

    public static class a {
        private ci a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private cq f262a;

        public a(ci ciVar, cq cqVar) {
            this.a = ciVar;
            this.f262a = cqVar;
        }

        public void a(bt btVar) {
            this.a.a(btVar);
        }

        public void a(cu cuVar) {
            cq cqVar = this.f262a;
            if (cqVar == null || cqVar.mo253a(cuVar)) {
                this.a.a(cuVar);
            }
        }
    }

    static {
        f248a = false;
        try {
            f248a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        cj.m264a();
    }

    protected ce(XMPushService xMPushService, cf cfVar) {
        this.f251a = cfVar;
        this.f253a = xMPushService;
        m258b();
    }

    private String a(int i) {
        if (i == 1) {
            return "connected";
        }
        if (i == 0) {
            return "connecting";
        }
        return i == 2 ? "disconnected" : "unknown";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m254a(int i) {
        synchronized (this.f256a) {
            try {
                if (i == 1) {
                    this.f256a.clear();
                } else {
                    this.f256a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                    if (this.f256a.size() > 6) {
                        this.f256a.remove(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a() {
        return this.c;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public cf m255a() {
        return this.f251a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo256a() {
        return this.f251a.c();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected Map<ci, a> m257a() {
        return this.f257a;
    }

    public void a(int i, int i2, Exception exc) {
        int i3 = this.c;
        if (i != i3) {
            com.xiaomi.channel.commonutils.logger.b.m28a(String.format("update the connection status. %1$s -> %2$s : %3$s ", a(i3), a(i), com.xiaomi.push.service.bd.a(i2)));
        }
        if (al.m94a((Context) this.f253a)) {
            m254a(i);
        }
        if (i == 1) {
            this.f253a.a(10);
            if (this.c != 0) {
                com.xiaomi.channel.commonutils.logger.b.m28a("try set connected while not connecting.");
            }
            this.c = i;
            Iterator<cg> it = this.f255a.iterator();
            while (it.hasNext()) {
                it.next().b(this);
            }
            return;
        }
        if (i == 0) {
            if (this.c != 2) {
                com.xiaomi.channel.commonutils.logger.b.m28a("try set connecting while not disconnected.");
            }
            this.c = i;
            Iterator<cg> it2 = this.f255a.iterator();
            while (it2.hasNext()) {
                it2.next().a(this);
            }
            return;
        }
        if (i == 2) {
            this.f253a.a(10);
            int i4 = this.c;
            if (i4 == 0) {
                Iterator<cg> it3 = this.f255a.iterator();
                while (it3.hasNext()) {
                    it3.next().a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                Iterator<cg> it4 = this.f255a.iterator();
                while (it4.hasNext()) {
                    it4.next().a(this, i2, exc);
                }
            }
            this.c = i;
        }
    }

    public void a(cg cgVar) {
        if (cgVar == null || this.f255a.contains(cgVar)) {
            return;
        }
        this.f255a.add(cgVar);
    }

    public void a(ci ciVar, cq cqVar) {
        if (ciVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f257a.put(ciVar, new a(ciVar, cqVar));
    }

    public abstract void a(cu cuVar);

    public abstract void a(com.xiaomi.push.service.az.b bVar);

    public synchronized void a(String str) {
        if (this.c == 0) {
            com.xiaomi.channel.commonutils.logger.b.m28a("setChallenge hash = " + ap.a(str).substring(0, 8));
            this.f254a = str;
            a(1, 0, null);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m28a("ignore setChallenge because connection was disconnected");
        }
    }

    public abstract void a(String str, String str2);

    public abstract void a(bt[] btVarArr);

    /* JADX INFO: renamed from: a */
    public boolean mo249a() {
        return false;
    }

    public synchronized boolean a(long j) {
        return this.f5392e >= j;
    }

    public String b() {
        return this.f251a.b();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m258b() {
        String property;
        if (this.f251a.m262a() && this.f252a == null) {
            Class<?> cls = null;
            try {
                property = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                property = null;
            }
            if (property != null) {
                try {
                    cls = Class.forName(property);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (cls == null) {
                this.f252a = new cc(this);
                return;
            }
            try {
                this.f252a = (cp) cls.getConstructor(ce.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e3) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e3);
            }
        }
    }

    public abstract void b(int i, Exception exc);

    public abstract void b(bt btVar);

    public void b(cg cgVar) {
        this.f255a.remove(cgVar);
    }

    public void b(ci ciVar, cq cqVar) {
        if (ciVar == null) {
            throw new NullPointerException("Packet listener is null.");
        }
        this.f260b.put(ciVar, new a(ciVar, cqVar));
    }

    public abstract void b(boolean z);

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m259b() {
        return this.c == 0;
    }

    public synchronized void c() {
        this.f5392e = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m260c() {
        return this.c == 1;
    }

    public void d() {
        synchronized (this.f256a) {
            this.f256a.clear();
        }
    }
}
