package com.clevertap.android.sdk.events;

import android.content.Context;
import com.clevertap.android.sdk.b0;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.f0;
import com.clevertap.android.sdk.j;
import com.clevertap.android.sdk.j0;
import com.clevertap.android.sdk.m0.g;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.s;
import com.clevertap.android.sdk.u;
import com.clevertap.android.sdk.v;
import in.juspay.hypersdk.core.Labels;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventQueueManager.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends com.clevertap.android.sdk.events.a implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.clevertap.android.sdk.db.a f2487b;
    private final s c;
    private final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f2488e;
    private final j f;
    private final u g;
    private final com.clevertap.android.sdk.events.c h;
    private final b0 i;
    private final d0 j;
    private g k;
    private final com.clevertap.android.sdk.task.e l;
    private final com.clevertap.android.sdk.n0.a m;
    private final f0 n;
    private final com.clevertap.android.sdk.validation.d o;
    private Runnable a = null;
    private Runnable p = null;

    /* JADX INFO: compiled from: EventQueueManager.java */
    class a implements Callable<Void> {
        final /* synthetic */ EventGroup a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2489b;

        a(EventGroup eventGroup, Context context) {
            this.a = eventGroup;
            this.f2489b = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (this.a == EventGroup.PUSH_NOTIFICATION_VIEWED) {
                d.this.j.s(d.this.d.d(), "Pushing Notification Viewed event onto queue flush sync");
            } else {
                d.this.j.s(d.this.d.d(), "Pushing event onto queue flush sync");
            }
            d.this.c(this.f2489b, this.a);
            return null;
        }
    }

    /* JADX INFO: compiled from: EventQueueManager.java */
    class b implements Runnable {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EventGroup f2490b;

        b(Context context, EventGroup eventGroup) {
            this.a = context;
            this.f2490b = eventGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.m.a(this.a, this.f2490b);
        }
    }

    /* JADX INFO: compiled from: EventQueueManager.java */
    class c implements Callable<Void> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                d.this.d.m().s(d.this.d.d(), "Queuing daily events");
                d.this.d(null);
            } catch (Throwable th) {
                d.this.d.m().t(d.this.d.d(), "Daily profile sync failed", th);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.clevertap.android.sdk.events.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventQueueManager.java */
    class CallableC0145d implements Callable<Void> {
        final /* synthetic */ JSONObject a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2491b;
        final /* synthetic */ Context c;

        /* JADX INFO: renamed from: com.clevertap.android.sdk.events.d$d$a */
        /* JADX INFO: compiled from: EventQueueManager.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: com.clevertap.android.sdk.events.d$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: EventQueueManager.java */
            class CallableC0146a implements Callable<Void> {
                CallableC0146a() {
                }

                @Override // java.util.concurrent.Callable
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Void call() {
                    d.this.n.e(CallableC0145d.this.c);
                    d.this.e();
                    CallableC0145d callableC0145d = CallableC0145d.this;
                    d.this.m(callableC0145d.c, callableC0145d.a, callableC0145d.f2491b);
                    return null;
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                com.clevertap.android.sdk.task.a.a(d.this.d).c().d("queueEventWithDelay", new CallableC0146a());
            }
        }

        CallableC0145d(JSONObject jSONObject, int i, Context context) {
            this.a = jSONObject;
            this.f2491b = i;
            this.c = context;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            if (d.this.h.c(this.a, this.f2491b)) {
                return null;
            }
            if (d.this.h.b(this.a, this.f2491b)) {
                d.this.d.m().f(d.this.d.d(), "App Launched not yet processed, re-queuing event " + this.a + "after 2s");
                d.this.l.postDelayed(new a(), 2000L);
            } else {
                int i = this.f2491b;
                if (i == 7) {
                    d.this.m(this.c, this.a, i);
                } else {
                    d.this.n.e(this.c);
                    d.this.e();
                    d.this.m(this.c, this.a, this.f2491b);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: EventQueueManager.java */
    class e implements Runnable {
        final /* synthetic */ Context a;

        e(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.p(this.a, EventGroup.REGULAR);
            d.this.p(this.a, EventGroup.PUSH_NOTIFICATION_VIEWED);
        }
    }

    /* JADX INFO: compiled from: EventQueueManager.java */
    class f implements Runnable {
        final /* synthetic */ Context a;

        f(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.d.m().s(d.this.d.d(), "Pushing Notification Viewed event onto queue flush async");
            d.this.p(this.a, EventGroup.PUSH_NOTIFICATION_VIEWED);
        }
    }

    public d(com.clevertap.android.sdk.db.a aVar, Context context, n nVar, com.clevertap.android.sdk.events.c cVar, f0 f0Var, com.clevertap.android.sdk.d dVar, com.clevertap.android.sdk.task.e eVar, u uVar, com.clevertap.android.sdk.validation.d dVar2, com.clevertap.android.sdk.n0.b bVar, s sVar, j jVar, b0 b0Var) {
        this.f2487b = aVar;
        this.f2488e = context;
        this.d = nVar;
        this.h = cVar;
        this.n = f0Var;
        this.l = eVar;
        this.g = uVar;
        this.o = dVar2;
        this.m = bVar;
        this.i = b0Var;
        this.j = nVar.m();
        this.c = sVar;
        this.f = jVar;
        dVar.p(this);
    }

    private void n(JSONObject jSONObject, Context context) {
        try {
            jSONObject.put("mc", j0.n());
        } catch (Throwable unused) {
        }
        try {
            jSONObject.put("nt", j0.l(context));
        } catch (Throwable unused2) {
        }
    }

    private void o(Context context, JSONObject jSONObject) {
        try {
            if ("event".equals(jSONObject.getString("type")) && "App Launched".equals(jSONObject.getString("evtName"))) {
                jSONObject.put("pai", context.getPackageName());
            }
        } catch (Throwable unused) {
        }
    }

    private String q() {
        return this.g.z();
    }

    private void v(Context context) {
        if (this.p == null) {
            this.p = new f(context);
        }
        this.l.removeCallbacks(this.p);
        this.l.post(this.p);
    }

    private void y(Context context, JSONObject jSONObject, int i) {
        if (i == 4) {
            this.i.D(context, jSONObject, i);
        }
    }

    @Override // com.clevertap.android.sdk.v
    public void a(Context context) {
        w(context);
    }

    @Override // com.clevertap.android.sdk.events.a
    public void b() {
        p(this.f2488e, EventGroup.REGULAR);
    }

    @Override // com.clevertap.android.sdk.events.a
    public void c(Context context, EventGroup eventGroup) {
        if (!com.clevertap.android.sdk.n0.b.x(context)) {
            this.j.s(this.d.d(), "Network connectivity unavailable. Will retry later");
            return;
        }
        if (this.c.D()) {
            this.j.f(this.d.d(), "CleverTap Instance has been set to offline, won't send events queue");
        } else if (this.m.d(eventGroup)) {
            this.m.c(eventGroup, new b(context, eventGroup));
        } else {
            this.j.s(this.d.d(), "Pushing Notification Viewed event onto queue DB flush");
            this.m.a(context, eventGroup);
        }
    }

    @Override // com.clevertap.android.sdk.events.a
    public void d(JSONObject jSONObject) {
        try {
            String strQ = q();
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject != null && jSONObject.length() > 0) {
                Iterator<String> itKeys = jSONObject.keys();
                com.clevertap.android.sdk.m0.b bVarA = com.clevertap.android.sdk.m0.c.a(this.f2488e, this.d, this.g, this.o);
                x(new g(this.f2488e, this.d, this.g));
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object jSONObject3 = null;
                    try {
                        try {
                            jSONObject3 = jSONObject.getJSONObject(next);
                        } catch (Throwable unused) {
                            jSONObject3 = jSONObject.get(next);
                        }
                    } catch (JSONException unused2) {
                    }
                    if (jSONObject3 != null) {
                        jSONObject2.put(next, jSONObject3);
                        if (bVarA.a(next)) {
                            r().a(strQ, next, jSONObject3.toString());
                        }
                    }
                }
            }
            try {
                String strT = this.g.t();
                if (strT != null && !strT.equals("")) {
                    jSONObject2.put("Carrier", strT);
                }
                String strW = this.g.w();
                if (strW != null && !strW.equals("")) {
                    jSONObject2.put("cc", strW);
                }
                jSONObject2.put("tz", TimeZone.getDefault().getID());
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("profile", jSONObject2);
                f(this.f2488e, jSONObject4, 3);
            } catch (JSONException unused3) {
                this.d.m().s(this.d.d(), "FATAL: Creating basic profile update event failed!");
            }
        } catch (Throwable th) {
            this.d.m().t(this.d.d(), "Basic profile sync", th);
        }
    }

    @Override // com.clevertap.android.sdk.events.a
    public void e() {
        if (this.c.t()) {
            return;
        }
        com.clevertap.android.sdk.task.a.a(this.d).c().d("CleverTapAPI#pushInitialEventsAsync", new c());
    }

    @Override // com.clevertap.android.sdk.events.a
    public Future<?> f(Context context, JSONObject jSONObject, int i) {
        return com.clevertap.android.sdk.task.a.a(this.d).c().j("queueEvent", new CallableC0145d(jSONObject, i, context));
    }

    public void m(Context context, JSONObject jSONObject, int i) {
        if (i != 6) {
            t(context, jSONObject, i);
        } else {
            this.d.m().s(this.d.d(), "Pushing Notification Viewed event onto separate queue");
            u(context, jSONObject);
        }
    }

    public void p(Context context, EventGroup eventGroup) {
        com.clevertap.android.sdk.task.a.a(this.d).c().d("CommsManager#flushQueueAsync", new a(eventGroup, context));
    }

    public g r() {
        return this.k;
    }

    public int s() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    public void t(Context context, JSONObject jSONObject, int i) {
        String str;
        synchronized (this.f.a()) {
            try {
                if (s.e() == 0) {
                    s.F(1);
                }
                if (i == 1) {
                    str = "page";
                } else if (i == 2) {
                    str = "ping";
                    n(jSONObject, context);
                    if (jSONObject.has("bk")) {
                        this.c.J(true);
                        jSONObject.remove("bk");
                    }
                    if (this.c.C()) {
                        jSONObject.put("gf", true);
                        this.c.V(false);
                        jSONObject.put("gfSDKVersion", this.c.k());
                        this.c.R(0);
                    }
                } else if (i == 3) {
                    str = "profile";
                } else {
                    str = i == 5 ? Labels.Device.DATA : "event";
                }
                String strQ = this.c.q();
                if (strQ != null) {
                    jSONObject.put("n", strQ);
                }
                jSONObject.put("s", this.c.j());
                jSONObject.put("pg", s.e());
                jSONObject.put("type", str);
                jSONObject.put("ep", s());
                jSONObject.put("f", this.c.A());
                jSONObject.put("lsl", this.c.m());
                o(context, jSONObject);
                com.clevertap.android.sdk.validation.b bVarA = this.o.a();
                if (bVarA != null) {
                    jSONObject.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarA));
                }
                this.i.L(jSONObject);
                this.f2487b.d(context, jSONObject, i);
                y(context, jSONObject, i);
                w(context);
            } catch (Throwable th) {
                this.d.m().t(this.d.d(), "Failed to queue event: " + jSONObject.toString(), th);
            }
        }
    }

    public void u(Context context, JSONObject jSONObject) {
        synchronized (this.f.a()) {
            try {
                jSONObject.put("s", this.c.j());
                jSONObject.put("type", "event");
                jSONObject.put("ep", s());
                com.clevertap.android.sdk.validation.b bVarA = this.o.a();
                if (bVarA != null) {
                    jSONObject.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarA));
                }
                this.d.m().s(this.d.d(), "Pushing Notification Viewed event onto DB");
                this.f2487b.e(context, jSONObject);
                this.d.m().s(this.d.d(), "Pushing Notification Viewed event onto queue flush");
                v(context);
            } catch (Throwable th) {
                this.d.m().t(this.d.d(), "Failed to queue notification viewed event: " + jSONObject.toString(), th);
            }
        }
    }

    public void w(Context context) {
        if (this.a == null) {
            this.a = new e(context);
        }
        this.l.removeCallbacks(this.a);
        this.l.postDelayed(this.a, this.m.b());
        this.j.s(this.d.d(), "Scheduling delayed queue flush on main event loop");
    }

    public void x(g gVar) {
        this.k = gVar;
    }
}
