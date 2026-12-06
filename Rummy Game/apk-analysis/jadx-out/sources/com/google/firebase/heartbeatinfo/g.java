package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.gms.tasks.Task;
import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.u;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultHeartBeatController.java */
/* JADX INFO: loaded from: classes2.dex */
public class g implements j, HeartBeatInfo {
    private static final ThreadFactory f = new ThreadFactory() { // from class: com.google.firebase.heartbeatinfo.b
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return g.h(runnable);
        }
    };
    private final com.google.firebase.m.b<k> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4694b;
    private final com.google.firebase.m.b<com.google.firebase.o.i> c;
    private final Set<h> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f4695e;

    private g(final Context context, final String str, Set<h> set, com.google.firebase.m.b<com.google.firebase.o.i> bVar) {
        this(new com.google.firebase.m.b() { // from class: com.google.firebase.heartbeatinfo.a
            @Override // com.google.firebase.m.b
            public final Object get() {
                return g.f(context, str);
            }
        }, set, new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f), bVar, context);
    }

    public static n<g> c() {
        n.b bVarB = n.b(g.class, j.class, HeartBeatInfo.class);
        bVarB.b(u.j(Context.class));
        bVarB.b(u.j(com.google.firebase.h.class));
        bVarB.b(u.l(h.class));
        bVarB.b(u.k(com.google.firebase.o.i.class));
        bVarB.f(new q() { // from class: com.google.firebase.heartbeatinfo.c
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return g.d(oVar);
            }
        });
        return bVarB.d();
    }

    static /* synthetic */ g d(o oVar) {
        return new g((Context) oVar.a(Context.class), ((com.google.firebase.h) oVar.a(com.google.firebase.h.class)).p(), oVar.d(h.class), oVar.b(com.google.firebase.o.i.class));
    }

    static /* synthetic */ k f(Context context, String str) {
        return new k(context, str);
    }

    static /* synthetic */ Thread h(Runnable runnable) {
        return new Thread(runnable, "heartbeat-information-executor");
    }

    @Override // com.google.firebase.heartbeatinfo.j
    public Task<String> a() {
        return androidx.core.os.j.a(this.f4694b) ^ true ? com.google.android.gms.tasks.h.f("") : com.google.android.gms.tasks.h.d(this.f4695e, new Callable() { // from class: com.google.firebase.heartbeatinfo.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.e();
            }
        });
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    public synchronized HeartBeatInfo.HeartBeat b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k kVar = this.a.get();
        if (!kVar.i(jCurrentTimeMillis)) {
            return HeartBeatInfo.HeartBeat.NONE;
        }
        kVar.g();
        return HeartBeatInfo.HeartBeat.GLOBAL;
    }

    public /* synthetic */ String e() throws Exception {
        String string;
        synchronized (this) {
            k kVar = this.a.get();
            List<l> listC = kVar.c();
            kVar.b();
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < listC.size(); i++) {
                l lVar = listC.get(i);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("agent", lVar.c());
                jSONObject.put("dates", new JSONArray((Collection) lVar.b()));
                jSONArray.put(jSONObject);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("heartbeats", jSONArray);
            jSONObject2.put(Constants.VERSION, "2");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                try {
                    gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                    gZIPOutputStream.close();
                    base64OutputStream.close();
                    string = byteArrayOutputStream.toString("UTF-8");
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    base64OutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        }
        return string;
    }

    public /* synthetic */ Void g() throws Exception {
        synchronized (this) {
            this.a.get().k(System.currentTimeMillis(), this.c.get().a());
        }
        return null;
    }

    public Task<Void> i() {
        if (this.d.size() <= 0) {
            return com.google.android.gms.tasks.h.f(null);
        }
        return androidx.core.os.j.a(this.f4694b) ^ true ? com.google.android.gms.tasks.h.f(null) : com.google.android.gms.tasks.h.d(this.f4695e, new Callable() { // from class: com.google.firebase.heartbeatinfo.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.g();
            }
        });
    }

    g(com.google.firebase.m.b<k> bVar, Set<h> set, Executor executor, com.google.firebase.m.b<com.google.firebase.o.i> bVar2, Context context) {
        this.a = bVar;
        this.d = set;
        this.f4695e = executor;
        this.c = bVar2;
        this.f4694b = context;
    }
}
