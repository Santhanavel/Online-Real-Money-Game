package com.clevertap.android.sdk.pushnotification;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import com.clevertap.android.sdk.j0;
import com.clevertap.android.sdk.n;
import org.json.JSONArray;

/* JADX INFO: compiled from: CoreNotificationRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements f {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2621b;
    private int c;

    @Override // com.clevertap.android.sdk.pushnotification.f
    public androidx.core.app.i.e a(Bundle bundle, Context context, androidx.core.app.i.e eVar, n nVar, int i) {
        androidx.core.app.i.h hVar;
        JSONArray jSONArray;
        String string = bundle.getString("ico");
        String string2 = bundle.getString("wzrk_bp");
        if (string2 == null || !string2.startsWith("http")) {
            androidx.core.app.i.c cVar = new androidx.core.app.i.c();
            cVar.h(this.a);
            hVar = cVar;
        } else {
            try {
                Bitmap bitmapO = j0.o(string2, false, context);
                if (bitmapO == null) {
                    throw new Exception("Failed to fetch big picture!");
                }
                if (bundle.containsKey("wzrk_nms")) {
                    String string3 = bundle.getString("wzrk_nms");
                    androidx.core.app.i.b bVar = new androidx.core.app.i.b();
                    bVar.k(string3);
                    bVar.i(bitmapO);
                    hVar = bVar;
                } else {
                    androidx.core.app.i.b bVar2 = new androidx.core.app.i.b();
                    bVar2.k(this.a);
                    bVar2.i(bitmapO);
                    hVar = bVar2;
                }
            } catch (Throwable th) {
                androidx.core.app.i.c cVar2 = new androidx.core.app.i.c();
                cVar2.h(this.a);
                nVar.m().t(nVar.d(), "Falling back to big text notification, couldn't fetch big picture", th);
                hVar = cVar2;
            }
        }
        if ((Build.VERSION.SDK_INT >= 26) && bundle.containsKey("wzrk_st")) {
            eVar.S(bundle.getString("wzrk_st"));
        }
        if (bundle.containsKey("wzrk_clr")) {
            eVar.n(Color.parseColor(bundle.getString("wzrk_clr")));
            eVar.o(true);
        }
        eVar.r(this.f2621b);
        eVar.q(this.a);
        eVar.p(g.b(bundle, context));
        eVar.i(true);
        eVar.R(hVar);
        eVar.N(this.c);
        eVar.C(j0.o(string, true, context));
        String string4 = bundle.getString("wzrk_acts");
        if (string4 != null) {
            try {
                jSONArray = new JSONArray(string4);
            } catch (Throwable th2) {
                nVar.m().f(nVar.d(), "error parsing notification actions: " + th2.getLocalizedMessage());
                jSONArray = null;
            }
        } else {
            jSONArray = null;
        }
        b(context, bundle, i, eVar, jSONArray);
        return eVar;
    }

    @Override // com.clevertap.android.sdk.pushnotification.f
    public /* synthetic */ androidx.core.app.i.e b(Context context, Bundle bundle, int i, androidx.core.app.i.e eVar, JSONArray jSONArray) {
        return e.a(this, context, bundle, i, eVar, jSONArray);
    }

    @Override // com.clevertap.android.sdk.pushnotification.f
    public void c(int i, Context context) {
        this.c = i;
    }

    @Override // com.clevertap.android.sdk.pushnotification.f
    public Object d(Bundle bundle) {
        return bundle.get("wzrk_ck");
    }

    @Override // com.clevertap.android.sdk.pushnotification.f
    public String e(Bundle bundle, Context context) {
        String string = bundle.getString("nt", "");
        if (string.isEmpty()) {
            string = context.getApplicationInfo().name;
        }
        this.f2621b = string;
        return string;
    }

    @Override // com.clevertap.android.sdk.pushnotification.f
    public String f() {
        return "ico";
    }

    @Override // com.clevertap.android.sdk.pushnotification.f
    public String g(Bundle bundle) {
        String string = bundle.getString("nm");
        this.a = string;
        return string;
    }
}
