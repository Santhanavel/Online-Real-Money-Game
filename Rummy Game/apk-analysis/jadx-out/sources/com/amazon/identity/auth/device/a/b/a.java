package com.amazon.identity.auth.device.a.b;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.amazon.identity.auth.device.b.b;
import com.amazon.identity.auth.device.b.c;
import com.amazon.identity.auth.device.b.d;
import defpackage.e1;
import defpackage.i;
import defpackage.n0;
import defpackage.q0;
import defpackage.q1;
import defpackage.s0;
import defpackage.t0;
import defpackage.v0;
import defpackage.v1;
import defpackage.w0;
import defpackage.x0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final String f = "com.amazon.identity.auth.device.a.b.a";
    private final UUID a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w0 f2154b;
    private final Map<String, Set<b<?, ?, ?>>> c;
    private final Intent d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.browser.customtabs.a f2155e;

    /* JADX INFO: renamed from: com.amazon.identity.auth.device.a.b.a$a, reason: collision with other inner class name */
    class RunnableC0111a implements Runnable {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Uri f2156b;
        final /* synthetic */ d c;

        RunnableC0111a(Context context, Uri uri, d dVar) {
            this.a = context;
            this.f2156b = uri;
            this.c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (v1.b(this.a).h(this.f2156b, this.a, a.this)) {
                    return;
                }
                Iterator it = a.this.d(new n0(this.f2156b).a().get("InteractiveRequestType"), v0.class).iterator();
                while (it.hasNext()) {
                    ((v0) it.next()).g(this.a, this.c, this.f2156b);
                }
            } catch (Exception e2) {
                q1.e(a.f, "RequestContext " + a.this.a + ": Unable to handle activity result", e2);
            }
        }
    }

    a(w0 w0Var, Intent intent, androidx.browser.customtabs.a aVar) {
        if (w0Var == null) {
            throw new IllegalArgumentException("requestSource must be non-null");
        }
        this.f2154b = w0Var;
        this.d = intent;
        this.f2155e = aVar;
        this.a = UUID.randomUUID();
        this.c = new HashMap();
    }

    private static a a(w0 w0Var, Intent intent, androidx.browser.customtabs.a aVar) {
        String str;
        String str2;
        StringBuilder sb;
        Object objMo570a = w0Var.mo570a();
        a aVarB = s0.a().b(objMo570a);
        if (aVarB == null) {
            aVarB = new a(w0Var, intent, aVar);
            s0.a().c(objMo570a, aVarB);
            str = f;
            str2 = "Created RequestContext " + aVarB.a;
            sb = new StringBuilder();
        } else {
            str = f;
            str2 = "Reusing RequestContext " + aVarB.a;
            sb = new StringBuilder();
        }
        sb.append("requestSource=");
        sb.append(w0Var.mo570a());
        q1.b(str, str2, sb.toString());
        return aVarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> Set<T> d(String str, Class<T> cls) throws i {
        Set<b<?, ?, ?>> set;
        if (str == null) {
            throw new IllegalArgumentException("requestType must be non-null");
        }
        synchronized (this.c) {
            set = this.c.get(str);
        }
        if (set == null || set.isEmpty()) {
            throw new i("No listeners were registered with type \"" + str + "\" for RequestContext " + this.a + ". Listener types present: " + this.c.keySet());
        }
        if (cls == null) {
            return null;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator<b<?, ?, ?>> it = set.iterator();
        while (it.hasNext()) {
            try {
                hashSet.add(cls.cast(it.next()));
            } catch (ClassCastException e2) {
                throw new i("Failed to retrieve listener of class type \"" + cls.toString() + "\" for request type \"" + str + "\"", e2);
            }
        }
        return hashSet;
    }

    public static a f(FragmentActivity fragmentActivity, Intent intent, androidx.browser.customtabs.a aVar) {
        return a(new x0(fragmentActivity), intent, aVar);
    }

    public <T extends b<S, U, V>, S, U, V> b<S, U, V> g(c<T, S, U, V> cVar) throws i {
        return new q0(cVar.e(), k(cVar, cVar.j()));
    }

    public Context h() {
        return this.f2154b.a();
    }

    public androidx.browser.customtabs.a i() {
        return this.f2155e;
    }

    public Intent j() {
        return this.d;
    }

    public <T> Set<T> k(com.amazon.identity.auth.device.b.a aVar, Class<T> cls) {
        if (aVar == null) {
            throw new IllegalArgumentException("api must be non-null");
        }
        if (cls != null) {
            return d(aVar.e(), cls);
        }
        throw new IllegalArgumentException("listenerClass must be non-null");
    }

    public void l() {
        q1.a(f, "RequestContext " + this.a + ": onResume");
        t0 t0VarMo571a = this.f2154b.mo571a();
        if (t0VarMo571a != null) {
            t0VarMo571a.b(this);
            return;
        }
        q1.h(f, "RequestContext " + this.a + ": could not retrieve interactive state to process pending responses");
    }

    public void m(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("request must be non-null");
        }
        q1.a(f, "RequestContext " + this.a + ": onStartRequest for request ID " + dVar.c());
        this.f2154b.a(dVar);
    }

    public void n(d dVar, Uri uri) {
        if (dVar == null) {
            throw new IllegalArgumentException("request must be non-null");
        }
        if (uri == null) {
            throw new IllegalArgumentException("uri must be non-null");
        }
        q1.b(f, "RequestContext " + this.a + ": processing response", "uri=" + uri.toString());
        e1.f5602b.execute(new RunnableC0111a(this.f2154b.a(), uri, dVar));
    }

    public void o(b<?, ?, ?> bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("listener must be non-null");
        }
        String strE = bVar.e();
        q1.b(f, "RequestContext " + this.a + ": registerListener for of request type " + strE, "listener=" + bVar);
        synchronized (this.c) {
            Set<b<?, ?, ?>> hashSet = this.c.get(strE);
            if (hashSet == null) {
                hashSet = new HashSet<>();
                this.c.put(strE, hashSet);
            }
            hashSet.add(bVar);
        }
    }
}
