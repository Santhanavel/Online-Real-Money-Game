package com.clevertap.android.sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.clevertap.android.sdk.validation.Validator;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AnalyticsManager extends com.clevertap.android.sdk.c {
    private final j a;
    private final com.clevertap.android.sdk.events.a c;
    private final com.clevertap.android.sdk.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f2437e;
    private final Context f;
    private final r g;
    private final s h;
    private final u i;
    private final b0 j;
    private final com.clevertap.android.sdk.validation.d k;
    private final Validator l;
    private NumberValueType p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, Integer> f2436b = new HashMap<>(8);
    private final HashMap<String, Object> m = new HashMap<>();
    private final Object n = new Object();
    private final HashMap<String, Object> o = new HashMap<>();

    enum NumberValueType {
        INT_NUMBER,
        FLOAT_NUMBER,
        DOUBLE_NUMBER
    }

    class a implements Callable<Void> {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f2438b;

        a(String str, ArrayList arrayList) {
            this.a = str;
            this.f2438b = arrayList;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            AnalyticsManager.this.j(this.f2438b, this.a, AnalyticsManager.this.j.x(this.a) != null ? "$add" : "$set");
            return null;
        }
    }

    class b implements Callable<Void> {
        final /* synthetic */ Bundle a;

        b(Bundle bundle) {
            this.a = bundle;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                d0.n("Received in-app via push payload: " + this.a.getString("wzrk_inapp"));
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("inapp_notifs", jSONArray);
                jSONArray.put(new JSONObject(this.a.getString("wzrk_inapp")));
                new com.clevertap.android.sdk.o0.j(new com.clevertap.android.sdk.o0.e(), AnalyticsManager.this.f2437e, AnalyticsManager.this.g, true).a(jSONObject, null, AnalyticsManager.this.f);
            } catch (Throwable th) {
                d0.q("Failed to display inapp notification from push notification payload", th);
            }
            return null;
        }
    }

    class c implements Callable<Void> {
        final /* synthetic */ Bundle a;

        c(Bundle bundle) {
            this.a = bundle;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                d0.n("Received inbox via push payload: " + this.a.getString("wzrk_inbox"));
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                jSONObject.put("inbox_notifs", jSONArray);
                JSONObject jSONObject2 = new JSONObject(this.a.getString("wzrk_inbox"));
                jSONObject2.put("_id", String.valueOf(System.currentTimeMillis() / 1000));
                jSONArray.put(jSONObject2);
                new com.clevertap.android.sdk.o0.k(new com.clevertap.android.sdk.o0.e(), AnalyticsManager.this.f2437e, AnalyticsManager.this.a, AnalyticsManager.this.d, AnalyticsManager.this.g).a(jSONObject, null, AnalyticsManager.this.f);
            } catch (Throwable th) {
                d0.q("Failed to process inbox message from push notification payload", th);
            }
            return null;
        }
    }

    class d implements Callable<Void> {
        final /* synthetic */ Map a;

        d(Map map) {
            this.a = map;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            AnalyticsManager.this.k(this.a);
            return null;
        }
    }

    class e implements Callable<Void> {
        final /* synthetic */ ArrayList a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2442b;

        e(ArrayList arrayList, String str) {
            this.a = arrayList;
            this.f2442b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            AnalyticsManager.this.j(this.a, this.f2442b, "$remove");
            return null;
        }
    }

    class f implements Callable<Void> {
        final /* synthetic */ String a;

        f(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            AnalyticsManager.this.l(this.a);
            return null;
        }
    }

    class g implements Callable<Void> {
        final /* synthetic */ ArrayList a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2444b;

        g(ArrayList arrayList, String str) {
            this.a = arrayList;
            this.f2444b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            AnalyticsManager.this.j(this.a, this.f2444b, "$set");
            return null;
        }
    }

    static /* synthetic */ class h {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NumberValueType.values().length];
            a = iArr;
            try {
                iArr[NumberValueType.DOUBLE_NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NumberValueType.FLOAT_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    AnalyticsManager(Context context, n nVar, com.clevertap.android.sdk.events.a aVar, Validator validator, com.clevertap.android.sdk.validation.d dVar, s sVar, b0 b0Var, u uVar, com.clevertap.android.sdk.d dVar2, r rVar, j jVar) {
        this.f = context;
        this.f2437e = nVar;
        this.c = aVar;
        this.l = validator;
        this.k = dVar;
        this.h = sVar;
        this.j = b0Var;
        this.i = uVar;
        this.d = dVar2;
        this.a = jVar;
        this.g = rVar;
    }

    private NumberValueType B(Number number) {
        if (number.equals(Integer.valueOf(number.intValue()))) {
            this.p = NumberValueType.INT_NUMBER;
        } else if (number.equals(Double.valueOf(number.doubleValue()))) {
            this.p = NumberValueType.DOUBLE_NUMBER;
        } else if (number.equals(Float.valueOf(number.floatValue()))) {
            this.p = NumberValueType.FLOAT_NUMBER;
        }
        return this.p;
    }

    private void C(Bundle bundle) {
        try {
            new com.clevertap.android.sdk.o0.g(new com.clevertap.android.sdk.o0.e(), this.f2437e, this.d, this.g).a(com.clevertap.android.sdk.p0.a.a(bundle), null, this.f);
        } catch (Throwable th) {
            d0.q("Failed to process Display Unit from push notification payload", th);
        }
    }

    private JSONArray c(ArrayList<String> arrayList, String str) {
        if (arrayList != null && str != null) {
            try {
                JSONArray jSONArray = new JSONArray();
                for (String str2 : arrayList) {
                    if (str2 == null) {
                        str2 = "";
                    }
                    com.clevertap.android.sdk.validation.b bVarD = this.l.d(str2);
                    if (bVarD.a() != 0) {
                        this.k.b(bVarD);
                    }
                    String string = bVarD.c() != null ? bVarD.c().toString() : null;
                    if (string != null && !string.isEmpty()) {
                        jSONArray.put(string);
                    }
                    f(str);
                    return null;
                }
                return jSONArray;
            } catch (Throwable th) {
                this.f2437e.m().t(this.f2437e.d(), "Error cleaning multi values for key " + str, th);
                f(str);
            }
        }
        return null;
    }

    private JSONArray d(String str, String str2) {
        boolean zEquals = str2.equals("$remove");
        boolean zEquals2 = str2.equals("$add");
        if (!zEquals && !zEquals2) {
            return new JSONArray();
        }
        Object objH = h(str);
        if (objH == null) {
            if (zEquals) {
                return null;
            }
            return new JSONArray();
        }
        if (objH instanceof JSONArray) {
            return (JSONArray) objH;
        }
        JSONArray jSONArray = zEquals2 ? new JSONArray() : null;
        String strM = m(objH);
        return strM != null ? new JSONArray().put(strM) : jSONArray;
    }

    private void e(Number number, String str, String str2) {
        if (str == null || number == null) {
            return;
        }
        try {
            com.clevertap.android.sdk.validation.b bVarE = this.l.e(str);
            String string = bVarE.c().toString();
            if (string.isEmpty()) {
                com.clevertap.android.sdk.validation.b bVarB = com.clevertap.android.sdk.validation.c.b(512, 2, string);
                this.k.b(bVarB);
                this.f2437e.m().f(this.f2437e.d(), bVarB.b());
                return;
            }
            if (number.intValue() >= 0 && number.doubleValue() >= 0.0d && number.floatValue() >= 0.0f) {
                if (bVarE.a() != 0) {
                    this.k.b(bVarE);
                }
                this.j.N(string, i(string, number, str2));
                this.c.d(new JSONObject().put(string, new JSONObject().put(str2, number)));
                return;
            }
            com.clevertap.android.sdk.validation.b bVarB2 = com.clevertap.android.sdk.validation.c.b(512, 25, string);
            this.k.b(bVarB2);
            this.f2437e.m().f(this.f2437e.d(), bVarB2.b());
        } catch (Throwable th) {
            this.f2437e.m().t(this.f2437e.d(), "Failed to update profile value for key " + str, th);
        }
    }

    private void g(String str) {
        this.k.b(com.clevertap.android.sdk.validation.c.b(523, 23, str));
        this.f2437e.m().f(this.f2437e.d(), "Invalid multi-value property key " + str + " profile multi value operation aborted");
    }

    private Object h(String str) {
        return this.j.x(str);
    }

    private Number i(String str, Number number, String str2) {
        Number number2 = (Number) h(str);
        if (number2 == null) {
            int i = h.a[B(number).ordinal()];
            if (i == 1) {
                if (str2.equals("$incr")) {
                    return Double.valueOf(number.doubleValue());
                }
                if (str2.equals("$decr")) {
                    return Double.valueOf(-number.doubleValue());
                }
                return null;
            }
            if (i != 2) {
                if (str2.equals("$incr")) {
                    return Integer.valueOf(number.intValue());
                }
                if (str2.equals("$decr")) {
                    return Integer.valueOf(-number.intValue());
                }
                return null;
            }
            if (str2.equals("$incr")) {
                return Float.valueOf(number.floatValue());
            }
            if (str2.equals("$decr")) {
                return Float.valueOf(-number.floatValue());
            }
            return null;
        }
        int i2 = h.a[B(number2).ordinal()];
        if (i2 == 1) {
            if (str2.equals("$incr")) {
                return Double.valueOf(number2.doubleValue() + number.doubleValue());
            }
            if (str2.equals("$decr")) {
                return Double.valueOf(number2.doubleValue() - number.doubleValue());
            }
            return null;
        }
        if (i2 != 2) {
            if (str2.equals("$incr")) {
                return Integer.valueOf(number2.intValue() + number.intValue());
            }
            if (str2.equals("$decr")) {
                return Integer.valueOf(number2.intValue() - number.intValue());
            }
            return null;
        }
        if (str2.equals("$incr")) {
            return Float.valueOf(number2.floatValue() + number.floatValue());
        }
        if (str2.equals("$decr")) {
            return Float.valueOf(number2.floatValue() - number.floatValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(ArrayList<String> arrayList, String str, String str2) {
        if (str == null) {
            return;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            f(str);
            return;
        }
        com.clevertap.android.sdk.validation.b bVarC = this.l.c(str);
        if (bVarC.a() != 0) {
            this.k.b(bVarC);
        }
        String string = bVarC.c() != null ? bVarC.c().toString() : null;
        if (string == null || string.isEmpty()) {
            g(str);
            return;
        }
        try {
            n(d(string, str2), c(arrayList, string), arrayList, string, str2);
        } catch (Throwable th) {
            this.f2437e.m().t(this.f2437e.d(), "Error handling multi value operation for key " + string, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void k(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                com.clevertap.android.sdk.validation.b bVarE = this.l.e(str);
                String string = bVarE.c().toString();
                if (bVarE.a() != 0) {
                    this.k.b(bVarE);
                }
                if (string.isEmpty()) {
                    com.clevertap.android.sdk.validation.b bVarB = com.clevertap.android.sdk.validation.c.b(512, 2, new String[0]);
                    this.k.b(bVarB);
                    this.f2437e.m().f(this.f2437e.d(), bVarB.b());
                } else {
                    try {
                        com.clevertap.android.sdk.validation.b bVarF = this.l.f(obj, Validator.ValidationContext.Profile);
                        Object objC = bVarF.c();
                        if (bVarF.a() != 0) {
                            this.k.b(bVarF);
                        }
                        if (string.equalsIgnoreCase("Phone")) {
                            try {
                                objC = objC.toString();
                                String strW = this.i.w();
                                if ((strW == null || strW.isEmpty()) && !objC.startsWith("+")) {
                                    com.clevertap.android.sdk.validation.b bVarB2 = com.clevertap.android.sdk.validation.c.b(512, 4, objC);
                                    this.k.b(bVarB2);
                                    this.f2437e.m().f(this.f2437e.d(), bVarB2.b());
                                }
                                d0 d0VarM = this.f2437e.m();
                                String strD = this.f2437e.d();
                                StringBuilder sb = new StringBuilder();
                                sb.append("Profile phone is: ");
                                sb.append((Object) objC);
                                sb.append(" device country code is: ");
                                if (strW == null) {
                                    strW = "null";
                                }
                                sb.append(strW);
                                d0VarM.s(strD, sb.toString());
                            } catch (Exception e2) {
                                this.k.b(com.clevertap.android.sdk.validation.c.b(512, 5, new String[0]));
                                this.f2437e.m().f(this.f2437e.d(), "Invalid phone number: " + e2.getLocalizedMessage());
                            }
                        }
                        jSONObject2.put(string, objC);
                        jSONObject.put(string, objC);
                    } catch (Throwable unused) {
                        String[] strArr = new String[2];
                        strArr[0] = obj != null ? obj.toString() : "";
                        strArr[1] = string;
                        com.clevertap.android.sdk.validation.b bVarB3 = com.clevertap.android.sdk.validation.c.b(512, 3, strArr);
                        this.k.b(bVarB3);
                        this.f2437e.m().f(this.f2437e.d(), bVarB3.b());
                    }
                }
            }
            this.f2437e.m().s(this.f2437e.d(), "Constructed custom profile: " + jSONObject.toString());
            if (jSONObject2.length() > 0) {
                this.j.P(jSONObject2);
            }
            this.c.d(jSONObject);
        } catch (Throwable th) {
            this.f2437e.m().t(this.f2437e.d(), "Failed to push profile", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(String str) {
        if (str == null) {
            str = "";
        }
        try {
            com.clevertap.android.sdk.validation.b bVarE = this.l.e(str);
            String string = bVarE.c().toString();
            if (string.isEmpty()) {
                com.clevertap.android.sdk.validation.b bVarB = com.clevertap.android.sdk.validation.c.b(512, 6, new String[0]);
                this.k.b(bVarB);
                this.f2437e.m().f(this.f2437e.d(), bVarB.b());
                return;
            }
            if (bVarE.a() != 0) {
                this.k.b(bVarE);
            }
            this.j.I(string);
            this.c.d(new JSONObject().put(string, new JSONObject().put("$delete", true)));
            this.f2437e.m().s(this.f2437e.d(), "removing value for key " + string + " from user profile");
        } catch (Throwable th) {
            this.f2437e.m().t(this.f2437e.d(), "Failed to remove profile value for key " + str, th);
        }
    }

    private String m(Object obj) {
        String strK = com.clevertap.android.sdk.p0.a.k(obj);
        if (strK == null) {
            return strK;
        }
        com.clevertap.android.sdk.validation.b bVarD = this.l.d(strK);
        if (bVarD.a() != 0) {
            this.k.b(bVarD);
        }
        if (bVarD.c() != null) {
            return bVarD.c().toString();
        }
        return null;
    }

    private void n(JSONArray jSONArray, JSONArray jSONArray2, ArrayList<String> arrayList, String str, String str2) {
        if (jSONArray == null || jSONArray2 == null || arrayList == null || str == null || str2 == null) {
            return;
        }
        try {
            com.clevertap.android.sdk.validation.b bVarJ = this.l.j(jSONArray, jSONArray2, str2.equals("$remove") ? "multiValuePropertyRemoveValues" : "multiValuePropertyAddValues", str);
            if (bVarJ.a() != 0) {
                this.k.b(bVarJ);
            }
            JSONArray jSONArray3 = (JSONArray) bVarJ.c();
            if (jSONArray3 == null || jSONArray3.length() <= 0) {
                this.j.I(str);
            } else {
                this.j.N(str, jSONArray3);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str2, new JSONArray((Collection) arrayList));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(str, jSONObject);
            this.c.d(jSONObject2);
            this.f2437e.m().s(this.f2437e.d(), "Constructed multi-value profile push: " + jSONObject2.toString());
        } catch (Throwable th) {
            this.f2437e.m().t(this.f2437e.d(), "Error pushing multiValue for key " + str, th);
        }
    }

    private boolean y(Bundle bundle, HashMap<String, Object> map, int i) {
        boolean z;
        synchronized (this.n) {
            z = false;
            try {
                String string = bundle.getString("wzrk_id");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (map.containsKey(string) && jCurrentTimeMillis - ((Long) map.get(string)).longValue() < i) {
                    z = true;
                }
                map.put(string, Long.valueOf(jCurrentTimeMillis));
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    public void A() {
        this.h.I(false);
        E();
    }

    public void D(String str, Number number) {
        e(number, str, "$incr");
    }

    public void E() {
        if (this.f2437e.t()) {
            this.h.I(true);
            this.f2437e.m().f(this.f2437e.d(), "App Launched Events disabled in the Android Manifest file");
        } else {
            if (this.h.w()) {
                this.f2437e.m().s(this.f2437e.d(), "App Launched has already been triggered. Will not trigger it ");
                return;
            }
            this.f2437e.m().s(this.f2437e.d(), "Firing App Launched event");
            this.h.I(true);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("evtName", "App Launched");
                jSONObject.put("evtData", this.i.p());
            } catch (Throwable unused) {
            }
            this.c.f(this.f, jSONObject, 4);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void F(HashMap<String, Object> map, ArrayList<HashMap<String, Object>> arrayList) {
        int i;
        if (map == null || arrayList == null) {
            this.f2437e.m().f(this.f2437e.d(), "Invalid Charged event: details and or items is null");
            return;
        }
        if (arrayList.size() > 50) {
            com.clevertap.android.sdk.validation.b bVarA = com.clevertap.android.sdk.validation.c.a(522);
            this.f2437e.m().f(this.f2437e.d(), bVarA.b());
            this.k.b(bVarA);
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> it = map.keySet().iterator();
            while (true) {
                i = 2;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Object obj = map.get(next);
                com.clevertap.android.sdk.validation.b bVarE = this.l.e(next);
                String string = bVarE.c().toString();
                if (bVarE.a() != 0) {
                    jSONObject2.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarE));
                }
                try {
                    com.clevertap.android.sdk.validation.b bVarF = this.l.f(obj, Validator.ValidationContext.Event);
                    Object objC = bVarF.c();
                    if (bVarF.a() != 0) {
                        jSONObject2.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarF));
                    }
                    jSONObject.put(string, objC);
                } catch (IllegalArgumentException unused) {
                    String[] strArr = new String[3];
                    strArr[0] = "Charged";
                    strArr[1] = string;
                    strArr[2] = obj != null ? obj.toString() : "";
                    com.clevertap.android.sdk.validation.b bVarB = com.clevertap.android.sdk.validation.c.b(511, 7, strArr);
                    this.k.b(bVarB);
                    this.f2437e.m().f(this.f2437e.d(), bVarB.b());
                }
            }
            JSONArray jSONArray = new JSONArray();
            for (HashMap<String, Object> map2 : arrayList) {
                JSONObject jSONObject3 = new JSONObject();
                for (String str : map2.keySet()) {
                    Object obj2 = map2.get(str);
                    com.clevertap.android.sdk.validation.b bVarE2 = this.l.e(str);
                    String string2 = bVarE2.c().toString();
                    if (bVarE2.a() != 0) {
                        jSONObject2.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarE2));
                    }
                    try {
                        com.clevertap.android.sdk.validation.b bVarF2 = this.l.f(obj2, Validator.ValidationContext.Event);
                        Object objC2 = bVarF2.c();
                        if (bVarF2.a() != 0) {
                            jSONObject2.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarF2));
                        }
                        jSONObject3.put(string2, objC2);
                    } catch (IllegalArgumentException unused2) {
                        String[] strArr2 = new String[i];
                        strArr2[0] = string2;
                        strArr2[1] = obj2 != null ? obj2.toString() : "";
                        com.clevertap.android.sdk.validation.b bVarB2 = com.clevertap.android.sdk.validation.c.b(511, 15, strArr2);
                        this.f2437e.m().f(this.f2437e.d(), bVarB2.b());
                        this.k.b(bVarB2);
                        i = 2;
                    }
                }
                jSONArray.put(jSONObject3);
                i = 2;
            }
            jSONObject.put("Items", jSONArray);
            jSONObject2.put("evtName", "Charged");
            jSONObject2.put("evtData", jSONObject);
            this.c.f(this.f, jSONObject2, 4);
        } catch (Throwable unused3) {
        }
    }

    synchronized void G(Uri uri, boolean z) {
        if (uri == null) {
            return;
        }
        try {
            JSONObject jSONObjectB = com.clevertap.android.sdk.p0.e.b(uri);
            if (jSONObjectB.has("us")) {
                this.h.b0(jSONObjectB.get("us").toString());
            }
            if (jSONObjectB.has("um")) {
                this.h.X(jSONObjectB.get("um").toString());
            }
            if (jSONObjectB.has("uc")) {
                this.h.K(jSONObjectB.get("uc").toString());
            }
            jSONObjectB.put("referrer", uri.toString());
            if (z) {
                jSONObjectB.put("install", true);
            }
            R(jSONObjectB);
        } catch (Throwable th) {
            this.f2437e.m().t(this.f2437e.d(), "Failed to push deep link", th);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void H(String str) {
        com.clevertap.android.sdk.displayunits.c.a aVarB;
        JSONObject jSONObjectE;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("evtName", "Notification Clicked");
            if (this.g.c() != null && (aVarB = this.g.c().b(str)) != null && (jSONObjectE = aVarB.e()) != null) {
                jSONObject.put("evtData", jSONObjectE);
                try {
                    this.h.c0(jSONObjectE);
                } catch (Throwable unused) {
                }
            }
            this.c.f(this.f, jSONObject, 4);
        } catch (Throwable th) {
            this.f2437e.m().s(this.f2437e.d(), "DisplayUnit : Failed to push Display Unit clicked event" + th);
        }
    }

    public void I(String str) {
        com.clevertap.android.sdk.displayunits.c.a aVarB;
        JSONObject jSONObjectE;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("evtName", "Notification Viewed");
            if (this.g.c() != null && (aVarB = this.g.c().b(str)) != null && (jSONObjectE = aVarB.e()) != null) {
                jSONObject.put("evtData", jSONObjectE);
            }
            this.c.f(this.f, jSONObject, 4);
        } catch (Throwable th) {
            this.f2437e.m().s(this.f2437e.d(), "DisplayUnit : Failed to push Display Unit viewed event" + th);
        }
    }

    public void J(String str, Map<String, Object> map) {
        if (str == null || str.equals("")) {
            return;
        }
        com.clevertap.android.sdk.validation.b bVarI = this.l.i(str);
        if (bVarI.a() > 0) {
            this.k.b(bVarI);
            return;
        }
        com.clevertap.android.sdk.validation.b bVarH = this.l.h(str);
        if (bVarH.a() > 0) {
            this.k.b(bVarH);
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            com.clevertap.android.sdk.validation.b bVarB = this.l.b(str);
            if (bVarB.a() != 0) {
                jSONObject.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarB));
            }
            String string = bVarB.c().toString();
            JSONObject jSONObject2 = new JSONObject();
            for (String str2 : map.keySet()) {
                Object obj = map.get(str2);
                com.clevertap.android.sdk.validation.b bVarE = this.l.e(str2);
                String string2 = bVarE.c().toString();
                if (bVarE.a() != 0) {
                    jSONObject.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarE));
                }
                try {
                    com.clevertap.android.sdk.validation.b bVarF = this.l.f(obj, Validator.ValidationContext.Event);
                    Object objC = bVarF.c();
                    if (bVarF.a() != 0) {
                        jSONObject.put("wzrk_error", com.clevertap.android.sdk.p0.a.c(bVarF));
                    }
                    jSONObject2.put(string2, objC);
                } catch (IllegalArgumentException unused) {
                    String[] strArr = new String[3];
                    strArr[0] = string;
                    strArr[1] = string2;
                    strArr[2] = obj != null ? obj.toString() : "";
                    com.clevertap.android.sdk.validation.b bVarB2 = com.clevertap.android.sdk.validation.c.b(512, 7, strArr);
                    this.f2437e.m().f(this.f2437e.d(), bVarB2.b());
                    this.k.b(bVarB2);
                }
            }
            jSONObject.put("evtName", string);
            jSONObject.put("evtData", jSONObject2);
            this.c.f(this.f, jSONObject, 4);
        } catch (Throwable unused2) {
        }
    }

    public void K(boolean z, com.clevertap.android.sdk.inapp.u uVar, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectF = com.clevertap.android.sdk.p0.a.f(uVar);
            if (bundle != null) {
                for (String str : bundle.keySet()) {
                    Object obj = bundle.get(str);
                    if (obj != null) {
                        jSONObjectF.put(str, obj);
                    }
                }
            }
            if (z) {
                try {
                    this.h.c0(jSONObjectF);
                } catch (Throwable unused) {
                }
                jSONObject.put("evtName", "Notification Clicked");
            } else {
                jSONObject.put("evtName", "Notification Viewed");
            }
            jSONObject.put("evtData", jSONObjectF);
            this.c.f(this.f, jSONObject, 4);
        } catch (Throwable unused2) {
        }
    }

    void L(boolean z, com.clevertap.android.sdk.inbox.i iVar, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectG = com.clevertap.android.sdk.p0.a.g(iVar);
            if (bundle != null) {
                for (String str : bundle.keySet()) {
                    Object obj = bundle.get(str);
                    if (obj != null) {
                        jSONObjectG.put(str, obj);
                    }
                }
            }
            if (z) {
                try {
                    this.h.c0(jSONObjectG);
                } catch (Throwable unused) {
                }
                jSONObject.put("evtName", "Notification Clicked");
            } else {
                jSONObject.put("evtName", "Notification Viewed");
            }
            jSONObject.put("evtData", jSONObjectG);
            this.c.f(this.f, jSONObject, 4);
        } catch (Throwable unused2) {
        }
    }

    public void M(String str) {
        try {
            this.f2437e.m().s(this.f2437e.d(), "Referrer received: " + str);
            if (str == null) {
                return;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            if (this.f2436b.containsKey(str) && iCurrentTimeMillis - this.f2436b.get(str).intValue() < 10) {
                this.f2437e.m().s(this.f2437e.d(), "Skipping install referrer due to duplicate within 10 seconds");
                return;
            }
            this.f2436b.put(str, Integer.valueOf(iCurrentTimeMillis));
            G(Uri.parse("wzrk://track?install=true&" + str), true);
        } catch (Throwable unused) {
        }
    }

    public synchronized void N(String str, String str2, String str3) {
        if (str == null && str2 == null && str3 == null) {
            return;
        }
        try {
            if (g0.c(this.f, "app_install_status", 0) != 0) {
                d0.a("Install referrer has already been set. Will not override it");
                return;
            }
            g0.o(this.f, "app_install_status", 1);
            if (str != null) {
                str = Uri.encode(str);
            }
            if (str2 != null) {
                str2 = Uri.encode(str2);
            }
            if (str3 != null) {
                str3 = Uri.encode(str3);
            }
            String str4 = "wzrk://track?install=true";
            if (str != null) {
                str4 = "wzrk://track?install=true&utm_source=" + str;
            }
            if (str2 != null) {
                str4 = str4 + "&utm_medium=" + str2;
            }
            if (str3 != null) {
                str4 = str4 + "&utm_campaign=" + str3;
            }
            G(Uri.parse(str4), true);
        } catch (Throwable th) {
            d0.q("Failed to push install referrer", th);
        }
    }

    public void O(Bundle bundle) {
        if (this.f2437e.o()) {
            this.f2437e.m().f(this.f2437e.d(), "is Analytics Only - will not process Notification Clicked event.");
            return;
        }
        if (bundle == null || bundle.isEmpty() || bundle.get("wzrk_pn") == null) {
            d0 d0VarM = this.f2437e.m();
            String strD = this.f2437e.d();
            StringBuilder sb = new StringBuilder();
            sb.append("Push notification: ");
            sb.append(bundle == null ? "NULL" : bundle.toString());
            sb.append(" not from CleverTap - will not process Notification Clicked event.");
            d0VarM.f(strD, sb.toString());
            return;
        }
        String string = null;
        try {
            string = bundle.getString("wzrk_acct_id");
        } catch (Throwable unused) {
        }
        if (!((string == null && this.f2437e.s()) || this.f2437e.d().equals(string))) {
            this.f2437e.m().f(this.f2437e.d(), "Push notification not targeted at this instance, not processing Notification Clicked Event");
            return;
        }
        if (bundle.containsKey("wzrk_inapp")) {
            com.clevertap.android.sdk.task.a.a(this.f2437e).c().d("testInappNotification", new b(bundle));
            return;
        }
        if (bundle.containsKey("wzrk_inbox")) {
            com.clevertap.android.sdk.task.a.a(this.f2437e).c().d("testInboxNotification", new c(bundle));
            return;
        }
        if (bundle.containsKey("wzrk_adunit")) {
            C(bundle);
            return;
        }
        if (!bundle.containsKey("wzrk_id") || bundle.getString("wzrk_id") == null) {
            this.f2437e.m().f(this.f2437e.d(), "Push notification ID Tag is null, not processing Notification Clicked event for:  " + bundle.toString());
            return;
        }
        if (y(bundle, this.m, 5000)) {
            this.f2437e.m().f(this.f2437e.d(), "Already processed Notification Clicked event for " + bundle.toString() + ", dropping duplicate.");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            for (String str : bundle.keySet()) {
                if (str.startsWith("wzrk_")) {
                    jSONObject2.put(str, bundle.get(str));
                }
            }
            jSONObject.put("evtName", "Notification Clicked");
            jSONObject.put("evtData", jSONObject2);
            this.c.f(this.f, jSONObject, 4);
            this.h.c0(com.clevertap.android.sdk.p0.a.e(bundle));
        } catch (Throwable unused2) {
        }
        if (this.d.k() != null) {
            this.d.k().onNotificationClickedPayloadReceived(j0.c(bundle));
        } else {
            d0.a("CTPushNotificationListener is not set");
        }
    }

    public void P(Bundle bundle) {
        if (bundle == null || bundle.isEmpty() || bundle.get("wzrk_pn") == null) {
            d0 d0VarM = this.f2437e.m();
            String strD = this.f2437e.d();
            StringBuilder sb = new StringBuilder();
            sb.append("Push notification: ");
            sb.append(bundle == null ? "NULL" : bundle.toString());
            sb.append(" not from CleverTap - will not process Notification Viewed event.");
            d0VarM.f(strD, sb.toString());
            return;
        }
        if (!bundle.containsKey("wzrk_id") || bundle.getString("wzrk_id") == null) {
            this.f2437e.m().f(this.f2437e.d(), "Push notification ID Tag is null, not processing Notification Viewed event for:  " + bundle.toString());
            return;
        }
        if (y(bundle, this.o, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL)) {
            this.f2437e.m().f(this.f2437e.d(), "Already processed Notification Viewed event for " + bundle.toString() + ", dropping duplicate.");
            return;
        }
        this.f2437e.m().e("Recording Notification Viewed event for notification:  " + bundle.toString());
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectE = com.clevertap.android.sdk.p0.a.e(bundle);
            jSONObject.put("evtName", "Notification Viewed");
            jSONObject.put("evtData", jSONObjectE);
        } catch (Throwable unused) {
        }
        this.c.f(this.f, jSONObject, 6);
    }

    public void Q(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        com.clevertap.android.sdk.task.a.a(this.f2437e).c().d("profilePush", new d(map));
    }

    void R(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (jSONObject != null && jSONObject.length() > 0) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    try {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject.getString(next));
                    } catch (ClassCastException unused) {
                    }
                }
            }
            this.c.f(this.f, jSONObject2, 1);
        } catch (Throwable unused2) {
        }
    }

    public void S(String str, ArrayList<String> arrayList) {
        com.clevertap.android.sdk.task.a.a(this.f2437e).c().d("removeMultiValuesForKey", new e(arrayList, str));
    }

    public void T(String str) {
        com.clevertap.android.sdk.task.a.a(this.f2437e).c().d("removeValueForKey", new f(str));
    }

    public void U(JSONObject jSONObject) {
        this.c.f(this.f, jSONObject, 5);
    }

    public void V(JSONObject jSONObject) {
        this.c.f(this.f, jSONObject, 2);
    }

    void W(String str, ArrayList<String> arrayList) {
        com.clevertap.android.sdk.task.a.a(this.f2437e).c().d("setMultiValuesForKey", new g(arrayList, str));
    }

    @Override // com.clevertap.android.sdk.c
    public void a() {
        if (this.f2437e.o()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("t", 1);
            jSONObject.put("evtName", "wzrk_fetch");
            jSONObject.put("evtData", jSONObject2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        b(jSONObject);
    }

    @Override // com.clevertap.android.sdk.c
    public void b(JSONObject jSONObject) {
        this.c.f(this.f, jSONObject, 7);
    }

    void f(String str) {
        com.clevertap.android.sdk.validation.b bVarB = com.clevertap.android.sdk.validation.c.b(512, 1, str);
        this.k.b(bVarB);
        this.f2437e.m().f(this.f2437e.d(), bVarB.b());
    }

    public void x(String str, ArrayList<String> arrayList) {
        com.clevertap.android.sdk.task.a.a(this.f2437e).c().d("addMultiValuesForKey", new a(str, arrayList));
    }

    public void z(String str, Number number) {
        e(number, str, "$decr");
    }
}
