package com.clevertap.android.sdk.m0;

import android.content.Context;
import com.clevertap.android.sdk.AnalyticsManager;
import com.clevertap.android.sdk.b0;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.events.EventGroup;
import com.clevertap.android.sdk.f0;
import com.clevertap.android.sdk.j;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.pushnotification.k;
import com.clevertap.android.sdk.r;
import com.clevertap.android.sdk.s;
import com.clevertap.android.sdk.u;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: LoginController.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final Object q = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AnalyticsManager f2582b;
    private final com.clevertap.android.sdk.events.a c;
    private final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.clevertap.android.sdk.d f2583e;
    private final n f;
    private final Context g;
    private final r h;
    private final s i;
    private final com.clevertap.android.sdk.db.a j;
    private final u k;
    private final b0 l;
    private final k m;
    private final f0 n;
    private final com.clevertap.android.sdk.validation.d o;
    private String a = null;
    private String p = null;

    /* JADX INFO: compiled from: LoginController.java */
    class a implements Callable<Void> {
        final /* synthetic */ Map a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2584b;
        final /* synthetic */ String c;

        a(Map map, String str, String str2) {
            this.a = map;
            this.f2584b = str;
            this.c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            String str;
            try {
                d0 d0VarM = f.this.f.m();
                String strD = f.this.f.d();
                StringBuilder sb = new StringBuilder();
                sb.append("asyncProfileSwitchUser:[profile ");
                sb.append(this.a);
                sb.append(" with Cached GUID ");
                if (this.f2584b != null) {
                    str = f.this.a;
                } else {
                    str = "NULL and cleverTapID " + this.c;
                }
                sb.append(str);
                d0VarM.s(strD, sb.toString());
                f.this.i.O(false);
                f.this.m.B(false);
                f.this.c.c(f.this.g, EventGroup.REGULAR);
                f.this.c.c(f.this.g, EventGroup.PUSH_NOTIFICATION_VIEWED);
                f.this.j.a(f.this.g);
                f.this.l.m();
                s.F(1);
                f.this.n.c();
                if (this.f2584b != null) {
                    f.this.k.k(this.f2584b);
                    f.this.f2583e.n(this.f2584b);
                } else if (f.this.f.j()) {
                    f.this.k.j(this.c);
                } else {
                    f.this.k.i();
                }
                f.this.f2583e.n(f.this.k.z());
                f.this.k.a0();
                f.this.f2582b.A();
                if (this.a != null) {
                    f.this.f2582b.Q(this.a);
                }
                f.this.m.B(true);
                synchronized (f.q) {
                    f.this.p = null;
                }
                f.this.A();
                f.this.z();
                f.this.B();
                f.this.x();
                f.this.y();
                f.this.h.h().e(f.this.k.z());
            } catch (Throwable th) {
                f.this.f.m().t(f.this.f.d(), "Reset Profile error", th);
            }
            return null;
        }
    }

    public f(Context context, n nVar, u uVar, com.clevertap.android.sdk.validation.d dVar, com.clevertap.android.sdk.events.a aVar, AnalyticsManager analyticsManager, s sVar, r rVar, f0 f0Var, b0 b0Var, com.clevertap.android.sdk.d dVar2, com.clevertap.android.sdk.db.b bVar, j jVar) {
        this.f = nVar;
        this.g = context;
        this.k = uVar;
        this.o = dVar;
        this.c = aVar;
        this.f2582b = analyticsManager;
        this.i = sVar;
        this.m = rVar.i();
        this.n = f0Var;
        this.l = b0Var;
        this.f2583e = dVar2;
        this.j = bVar;
        this.h = rVar;
        this.d = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        synchronized (this.d.b()) {
            this.h.m(null);
        }
        this.h.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        if (this.f.o()) {
            this.f.m().f(this.f.d(), "Product Config is not enabled for this instance");
            return;
        }
        if (this.h.f() != null) {
            this.h.f().E();
        }
        this.h.n(com.clevertap.android.sdk.product_config.b.a(this.g, this.k, this.f, this.f2582b, this.i, this.f2583e));
        this.f.m().s(this.f.d(), "Product Config reset");
    }

    private void a(Map<String, Object> map, String str) {
        if (map == null) {
            return;
        }
        try {
            String strZ = this.k.z();
            if (strZ == null) {
                return;
            }
            boolean z = false;
            g gVar = new g(this.g, this.f, this.k);
            b bVarA = c.a(this.g, this.f, this.k, this.o);
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                if (bVarA.a(str2)) {
                    String string = null;
                    if (obj != null) {
                        string = obj.toString();
                    }
                    if (string != null && string.length() > 0) {
                        z = true;
                        String strE = gVar.e(str2, string);
                        this.a = strE;
                        if (strE != null) {
                            break;
                        }
                    }
                }
            }
            if (!this.k.T() && (!z || gVar.f())) {
                this.f.m().f(this.f.d(), "onUserLogin: no identifier provided or device is anonymous, pushing on current user profile");
                this.f2582b.Q(map);
                return;
            }
            if (this.a != null && this.a.equals(strZ)) {
                this.f.m().f(this.f.d(), "onUserLogin: " + map.toString() + " maps to current device id " + strZ + " pushing on current profile");
                this.f2582b.Q(map);
                return;
            }
            String string2 = map.toString();
            if (v(string2)) {
                this.f.m().f(this.f.d(), "Already processing onUserLogin for " + string2);
                return;
            }
            synchronized (q) {
                this.p = string2;
            }
            d0 d0VarM = this.f.m();
            String strD = this.f.d();
            StringBuilder sb = new StringBuilder();
            sb.append("onUserLogin: queuing reset profile for ");
            sb.append(string2);
            sb.append(" with Cached GUID ");
            sb.append(this.a != null ? this.a : "NULL");
            d0VarM.s(strD, sb.toString());
            u(map, this.a, str);
        } catch (Throwable th) {
            this.f.m().t(this.f.d(), "onUserLogin failed", th);
        }
    }

    private boolean v(String str) {
        boolean z;
        synchronized (q) {
            z = this.p != null && this.p.equals(str);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (this.h.c() != null) {
            this.h.c().c();
        } else {
            this.f.m().s(this.f.d(), "DisplayUnit : Can't reset Display Units, DisplayUnitcontroller is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        com.clevertap.android.sdk.k0.a aVarD = this.h.d();
        if (aVarD == null || !aVarD.n()) {
            this.f.m().s(this.f.d(), "DisplayUnit : Can't reset Display Units, CTFeatureFlagsController is null");
        } else {
            aVarD.p(this.k.z());
            aVarD.e();
        }
    }

    public void u(Map<String, Object> map, String str, String str2) {
        com.clevertap.android.sdk.task.a.a(this.f).c().d("resetProfile", new a(map, str, str2));
    }

    public void w(Map<String, Object> map, String str) {
        if (this.f.j()) {
            if (str == null) {
                d0.j("CLEVERTAP_USE_CUSTOM_ID has been specified in the AndroidManifest.xml Please call onUserlogin() and pass a custom CleverTap ID");
            }
        } else if (str != null) {
            d0.j("CLEVERTAP_USE_CUSTOM_ID has not been specified in the AndroidManifest.xml Please call CleverTapAPI.defaultInstance() without a custom CleverTap ID");
        }
        a(map, str);
    }

    public void x() {
        Iterator<com.clevertap.android.sdk.validation.b> it = this.k.O().iterator();
        while (it.hasNext()) {
            this.o.b(it.next());
        }
    }
}
