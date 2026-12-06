package com.google.firebase.analytics.a;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.measurement.a3;
import com.google.firebase.analytics.connector.internal.f;
import com.google.firebase.g;
import com.google.firebase.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class b implements com.google.firebase.analytics.a.a {
    private static volatile com.google.firebase.analytics.a.a c;
    final com.google.android.gms.measurement.a.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f4436b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
    class a implements com.google.firebase.analytics.a.a.InterfaceC0244a {
        a(b bVar, String str) {
        }
    }

    b(com.google.android.gms.measurement.a.a aVar) {
        r.k(aVar);
        this.a = aVar;
        this.f4436b = new ConcurrentHashMap();
    }

    public static com.google.firebase.analytics.a.a h(h hVar, Context context, com.google.firebase.l.d dVar) {
        r.k(hVar);
        r.k(context);
        r.k(dVar);
        r.k(context.getApplicationContext());
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    Bundle bundle = new Bundle(1);
                    if (hVar.v()) {
                        dVar.b(g.class, new Executor() { // from class: com.google.firebase.analytics.a.c
                            @Override // java.util.concurrent.Executor
                            public final void execute(Runnable runnable) {
                                runnable.run();
                            }
                        }, new com.google.firebase.l.b() { // from class: com.google.firebase.analytics.a.d
                            @Override // com.google.firebase.l.b
                            public final void a(com.google.firebase.l.a aVar) {
                                b.i(aVar);
                            }
                        });
                        bundle.putBoolean("dataCollectionDefaultEnabled", hVar.u());
                    }
                    c = new b(a3.x(context, null, null, null, bundle).u());
                }
            }
        }
        return c;
    }

    static /* synthetic */ void i(com.google.firebase.l.a aVar) {
        boolean z = ((g) aVar.a()).a;
        synchronized (b.class) {
            com.google.firebase.analytics.a.a aVar2 = c;
            r.k(aVar2);
            ((b) aVar2).a.i(z);
        }
    }

    private final boolean j(String str) {
        return (str.isEmpty() || !this.f4436b.containsKey(str) || this.f4436b.get(str) == null) ? false : true;
    }

    @Override // com.google.firebase.analytics.a.a
    public Map<String, Object> a(boolean z) {
        return this.a.d(null, null, z);
    }

    @Override // com.google.firebase.analytics.a.a
    public void b(com.google.firebase.analytics.a.a.c cVar) {
        if (com.google.firebase.analytics.connector.internal.b.f(cVar)) {
            this.a.g(com.google.firebase.analytics.connector.internal.b.a(cVar));
        }
    }

    @Override // com.google.firebase.analytics.a.a
    public void c(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.i(str) && com.google.firebase.analytics.connector.internal.b.g(str2, bundle) && com.google.firebase.analytics.connector.internal.b.e(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.b.d(str, str2, bundle);
            this.a.e(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.a.a
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.b.g(str2, bundle)) {
            this.a.a(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.a.a
    public int d(String str) {
        return this.a.c(str);
    }

    @Override // com.google.firebase.analytics.a.a
    public List<com.google.firebase.analytics.a.a.c> e(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bundle> it = this.a.b(str, str2).iterator();
        while (it.hasNext()) {
            arrayList.add(com.google.firebase.analytics.connector.internal.b.b(it.next()));
        }
        return arrayList;
    }

    @Override // com.google.firebase.analytics.a.a
    public void f(String str, String str2, Object obj) {
        if (com.google.firebase.analytics.connector.internal.b.i(str) && com.google.firebase.analytics.connector.internal.b.j(str, str2)) {
            this.a.h(str, str2, obj);
        }
    }

    @Override // com.google.firebase.analytics.a.a
    public com.google.firebase.analytics.a.a.InterfaceC0244a g(String str, com.google.firebase.analytics.a.a.b bVar) {
        Object fVar;
        r.k(bVar);
        if (!com.google.firebase.analytics.connector.internal.b.i(str) || j(str)) {
            return null;
        }
        com.google.android.gms.measurement.a.a aVar = this.a;
        if ("fiam".equals(str)) {
            fVar = new com.google.firebase.analytics.connector.internal.d(aVar, bVar);
        } else {
            fVar = ("crash".equals(str) || "clx".equals(str)) ? new f(aVar, bVar) : null;
        }
        if (fVar == null) {
            return null;
        }
        this.f4436b.put(str, fVar);
        return new a(this, str);
    }
}
