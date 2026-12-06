package com.google.firebase;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.m;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.n;
import com.google.firebase.components.p;
import com.google.firebase.components.s;
import com.google.firebase.components.w;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FirebaseApp.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static final Object k = new Object();
    private static final Executor l = new d();
    static final Map<String, h> m = new u.b.a();
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4689b;
    private final j c;
    private final s d;
    private final w<com.google.firebase.n.a> g;
    private final com.google.firebase.m.b<com.google.firebase.heartbeatinfo.g> h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f4690e = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean();
    private final List<b> i = new CopyOnWriteArrayList();
    private final List<i> j = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: FirebaseApp.java */
    public interface b {
        void a(boolean z);
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(14)
    private static class c implements com.google.android.gms.common.api.internal.c.a {
        private static AtomicReference<c> a = new AtomicReference<>();

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (m.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (a.get() == null) {
                    c cVar = new c();
                    if (a.compareAndSet(null, cVar)) {
                        com.google.android.gms.common.api.internal.c.c(application);
                        com.google.android.gms.common.api.internal.c.b().a(cVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.c.a
        public void a(boolean z) {
            synchronized (h.k) {
                for (h hVar : new ArrayList(h.m.values())) {
                    if (hVar.f4690e.get()) {
                        hVar.z(z);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    private static class d implements Executor {
        private static final Handler a = new Handler(Looper.getMainLooper());

        private d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a.post(runnable);
        }
    }

    /* JADX INFO: compiled from: FirebaseApp.java */
    @TargetApi(24)
    private static class e extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference<e> f4691b = new AtomicReference<>();
        private final Context a;

        public e(Context context) {
            this.a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f4691b.get() == null) {
                e eVar = new e(context);
                if (f4691b.compareAndSet(null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (h.k) {
                Iterator<h> it = h.m.values().iterator();
                while (it.hasNext()) {
                    it.next().q();
                }
            }
            c();
        }
    }

    protected h(final Context context, String str, j jVar) {
        r.k(context);
        this.a = context;
        r.g(str);
        this.f4689b = str;
        r.k(jVar);
        this.c = jVar;
        List<com.google.firebase.m.b<com.google.firebase.components.r>> listA = p.b(context, ComponentDiscoveryService.class).a();
        s.b bVarF = s.f(l);
        bVarF.c(listA);
        bVarF.b(new FirebaseCommonRegistrar());
        bVarF.a(n.n(context, Context.class, new Class[0]));
        bVarF.a(n.n(this, h.class, new Class[0]));
        bVarF.a(n.n(jVar, j.class, new Class[0]));
        this.d = bVarF.d();
        this.g = new w<>(new com.google.firebase.m.b() { // from class: com.google.firebase.b
            @Override // com.google.firebase.m.b
            public final Object get() {
                return this.a.w(context);
            }
        });
        this.h = this.d.b(com.google.firebase.heartbeatinfo.g.class);
        e(new b() { // from class: com.google.firebase.a
            @Override // com.google.firebase.h.b
            public final void a(boolean z) {
                this.a.x(z);
            }
        });
    }

    private void A() {
        Iterator<i> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().a(this.f4689b, this.c);
        }
    }

    private void f() {
        r.o(!this.f.get(), "FirebaseApp was deleted");
    }

    private static List<String> i() {
        ArrayList arrayList = new ArrayList();
        synchronized (k) {
            Iterator<h> it = m.values().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().n());
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static List<h> k(Context context) {
        ArrayList arrayList;
        synchronized (k) {
            arrayList = new ArrayList(m.values());
        }
        return arrayList;
    }

    public static h l() {
        h hVar;
        synchronized (k) {
            hVar = m.get("[DEFAULT]");
            if (hVar == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + com.google.android.gms.common.util.n.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
        }
        return hVar;
    }

    public static h m(String str) {
        h hVar;
        String str2;
        synchronized (k) {
            hVar = m.get(y(str));
            if (hVar == null) {
                List<String> listI = i();
                if (listI.isEmpty()) {
                    str2 = "";
                } else {
                    str2 = "Available app names: " + TextUtils.join(", ", listI);
                }
                throw new IllegalStateException(String.format("FirebaseApp with name %s doesn't exist. %s", str, str2));
            }
            hVar.h.get().i();
        }
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (!androidx.core.os.j.a(this.a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + n());
            e.b(this.a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + n());
        this.d.i(v());
        this.h.get().i();
    }

    public static h r(Context context) {
        synchronized (k) {
            if (m.containsKey("[DEFAULT]")) {
                return l();
            }
            j jVarA = j.a(context);
            if (jVarA == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return s(context, jVarA);
        }
    }

    public static h s(Context context, j jVar) {
        return t(context, jVar, "[DEFAULT]");
    }

    public static h t(Context context, j jVar, String str) {
        h hVar;
        c.c(context);
        String strY = y(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            r.o(!m.containsKey(strY), "FirebaseApp name " + strY + " already exists!");
            r.l(context, "Application context cannot be null.");
            hVar = new h(context, strY, jVar);
            m.put(strY, hVar);
        }
        hVar.q();
        return hVar;
    }

    private static String y(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator<b> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }

    public void B(boolean z) {
        f();
        if (this.f4690e.compareAndSet(!z, z)) {
            boolean zD = com.google.android.gms.common.api.internal.c.b().d();
            if (z && zD) {
                z(true);
            } else {
                if (z || !zD) {
                    return;
                }
                z(false);
            }
        }
    }

    public void C(Boolean bool) {
        f();
        this.g.get().e(bool);
    }

    @Deprecated
    public void D(boolean z) {
        C(Boolean.valueOf(z));
    }

    public void e(b bVar) {
        f();
        if (this.f4690e.get() && com.google.android.gms.common.api.internal.c.b().d()) {
            bVar.a(true);
        }
        this.i.add(bVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f4689b.equals(((h) obj).n());
        }
        return false;
    }

    public void g() {
        if (this.f.compareAndSet(false, true)) {
            synchronized (k) {
                m.remove(this.f4689b);
            }
            A();
        }
    }

    public <T> T h(Class<T> cls) {
        f();
        return (T) this.d.a(cls);
    }

    public int hashCode() {
        return this.f4689b.hashCode();
    }

    public Context j() {
        f();
        return this.a;
    }

    public String n() {
        f();
        return this.f4689b;
    }

    public j o() {
        f();
        return this.c;
    }

    public String p() {
        return com.google.android.gms.common.util.c.a(n().getBytes(Charset.defaultCharset())) + "+" + com.google.android.gms.common.util.c.a(o().c().getBytes(Charset.defaultCharset()));
    }

    public String toString() {
        com.google.android.gms.common.internal.p.a aVarD = com.google.android.gms.common.internal.p.d(this);
        aVarD.a("name", this.f4689b);
        aVarD.a("options", this.c);
        return aVarD.toString();
    }

    public boolean u() {
        f();
        return this.g.get().b();
    }

    public boolean v() {
        return "[DEFAULT]".equals(n());
    }

    public /* synthetic */ com.google.firebase.n.a w(Context context) {
        return new com.google.firebase.n.a(context, p(), (com.google.firebase.l.c) this.d.a(com.google.firebase.l.c.class));
    }

    public /* synthetic */ void x(boolean z) {
        if (z) {
            return;
        }
        this.h.get().i();
    }
}
