package com.microsoft.codepush.react;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.o;
import com.facebook.react.uimanager.ViewManager;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CodePush.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements o {
    private static boolean i = false;
    private static boolean j = false;
    private static boolean k = false;
    private static String l = null;
    private static String m = "https://codepush.appcenter.ms/";
    private static String n;
    private static j o;
    private static a p;
    private boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5034b;
    private d c;
    private b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f5035e;
    private String f;
    private Context g;
    private final boolean h;

    public a(String str, Context context, boolean z) {
        this.g = context.getApplicationContext();
        this.c = new d(context.getFilesDir().getAbsolutePath());
        this.d = new b(this.g);
        this.f = str;
        this.h = z;
        this.f5035e = new k(this.g);
        if (l == null) {
            try {
                l = this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException e2) {
                throw new c("Unable to get package info for " + this.g.getPackageName(), e2);
            }
        }
        p = this;
        String strG = g("PublicKey");
        if (strG != null) {
            n = strG;
        }
        String strG2 = g("ServerUrl");
        if (strG2 != null) {
            m = strG2;
        }
        a(null);
        p();
    }

    private String g(String str) {
        String packageName = this.g.getPackageName();
        int identifier = this.g.getResources().getIdentifier("CodePush" + str, "string", packageName);
        if (identifier == 0) {
            return null;
        }
        String string = this.g.getString(identifier);
        if (!string.isEmpty()) {
            return string;
        }
        f.h("Specified " + str + " is empty");
        return null;
    }

    public static String i() {
        return j("index.android.bundle");
    }

    public static String j(String str) {
        a aVar = p;
        if (aVar != null) {
            return aVar.k(str);
        }
        throw new CodePushNotInitializedException("A CodePush instance has not been created yet. Have you added it to your app's list of ReactPackages?");
    }

    static com.facebook.react.k m() {
        j jVar = o;
        if (jVar == null) {
            return null;
        }
        return jVar.a();
    }

    private boolean o(JSONObject jSONObject) {
        return !l.equals(jSONObject.optString("appVersion", null));
    }

    private boolean s(com.facebook.react.k kVar) {
        com.facebook.react.devsupport.interfaces.d dVarZ;
        if (kVar != null && (dVarZ = kVar.z()) != null) {
            com.facebook.react.devsupport.a aVar = (com.facebook.react.devsupport.a) dVarZ.p();
            for (Method method : aVar.getClass().getMethods()) {
                if (method.getName().equals("isReloadOnJSChangeEnabled")) {
                    try {
                        return ((Boolean) method.invoke(aVar, new Object[0])).booleanValue();
                    } catch (Exception unused) {
                        return false;
                    }
                }
            }
        }
        return false;
    }

    private boolean t(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("binaryModifiedTime", null);
            Long lValueOf = strOptString != null ? Long.valueOf(Long.parseLong(strOptString)) : null;
            return lValueOf != null && lValueOf.longValue() == f() && (v() || l.equals(jSONObject.optString("appVersion", null)));
        } catch (NumberFormatException e2) {
            throw new c("Error in reading binary modified date from package metadata", e2);
        }
    }

    public static boolean v() {
        return k;
    }

    private void x() throws Throwable {
        this.f5035e.h(this.c.e());
        this.c.r();
        this.f5035e.g();
    }

    public void a(com.facebook.react.k kVar) {
        if (this.h && this.f5035e.e(null) && !s(kVar)) {
            File file = new File(this.g.getFilesDir(), "ReactNativeDevBundle.js");
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public void b() {
        this.c.a();
        this.f5035e.g();
        this.f5035e.f();
    }

    public boolean c() {
        return this.a;
    }

    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        CodePushNativeModule codePushNativeModule = new CodePushNativeModule(reactApplicationContext, this, this.c, this.d, this.f5035e);
        CodePushDialog codePushDialog = new CodePushDialog(reactApplicationContext);
        ArrayList arrayList = new ArrayList();
        arrayList.add(codePushNativeModule);
        arrayList.add(codePushDialog);
        return arrayList;
    }

    @Override // com.facebook.react.o
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return new ArrayList();
    }

    public String d() {
        return l;
    }

    public String e() {
        return this.f5034b;
    }

    long f() {
        try {
            return Long.parseLong(this.g.getResources().getString(this.g.getResources().getIdentifier("CODE_PUSH_APK_BUILD_TIME", "string", this.g.getPackageName())).replaceAll("\"", ""));
        } catch (Exception e2) {
            throw new c("Error in getting binary resources modified time", e2);
        }
    }

    public String h() {
        return this.f;
    }

    public String k(String str) {
        String strF;
        this.f5034b = str;
        String str2 = "assets://" + str;
        try {
            strF = this.c.f(this.f5034b);
        } catch (CodePushMalformedDataException e2) {
            f.h(e2.getMessage());
            b();
            strF = null;
        }
        if (strF == null) {
            f.j(str2);
            i = true;
            return str2;
        }
        JSONObject jSONObjectE = this.c.e();
        if (t(jSONObjectE)) {
            f.j(strF);
            i = false;
            return strF;
        }
        this.a = false;
        if (!this.h || o(jSONObjectE)) {
            b();
        }
        f.j(str2);
        i = true;
        return str2;
    }

    public String l() {
        return n;
    }

    public String n() {
        return m;
    }

    void p() {
        this.a = false;
        JSONObject jSONObjectC = this.f5035e.c();
        if (jSONObjectC != null) {
            JSONObject jSONObjectE = this.c.e();
            if (jSONObjectE == null || (!t(jSONObjectE) && o(jSONObjectE))) {
                f.h("Skipping initializeUpdateAfterRestart(), binary version is newer");
                return;
            }
            try {
                if (jSONObjectC.getBoolean("isLoading")) {
                    f.h("Update did not finish loading the last time, rolling back to a previous version.");
                    j = true;
                    x();
                } else {
                    this.a = true;
                    this.f5035e.i(jSONObjectC.getString("hash"), true);
                }
            } catch (JSONException e2) {
                throw new c("Unable to read pending update metadata stored in SharedPreferences", e2);
            }
        }
    }

    void q() {
        p = null;
    }

    boolean r() {
        return this.h;
    }

    boolean u() {
        return i;
    }

    boolean w() {
        return j;
    }

    public void y(boolean z) {
        j = z;
    }
}
