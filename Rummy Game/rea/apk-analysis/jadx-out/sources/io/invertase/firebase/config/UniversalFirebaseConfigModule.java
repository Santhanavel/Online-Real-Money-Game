package io.invertase.firebase.config;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.o;
import com.google.firebase.remoteconfig.p;
import com.google.firebase.remoteconfig.q;
import com.google.firebase.remoteconfig.r;
import io.invertase.firebase.common.UniversalFirebaseModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class UniversalFirebaseConfigModule extends UniversalFirebaseModule {
    private static final String SOURCE = "source";
    private static final String VALUE = "value";

    UniversalFirebaseConfigModule(Context context, String str) {
        super(context, str);
    }

    static /* synthetic */ Void a(com.google.firebase.h hVar, long j) throws Exception {
        o oVarH = o.h(hVar);
        com.google.android.gms.tasks.h.a(j == -1 ? oVarH.c() : oVarH.d(j));
        return null;
    }

    static /* synthetic */ Void b(Bundle bundle, com.google.firebase.h hVar) throws Exception {
        q.b bVar = new q.b();
        if (bundle.containsKey("minimumFetchInterval")) {
            bVar.e((long) bundle.getDouble("minimumFetchInterval"));
        }
        if (bundle.containsKey("fetchTimeout")) {
            bVar.d((long) bundle.getDouble("fetchTimeout"));
        }
        o.h(hVar).u(bVar.c());
        return null;
    }

    private Bundle convertRemoteConfigValue(r rVar) {
        Bundle bundle = new Bundle(2);
        bundle.putString(VALUE, rVar.asString());
        int iB = rVar.b();
        if (iB == 1) {
            bundle.putString(SOURCE, "default");
        } else if (iB != 2) {
            bundle.putString(SOURCE, "static");
        } else {
            bundle.putString(SOURCE, "remote");
        }
        return bundle;
    }

    private int getXmlResourceIdByName(String str) {
        return getApplicationContext().getResources().getIdentifier(str, "xml", getApplicationContext().getPackageName());
    }

    private String lastFetchStatusToString(int i) {
        if (i == -1) {
            return "success";
        }
        if (i == 0) {
            return "no_fetch_yet";
        }
        if (i != 1) {
            return i != 2 ? "unknown" : "throttled";
        }
        return "failure";
    }

    Task<Boolean> activate(String str) {
        return o.h(com.google.firebase.h.m(str)).a();
    }

    public /* synthetic */ Void c(String str, com.google.firebase.h hVar) throws Exception {
        XmlResourceParser xml;
        int xmlResourceIdByName = getXmlResourceIdByName(str);
        try {
            xml = getApplicationContext().getResources().getXml(xmlResourceIdByName);
        } catch (Resources.NotFoundException unused) {
            xml = null;
        }
        if (xml == null) {
            throw new Exception("resource_not_found");
        }
        com.google.android.gms.tasks.h.a(o.h(hVar).v(xmlResourceIdByName));
        return null;
    }

    Task<p> ensureInitialized(String str) {
        Task<p> taskB = o.h(com.google.firebase.h.m(str)).b();
        try {
            com.google.android.gms.tasks.h.a(fetchAndActivate(str));
        } catch (Exception unused) {
        }
        return taskB;
    }

    Task<Void> fetch(String str, final long j) {
        final com.google.firebase.h hVarM = com.google.firebase.h.m(str);
        return com.google.android.gms.tasks.h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.config.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseConfigModule.a(hVarM, j);
            }
        });
    }

    Task<Boolean> fetchAndActivate(String str) {
        return o.h(com.google.firebase.h.m(str)).e();
    }

    Map<String, Object> getAllValuesForApp(String str) {
        Map<String, r> mapF = o.h(com.google.firebase.h.m(str)).f();
        HashMap map = new HashMap(mapF.size());
        for (Map.Entry<String, r> entry : mapF.entrySet()) {
            map.put(entry.getKey(), convertRemoteConfigValue(entry.getValue()));
        }
        return map;
    }

    public Map<String, Object> getConstantsForApp(String str) {
        HashMap map = new HashMap();
        p pVarG = o.h(com.google.firebase.h.m(str)).g();
        q qVarC = pVarG.c();
        map.put("values", getAllValuesForApp(str));
        map.put("lastFetchTime", Long.valueOf(pVarG.b()));
        map.put("lastFetchStatus", lastFetchStatusToString(pVarG.a()));
        map.put("minimumFetchInterval", Long.valueOf(qVarC.b()));
        map.put("fetchTimeout", Long.valueOf(qVarC.a()));
        return map;
    }

    Task<Void> reset(String str) {
        return o.h(com.google.firebase.h.m(str)).t();
    }

    Task<Void> setConfigSettings(String str, final Bundle bundle) {
        final com.google.firebase.h hVarM = com.google.firebase.h.m(str);
        return com.google.android.gms.tasks.h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.config.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return UniversalFirebaseConfigModule.b(bundle, hVarM);
            }
        });
    }

    Task<Void> setDefaults(String str, HashMap<String, Object> map) {
        return o.h(com.google.firebase.h.m(str)).w(map);
    }

    Task<Void> setDefaultsFromResource(String str, final String str2) {
        final com.google.firebase.h hVarM = com.google.firebase.h.m(str);
        return com.google.android.gms.tasks.h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.config.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(str2, hVarM);
            }
        });
    }
}
