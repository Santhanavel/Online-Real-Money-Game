package com.clevertap.android.sdk.inbox;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.viewpager.widget.ViewPager;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTInboxButtonClickListener.java */
/* JADX INFO: loaded from: classes.dex */
class f implements View.OnClickListener {
    private JSONObject a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2552b;
    private final h c;
    private final i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2553e;
    private ViewPager f;

    f(int i, i iVar, String str, JSONObject jSONObject, h hVar) {
        this.f2553e = i;
        this.d = iVar;
        this.f2552b = str;
        this.c = hVar;
        this.a = jSONObject;
    }

    private void a(Context context) {
        ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
        ClipData clipDataNewPlainText = ClipData.newPlainText(this.f2552b, this.d.e().get(0).f(this.a));
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
            Toast.makeText(context, "Text Copied to Clipboard", 0).show();
        }
    }

    private HashMap<String, String> b(i iVar) {
        if (iVar == null || iVar.e() == null || iVar.e().get(0) == null || !"kv".equalsIgnoreCase(iVar.e().get(0).k(this.a))) {
            return null;
        }
        return iVar.e().get(0).g(this.a);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewPager viewPager = this.f;
        if (viewPager != null) {
            h hVar = this.c;
            if (hVar != null) {
                hVar.l(this.f2553e, viewPager.getCurrentItem());
                return;
            }
            return;
        }
        if (this.f2552b == null || this.a == null) {
            h hVar2 = this.c;
            if (hVar2 != null) {
                hVar2.k(this.f2553e, null, null, null);
                return;
            }
            return;
        }
        if (this.c != null) {
            if (this.d.e().get(0).k(this.a).equalsIgnoreCase("copy") && this.c.getActivity() != null) {
                a(this.c.getActivity());
            }
            this.c.k(this.f2553e, this.f2552b, this.a, b(this.d));
        }
    }

    f(int i, i iVar, String str, h hVar, ViewPager viewPager) {
        this.f2553e = i;
        this.d = iVar;
        this.f2552b = str;
        this.c = hVar;
        this.f = viewPager;
    }
}
