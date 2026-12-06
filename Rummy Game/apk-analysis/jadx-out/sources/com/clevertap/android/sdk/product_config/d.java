package com.clevertap.android.sdk.product_config;

import android.text.TextUtils;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.task.Task;
import com.clevertap.android.sdk.task.g;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProductConfigSettings.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private final n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2618b;
    private final com.clevertap.android.sdk.p0.b c;
    private final Map<String, String> d = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: compiled from: ProductConfigSettings.java */
    class a implements Callable<Void> {
        final /* synthetic */ com.clevertap.android.sdk.p0.b a;

        a(com.clevertap.android.sdk.p0.b bVar) {
            this.a = bVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (this) {
                try {
                    String strF = d.this.f();
                    this.a.b(strF);
                    d.this.a.m().s(e.a(d.this.a), "Deleted settings file" + strF);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    d.this.a.m().s(e.a(d.this.a), "Error while resetting settings" + e2.getLocalizedMessage());
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ProductConfigSettings.java */
    class b implements Callable<Boolean> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            try {
                HashMap map = new HashMap(d.this.d);
                map.remove("fetch_min_interval_seconds");
                d.this.c.d(d.this.e(), "config_settings.json", new JSONObject(map));
                return Boolean.TRUE;
            } catch (Exception e2) {
                e2.printStackTrace();
                d.this.a.m().s(e.a(d.this.a), "UpdateConfigToFile failed: " + e2.getLocalizedMessage());
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: compiled from: ProductConfigSettings.java */
    class c implements g<Boolean> {
        c() {
        }

        @Override // com.clevertap.android.sdk.task.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            if (!bool.booleanValue()) {
                d.this.a.m().s(e.a(d.this.a), "Product Config settings: writing Failed");
                return;
            }
            d.this.a.m().s(e.a(d.this.a), "Product Config settings: writing Success " + d.this.d);
        }
    }

    d(String str, n nVar, com.clevertap.android.sdk.p0.b bVar) {
        this.f2618b = str;
        this.a = nVar;
        this.c = bVar;
        n();
    }

    private long j() {
        long j = com.clevertap.android.sdk.product_config.a.a;
        String str = this.d.get("fetch_min_interval_seconds");
        try {
            return !TextUtils.isEmpty(str) ? (long) Double.parseDouble(str) : j;
        } catch (Exception e2) {
            e2.printStackTrace();
            this.a.m().s(e.a(this.a), "GetMinFetchIntervalInSeconds failed: " + e2.getLocalizedMessage());
            return j;
        }
    }

    private synchronized int l() {
        int i;
        i = 5;
        try {
            String str = this.d.get("rc_n");
            try {
                if (!TextUtils.isEmpty(str)) {
                    i = (int) Double.parseDouble(str);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                this.a.m().s(e.a(this.a), "GetNoOfCallsInAllowedWindow failed: " + e2.getLocalizedMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    private synchronized int m() {
        int i;
        i = 60;
        String str = this.d.get("rc_w");
        try {
            if (!TextUtils.isEmpty(str)) {
                i = (int) Double.parseDouble(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            this.a.m().s(e.a(this.a), "GetWindowIntervalInMinutes failed: " + e2.getLocalizedMessage());
        }
        return i;
    }

    private synchronized void v(int i) {
        long jL = l();
        if (i > 0 && jL != i) {
            this.d.put("rc_n", String.valueOf(i));
            y();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    private void w(String str, int i) {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != 3494368) {
            if (iHashCode == 3494377 && str.equals("rc_w")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals("rc_n")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            v(i);
        } else {
            if (b2 != 1) {
                return;
            }
            x(i);
        }
    }

    private synchronized void x(int i) {
        int iM = m();
        if (i > 0 && iM != i) {
            this.d.put("rc_w", String.valueOf(i));
            y();
        }
    }

    private synchronized void y() {
        Task taskA = com.clevertap.android.sdk.task.a.a(this.a).a();
        taskA.b(new c());
        taskA.d("ProductConfigSettings#updateConfigToFile", new b());
    }

    void d(com.clevertap.android.sdk.p0.b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("FileUtils can't be null");
        }
        com.clevertap.android.sdk.task.a.a(this.a).a().d("ProductConfigSettings#eraseStoredSettingsFile", new a(bVar));
    }

    String e() {
        return "Product_Config_" + this.a.d() + "_" + this.f2618b;
    }

    String f() {
        return e() + "/config_settings.json";
    }

    public String g() {
        return this.f2618b;
    }

    JSONObject h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e2) {
            e2.printStackTrace();
            this.a.m().s(e.a(this.a), "LoadSettings failed: " + e2.getLocalizedMessage());
            return null;
        }
    }

    synchronized long i() {
        long j;
        j = 0;
        String str = this.d.get("ts");
        try {
            if (!TextUtils.isEmpty(str)) {
                j = (long) Double.parseDouble(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            this.a.m().s(e.a(this.a), "GetLastFetchTimeStampInMillis failed: " + e2.getLocalizedMessage());
        }
        return j;
    }

    long k() {
        return Math.max(TimeUnit.MINUTES.toSeconds(m() / l()), j());
    }

    void n() {
        this.d.put("rc_n", String.valueOf(5));
        this.d.put("rc_w", String.valueOf(60));
        this.d.put("ts", String.valueOf(0));
        this.d.put("fetch_min_interval_seconds", String.valueOf(com.clevertap.android.sdk.product_config.a.a));
        this.a.m().s(e.a(this.a), "Settings loaded with default values: " + this.d);
    }

    synchronized void o(com.clevertap.android.sdk.p0.b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("fileutils can't be null");
        }
        try {
            p(h(bVar.c(f())));
        } catch (Exception e2) {
            e2.printStackTrace();
            this.a.m().s(e.a(this.a), "LoadSettings failed while reading file: " + e2.getLocalizedMessage());
        }
    }

    synchronized void p(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                try {
                    String strValueOf = String.valueOf(jSONObject.get(next));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        this.d.put(next, strValueOf);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    this.a.m().s(e.a(this.a), "Failed loading setting for key " + next + " Error: " + e2.getLocalizedMessage());
                }
            }
        }
        this.a.m().s(e.a(this.a), "LoadSettings completed with settings: " + this.d);
    }

    void q(com.clevertap.android.sdk.p0.b bVar) {
        n();
        d(bVar);
    }

    void r(JSONObject jSONObject) {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if (!TextUtils.isEmpty(next)) {
                        Object obj = jSONObject.get(next);
                        if (obj instanceof Number) {
                            int iDoubleValue = (int) ((Number) obj).doubleValue();
                            if ("rc_n".equalsIgnoreCase(next) || "rc_w".equalsIgnoreCase(next)) {
                                w(next, iDoubleValue);
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    this.a.m().s(e.a(this.a), "Product Config setARPValue failed " + e2.getLocalizedMessage());
                }
            }
        }
    }

    void s(String str) {
        this.f2618b = str;
    }

    synchronized void t(long j) {
        long jI = i();
        if (j >= 0 && jI != j) {
            this.d.put("ts", String.valueOf(j));
            y();
        }
    }

    synchronized void u(long j) {
        long j2 = j();
        if (j > 0 && j2 != j) {
            this.d.put("fetch_min_interval_seconds", String.valueOf(j));
        }
    }
}
