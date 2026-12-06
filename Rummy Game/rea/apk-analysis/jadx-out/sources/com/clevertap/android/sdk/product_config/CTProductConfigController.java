package com.clevertap.android.sdk.product_config;

import android.content.Context;
import android.text.TextUtils;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.s;
import com.clevertap.android.sdk.task.Task;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CTProductConfigController {
    final com.clevertap.android.sdk.p0.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f2615e;
    private final com.clevertap.android.sdk.c g;
    private final com.clevertap.android.sdk.d h;
    private final s i;
    private final com.clevertap.android.sdk.product_config.d j;
    final Map<String, String> a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<String, String> f2614b = Collections.synchronizedMap(new HashMap());
    AtomicBoolean c = new AtomicBoolean(false);
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final Map<String, String> k = Collections.synchronizedMap(new HashMap());

    private enum PROCESSING_STATE {
        INIT,
        FETCHED,
        ACTIVATED
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PROCESSING_STATE.values().length];
            a = iArr;
            try {
                iArr[PROCESSING_STATE.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[PROCESSING_STATE.FETCHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[PROCESSING_STATE.ACTIVATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    class b implements Callable<Void> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (this) {
                try {
                    HashMap map = new HashMap();
                    if (CTProductConfigController.this.k.isEmpty()) {
                        map = CTProductConfigController.this.t(CTProductConfigController.this.n());
                    } else {
                        map.putAll(CTProductConfigController.this.k);
                        CTProductConfigController.this.k.clear();
                    }
                    CTProductConfigController.this.a.clear();
                    if (!CTProductConfigController.this.f2614b.isEmpty()) {
                        CTProductConfigController.this.a.putAll(CTProductConfigController.this.f2614b);
                    }
                    CTProductConfigController.this.a.putAll(map);
                    CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Activated successfully with configs: " + CTProductConfigController.this.a);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Activate failed: " + e2.getLocalizedMessage());
                }
            }
            return null;
        }
    }

    class c implements com.clevertap.android.sdk.task.g<Void> {
        c() {
        }

        @Override // com.clevertap.android.sdk.task.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r2) {
            CTProductConfigController.this.F(PROCESSING_STATE.ACTIVATED);
        }
    }

    class d implements Callable<Void> {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Product Config: fetch Success");
            CTProductConfigController.this.F(PROCESSING_STATE.FETCHED);
            return null;
        }
    }

    class e implements Callable<Void> {
        final /* synthetic */ HashMap a;

        e(HashMap map) {
            this.a = map;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (this) {
                if (this.a == null || this.a.isEmpty()) {
                    CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Product Config: setDefaults Completed with: " + CTProductConfigController.this.f2614b);
                } else {
                    for (Map.Entry entry : this.a.entrySet()) {
                        if (entry != null) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            try {
                                if (!TextUtils.isEmpty(str) && com.clevertap.android.sdk.product_config.e.b(value)) {
                                    CTProductConfigController.this.f2614b.put(str, String.valueOf(value));
                                }
                            } catch (Exception e2) {
                                CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Product Config: setDefaults Failed for Key: " + str + " with Error: " + e2.getLocalizedMessage());
                            }
                        }
                    }
                    CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Product Config: setDefaults Completed with: " + CTProductConfigController.this.f2614b);
                }
                throw th;
            }
            return null;
        }
    }

    class f implements com.clevertap.android.sdk.task.g<Void> {
        f() {
        }

        @Override // com.clevertap.android.sdk.task.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r1) {
            CTProductConfigController.this.v();
        }
    }

    class g implements Callable<Void> {
        g() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (this) {
                try {
                    String strR = CTProductConfigController.this.r();
                    CTProductConfigController.this.d.a(strR);
                    CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Reset Deleted Dir: " + strR);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Reset failed: " + e2.getLocalizedMessage());
                }
            }
            return null;
        }
    }

    class h implements Callable<Boolean> {
        h() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Boolean bool;
            synchronized (this) {
                try {
                    try {
                        if (!CTProductConfigController.this.f2614b.isEmpty()) {
                            CTProductConfigController.this.a.putAll(CTProductConfigController.this.f2614b);
                        }
                        HashMap mapT = CTProductConfigController.this.t(CTProductConfigController.this.n());
                        if (!mapT.isEmpty()) {
                            CTProductConfigController.this.k.putAll(mapT);
                        }
                        CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "Loaded configs ready to be applied: " + CTProductConfigController.this.k);
                        CTProductConfigController.this.j.o(CTProductConfigController.this.d);
                        CTProductConfigController.this.c.set(true);
                        bool = Boolean.TRUE;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        CTProductConfigController.this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(CTProductConfigController.this.f2615e), "InitAsync failed - " + e2.getLocalizedMessage());
                        return Boolean.FALSE;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return bool;
        }
    }

    class i implements com.clevertap.android.sdk.task.g<Boolean> {
        i() {
        }

        @Override // com.clevertap.android.sdk.task.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            CTProductConfigController.this.F(PROCESSING_STATE.INIT);
        }
    }

    CTProductConfigController(Context context, n nVar, com.clevertap.android.sdk.c cVar, s sVar, com.clevertap.android.sdk.d dVar, com.clevertap.android.sdk.product_config.d dVar2, com.clevertap.android.sdk.p0.b bVar) {
        this.f2615e = nVar;
        this.i = sVar;
        this.h = dVar;
        this.g = cVar;
        this.j = dVar2;
        this.d = bVar;
        v();
    }

    private void A() {
        if (this.h.i() != null) {
            this.h.i().onFetched();
        }
    }

    private void B() {
        if (this.h.i() != null) {
            this.f2615e.m().s(this.f2615e.d(), "Product Config initialized");
            this.h.i().onInit();
        }
    }

    private synchronized void C(JSONObject jSONObject) {
        HashMap<String, String> mapH = h(jSONObject);
        this.k.clear();
        this.k.putAll(mapH);
        this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "Product Config: Fetched response:" + jSONObject);
        Integer num = null;
        try {
            num = (Integer) jSONObject.get("ts");
        } catch (Exception e2) {
            e2.printStackTrace();
            this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "ParseFetchedResponse failed: " + e2.getLocalizedMessage());
        }
        if (num != null) {
            this.j.t(((long) num.intValue()) * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(PROCESSING_STATE processing_state) {
        if (processing_state != null) {
            int i2 = a.a[processing_state.ordinal()];
            if (i2 == 1) {
                B();
            } else if (i2 == 2) {
                A();
            } else {
                if (i2 != 3) {
                    return;
                }
                x();
            }
        }
    }

    private boolean g(long j) {
        if (!(!TextUtils.isEmpty(this.j.g()))) {
            this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "Product Config: Throttled due to empty Guid");
            return false;
        }
        long jI = this.j.i();
        long jCurrentTimeMillis = (System.currentTimeMillis() - jI) - TimeUnit.SECONDS.toMillis(j);
        if (jCurrentTimeMillis > 0) {
            return true;
        }
        this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "Throttled since you made frequent request- [Last Request Time-" + new Date(jI) + "], Try again in " + ((-jCurrentTimeMillis) / 1000) + " seconds");
        return false;
    }

    private HashMap<String, String> h(JSONObject jSONObject) {
        HashMap<String, String> map = new HashMap<>();
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("kv");
            if (jSONArray != null && jSONArray.length() > 0) {
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        JSONObject jSONObject2 = (JSONObject) jSONArray.get(i2);
                        if (jSONObject2 != null) {
                            String string = jSONObject2.getString("n");
                            String string2 = jSONObject2.getString("v");
                            if (!TextUtils.isEmpty(string)) {
                                map.put(string, string2);
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "ConvertServerJsonToMap failed: " + e2.getLocalizedMessage());
                    }
                }
            }
            return map;
        } catch (JSONException e3) {
            e3.printStackTrace();
            this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "ConvertServerJsonToMap failed - " + e3.getLocalizedMessage());
            return map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, String> t(String str) throws Throwable {
        HashMap<String, String> map = new HashMap<>();
        try {
            String strC = this.d.c(str);
            this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "GetStoredValues reading file success:[ " + str + "]--[Content]" + strC);
            if (!TextUtils.isEmpty(strC)) {
                try {
                    JSONObject jSONObject = new JSONObject(strC);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next)) {
                            try {
                                String strValueOf = String.valueOf(jSONObject.get(next));
                                if (!TextUtils.isEmpty(strValueOf)) {
                                    map.put(next, strValueOf);
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "GetStoredValues for key " + next + " while parsing json: " + e2.getLocalizedMessage());
                            }
                        }
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "GetStoredValues failed due to malformed json: " + e3.getLocalizedMessage());
                }
            }
            return map;
        } catch (Exception e4) {
            e4.printStackTrace();
            this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "GetStoredValues reading file failed: " + e4.getLocalizedMessage());
            return map;
        }
    }

    private void x() {
        if (this.h.i() != null) {
            this.h.i().onActivated();
        }
    }

    public void D() {
        this.f2614b.clear();
        this.a.clear();
        this.j.n();
        i();
    }

    public void E() {
        this.j.q(this.d);
    }

    public void G(JSONObject jSONObject) {
        this.j.r(jSONObject);
    }

    public void H(HashMap<String, Object> map) {
        Task taskA = com.clevertap.android.sdk.task.a.a(this.f2615e).a();
        taskA.b(new f());
        taskA.d("ProductConfig#setDefaultsUsingHashMap", new e(map));
    }

    public void I(String str) {
        if (w() || TextUtils.isEmpty(str)) {
            return;
        }
        this.j.s(str);
        v();
    }

    public void J(long j) {
        this.j.u(j);
    }

    public void f() {
        if (TextUtils.isEmpty(this.j.g())) {
            return;
        }
        Task taskA = com.clevertap.android.sdk.task.a.a(this.f2615e).a();
        taskA.b(new c());
        taskA.d("activateProductConfigs", new b());
    }

    void i() {
        com.clevertap.android.sdk.task.a.a(this.f2615e).a().d("eraseStoredConfigs", new g());
    }

    public void j() {
        k(this.j.k());
    }

    public void k(long j) {
        if (g(j)) {
            m();
        }
    }

    public void l() {
        j();
        this.f.set(true);
    }

    public void m() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("t", 0);
            jSONObject.put("evtName", "wzrk_fetch");
            jSONObject.put("evtData", jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.g.b(jSONObject);
        this.i.Z(true);
        this.f2615e.m().s(this.f2615e.d(), "Product Config : Fetching product config");
    }

    String n() {
        return r() + "/activated.json";
    }

    public Boolean o(String str) {
        if (this.c.get() && !TextUtils.isEmpty(str)) {
            String str2 = this.a.get(str);
            if (!TextUtils.isEmpty(str2)) {
                return Boolean.valueOf(Boolean.parseBoolean(str2));
            }
        }
        return com.clevertap.android.sdk.product_config.a.f2617b;
    }

    public Double p(String str) {
        if (this.c.get() && !TextUtils.isEmpty(str)) {
            try {
                String str2 = this.a.get(str);
                if (!TextUtils.isEmpty(str2)) {
                    return Double.valueOf(Double.parseDouble(str2));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "Error getting Double for Key-" + str + " " + e2.getLocalizedMessage());
            }
        }
        return com.clevertap.android.sdk.product_config.a.c;
    }

    public long q() {
        return this.j.i();
    }

    String r() {
        return "Product_Config_" + this.f2615e.d() + "_" + this.j.g();
    }

    public com.clevertap.android.sdk.product_config.d s() {
        return this.j;
    }

    public String u(String str) {
        if (!this.c.get() || TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = this.a.get(str);
        return !TextUtils.isEmpty(str2) ? str2 : "";
    }

    void v() {
        if (TextUtils.isEmpty(this.j.g())) {
            return;
        }
        Task taskA = com.clevertap.android.sdk.task.a.a(this.f2615e).a();
        taskA.b(new i());
        taskA.d("ProductConfig#initAsync", new h());
    }

    public boolean w() {
        return this.c.get();
    }

    public void y() {
        this.f.compareAndSet(true, false);
        this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "Fetch Failed");
    }

    public void z(JSONObject jSONObject) {
        if (TextUtils.isEmpty(this.j.g())) {
            return;
        }
        synchronized (this) {
            if (jSONObject != null) {
                try {
                    C(jSONObject);
                    this.d.d(r(), "activated.json", new JSONObject(this.k));
                    this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "Fetch file-[" + n() + "] write success: " + this.k);
                    com.clevertap.android.sdk.task.a.a(this.f2615e).b().d("sendPCFetchSuccessCallback", new d());
                    if (this.f.getAndSet(false)) {
                        f();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    this.f2615e.m().s(com.clevertap.android.sdk.product_config.e.a(this.f2615e), "Product Config: fetch Failed");
                    F(PROCESSING_STATE.FETCHED);
                    this.f.compareAndSet(true, false);
                }
            }
        }
    }
}
