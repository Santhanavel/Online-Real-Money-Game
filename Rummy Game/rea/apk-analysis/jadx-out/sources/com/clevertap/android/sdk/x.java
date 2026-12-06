package com.clevertap.android.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InAppFCManager.java */
/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2660b;
    private final Context c;
    private String d;
    private final SimpleDateFormat a = new SimpleDateFormat("ddMMyyyy", Locale.US);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<String> f2661e = new ArrayList<>();
    private final HashMap<String, Integer> f = new HashMap<>();
    private int g = 0;

    /* JADX INFO: compiled from: InAppFCManager.java */
    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            x xVar = x.this;
            xVar.s(xVar.d);
            return null;
        }
    }

    x(Context context, n nVar, String str) {
        this.f2660b = nVar;
        this.c = context;
        this.d = str;
        com.clevertap.android.sdk.task.a.a(nVar).c().d("initInAppFCManager", new a());
    }

    private String h() {
        return this.f2660b.d();
    }

    private d0 i() {
        return this.f2660b.m();
    }

    private int[] j(String str) {
        String string = g0.h(this.c, m("counts_per_inapp", this.d)).getString(str, null);
        if (string == null) {
            return new int[]{0, 0};
        }
        try {
            String[] strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            return strArrSplit.length != 2 ? new int[]{0, 0} : new int[]{Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1])};
        } catch (Throwable unused) {
            return new int[]{0, 0};
        }
    }

    private String k(com.clevertap.android.sdk.inapp.u uVar) {
        if (uVar.o() != null && !uVar.o().isEmpty()) {
            try {
                return uVar.o();
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private int l(String str, int i) {
        if (!this.f2660b.s()) {
            return g0.c(this.c, v(str), i);
        }
        int iC = g0.c(this.c, v(str), -1000);
        return iC != -1000 ? iC : g0.c(this.c, str, i);
    }

    private String m(String str, String str2) {
        return str + Constants.COLON_SEPARATOR + str2;
    }

    private String n(String str, String str2) {
        if (!this.f2660b.s()) {
            return g0.i(this.c, v(str), str2);
        }
        String strI = g0.i(this.c, v(str), str2);
        return strI != null ? strI : g0.i(this.c, str, str2);
    }

    private boolean o(com.clevertap.android.sdk.inapp.u uVar) {
        String strK = k(uVar);
        if (strK == null) {
            return false;
        }
        if (l(m("istc_inapp", this.d), 0) >= l(m("istmcd_inapp", this.d), 1)) {
            return true;
        }
        try {
            int iC = uVar.C();
            return iC != -1 && j(strK)[0] >= iC;
        } catch (Throwable unused) {
            return true;
        }
    }

    private boolean p(com.clevertap.android.sdk.inapp.u uVar) {
        String strK = k(uVar);
        if (strK == null || uVar.D() == -1) {
            return false;
        }
        try {
            return j(strK)[1] >= uVar.D();
        } catch (Exception unused) {
            return true;
        }
    }

    private boolean q(com.clevertap.android.sdk.inapp.u uVar) {
        String strK = k(uVar);
        if (strK == null) {
            return false;
        }
        if (this.f2661e.contains(strK)) {
            return true;
        }
        try {
            int iT = uVar.t() >= 0 ? uVar.t() : RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
            Integer num = this.f.get(strK);
            if (num == null || num.intValue() < iT) {
                return this.g >= l(m("imc", this.d), 1);
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    private void r(String str) {
        int[] iArrJ = j(str);
        iArrJ[0] = iArrJ[0] + 1;
        iArrJ[1] = iArrJ[1] + 1;
        SharedPreferences.Editor editorEdit = g0.h(this.c, m("counts_per_inapp", this.d)).edit();
        editorEdit.putString(str, iArrJ[0] + Constants.ACCEPT_TIME_SEPARATOR_SP + iArrJ[1]);
        g0.l(editorEdit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(String str) {
        i().s(this.f2660b.d() + ":async_deviceID", "InAppFCManager init() called");
        try {
            t(str);
            String str2 = this.a.format(new Date());
            if (str2.equals(n(m("ict_date", str), "20140428"))) {
                return;
            }
            g0.q(this.c, v(m("ict_date", str)), str2);
            g0.o(this.c, v(m("istc_inapp", str)), 0);
            SharedPreferences sharedPreferencesH = g0.h(this.c, m("counts_per_inapp", str));
            SharedPreferences.Editor editorEdit = sharedPreferencesH.edit();
            Map<String, ?> all = sharedPreferencesH.getAll();
            for (String str3 : all.keySet()) {
                Object obj = all.get(str3);
                if (obj instanceof String) {
                    String[] strArrSplit = ((String) obj).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length != 2) {
                        editorEdit.remove(str3);
                    } else {
                        try {
                            editorEdit.putString(str3, "0," + strArrSplit[1]);
                        } catch (Throwable th) {
                            i().t(h(), "Failed to reset todayCount for inapp " + str3, th);
                        }
                    }
                } else {
                    editorEdit.remove(str3);
                }
            }
            g0.l(editorEdit);
        } catch (Exception e2) {
            i().s(h(), "Failed to init inapp manager " + e2.getLocalizedMessage());
        }
    }

    private void t(String str) {
        if (n(v(m("ict_date", str)), null) != null || n("ict_date", null) == null) {
            return;
        }
        d0.n("Migrating InAppFC Prefs");
        g0.q(this.c, v(m("ict_date", str)), n("ict_date", "20140428"));
        g0.o(this.c, v(m("istc_inapp", str)), l(v("istc_inapp"), 0));
        SharedPreferences sharedPreferencesH = g0.h(this.c, "counts_per_inapp");
        SharedPreferences.Editor editorEdit = sharedPreferencesH.edit();
        SharedPreferences.Editor editorEdit2 = g0.h(this.c, m("counts_per_inapp", str)).edit();
        Map<String, ?> all = sharedPreferencesH.getAll();
        for (String str2 : all.keySet()) {
            Object obj = all.get(str2);
            if (!(obj instanceof String)) {
                editorEdit.remove(str2);
            } else if (((String) obj).split(Constants.ACCEPT_TIME_SEPARATOR_SP).length != 2) {
                editorEdit.remove(str2);
            } else {
                editorEdit2.putString(str2, obj.toString());
            }
        }
        g0.l(editorEdit2);
        editorEdit.clear().apply();
    }

    private String v(String str) {
        return str + Constants.COLON_SEPARATOR + h();
    }

    public void c(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put("imp", l(m("istc_inapp", this.d), 0));
            JSONArray jSONArray = new JSONArray();
            Map<String, ?> all = g0.h(context, m("counts_per_inapp", this.d)).getAll();
            for (String str : all.keySet()) {
                Object obj = all.get(str);
                if (obj instanceof String) {
                    String[] strArrSplit = ((String) obj).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 2) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(0, str);
                        jSONArray2.put(1, Integer.parseInt(strArrSplit[0]));
                        jSONArray2.put(2, Integer.parseInt(strArrSplit[1]));
                        jSONArray.put(jSONArray2);
                    }
                }
            }
            jSONObject.put("tlc", jSONArray);
        } catch (Throwable th) {
            d0.q("Failed to attach FC to header", th);
        }
    }

    public boolean d(com.clevertap.android.sdk.inapp.u uVar) {
        if (uVar == null) {
            return false;
        }
        try {
            if (k(uVar) == null || uVar.K()) {
                return true;
            }
            if (!q(uVar) && !p(uVar) && !o(uVar)) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public void e(String str) {
        this.f.clear();
        this.g = 0;
        this.f2661e.clear();
        this.d = str;
        s(str);
    }

    public void f(com.clevertap.android.sdk.inapp.u uVar) {
        String strO = uVar.o();
        if (strO != null) {
            this.f2661e.add(strO.toString());
        }
    }

    public void g(Context context, com.clevertap.android.sdk.inapp.u uVar) {
        String strK = k(uVar);
        if (strK == null) {
            return;
        }
        this.g++;
        Integer num = this.f.get(strK);
        if (num == null) {
            num = 1;
        }
        this.f.put(strK, Integer.valueOf(num.intValue() + 1));
        r(strK);
        g0.o(context, v(m("istc_inapp", this.d)), l(m("istc_inapp", this.d), 0) + 1);
    }

    public void u(Context context, JSONObject jSONObject) {
        try {
            if (jSONObject.has("inapp_stale")) {
                JSONArray jSONArray = jSONObject.getJSONArray("inapp_stale");
                SharedPreferences.Editor editorEdit = g0.h(context, m("counts_per_inapp", this.d)).edit();
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof Integer) {
                        editorEdit.remove("" + obj);
                        d0.a("Purged stale in-app - " + obj);
                    } else if (obj instanceof String) {
                        editorEdit.remove((String) obj);
                        d0.a("Purged stale in-app - " + obj);
                    }
                }
                g0.l(editorEdit);
            }
        } catch (Throwable th) {
            d0.q("Failed to purge out stale targets", th);
        }
    }

    public synchronized void w(Context context, int i, int i2) {
        g0.o(context, v(m("istmcd_inapp", this.d)), i);
        g0.o(context, v(m("imc", this.d)), i2);
    }
}
