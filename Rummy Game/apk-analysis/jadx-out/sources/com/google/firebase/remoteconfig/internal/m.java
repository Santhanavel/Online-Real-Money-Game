package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: compiled from: ConfigGetParameterHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Pattern f4894e;
    static final Pattern f;
    private final Set<com.google.android.gms.common.util.d<String, k>> a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f4895b;
    private final j c;
    private final j d;

    static {
        Charset.forName("UTF-8");
        f4894e = Pattern.compile("^(1|true|t|yes|y|on)$", 2);
        f = Pattern.compile("^(0|false|f|no|n|off|)$", 2);
    }

    public m(Executor executor, j jVar, j jVar2) {
        this.f4895b = executor;
        this.c = jVar;
        this.d = jVar2;
    }

    private void b(final String str, final k kVar) {
        if (kVar == null) {
            return;
        }
        synchronized (this.a) {
            for (final com.google.android.gms.common.util.d<String, k> dVar : this.a) {
                this.f4895b.execute(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.a(str, kVar);
                    }
                });
            }
        }
    }

    private static k d(j jVar) {
        return jVar.d();
    }

    private static Set<String> e(j jVar) {
        HashSet hashSet = new HashSet();
        k kVarD = d(jVar);
        if (kVarD == null) {
            return hashSet;
        }
        Iterator<String> itKeys = kVarD.d().keys();
        while (itKeys.hasNext()) {
            hashSet.add(itKeys.next());
        }
        return hashSet;
    }

    private static String f(j jVar, String str) {
        k kVarD = d(jVar);
        if (kVarD == null) {
            return null;
        }
        try {
            return kVarD.d().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    private static void i(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    public void a(com.google.android.gms.common.util.d<String, k> dVar) {
        synchronized (this.a) {
            this.a.add(dVar);
        }
    }

    public Map<String, com.google.firebase.remoteconfig.r> c() {
        HashSet<String> hashSet = new HashSet();
        hashSet.addAll(e(this.c));
        hashSet.addAll(e(this.d));
        HashMap map = new HashMap();
        for (String str : hashSet) {
            map.put(str, g(str));
        }
        return map;
    }

    public com.google.firebase.remoteconfig.r g(String str) {
        String strF = f(this.c, str);
        if (strF != null) {
            b(str, d(this.c));
            return new r(strF, 2);
        }
        String strF2 = f(this.d, str);
        if (strF2 != null) {
            return new r(strF2, 1);
        }
        i(str, "FirebaseRemoteConfigValue");
        return new r("", 0);
    }
}
