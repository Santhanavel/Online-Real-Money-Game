package com.clevertap.android.sdk.inbox;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.viewpager.widget.ViewPager;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.R$drawable;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.d0;
import com.google.android.material.tabs.TabLayout;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class CTInboxActivity extends FragmentActivity implements h.b {
    public static int g;
    l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.clevertap.android.sdk.i f2539b;
    TabLayout c;
    ViewPager d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.clevertap.android.sdk.n f2540e;
    private WeakReference<c> f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CTInboxActivity.this.finish();
        }
    }

    class b implements TabLayout.d {
        b() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.g gVar) {
            h hVar = (h) CTInboxActivity.this.a.t(gVar.f());
            if (hVar.j() != null) {
                hVar.j().f();
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.g gVar) {
            h hVar = (h) CTInboxActivity.this.a.t(gVar.f());
            if (hVar.j() != null) {
                hVar.j().e();
            }
        }
    }

    public interface c {
        void a(CTInboxActivity cTInboxActivity, i iVar, Bundle bundle);

        void b(CTInboxActivity cTInboxActivity, i iVar, Bundle bundle, HashMap<String, String> map);
    }

    private String j() {
        return this.f2540e.d() + ":CT_INBOX_LIST_VIEW_FRAGMENT";
    }

    @Override // com.clevertap.android.sdk.inbox.h.b
    public void b(Context context, i iVar, Bundle bundle) {
        i(bundle, iVar);
    }

    @Override // com.clevertap.android.sdk.inbox.h.b
    public void d(Context context, i iVar, Bundle bundle, HashMap<String, String> map) {
        h(bundle, iVar, map);
    }

    void h(Bundle bundle, i iVar, HashMap<String, String> map) {
        c cVarK = k();
        if (cVarK != null) {
            cVarK.b(this, iVar, bundle, map);
        }
    }

    void i(Bundle bundle, i iVar) {
        c cVarK = k();
        if (cVarK != null) {
            cVarK.a(this, iVar, bundle);
        }
    }

    c k() {
        c cVar;
        try {
            cVar = this.f.get();
        } catch (Throwable unused) {
            cVar = null;
        }
        if (cVar == null) {
            this.f2540e.m().s(this.f2540e.d(), "InboxActivityListener is null for notification inbox ");
        }
        return cVar;
    }

    void l(c cVar) {
        this.f = new WeakReference<>(cVar);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                throw new IllegalArgumentException();
            }
            this.f2539b = (com.clevertap.android.sdk.i) extras.getParcelable("styleConfig");
            Bundle bundle2 = extras.getBundle("configBundle");
            if (bundle2 != null) {
                this.f2540e = (com.clevertap.android.sdk.n) bundle2.getParcelable(PaymentConstants.Category.CONFIG);
            }
            CleverTapAPI cleverTapAPIS0 = CleverTapAPI.s0(getApplicationContext(), this.f2540e);
            if (cleverTapAPIS0 != null) {
                l(cleverTapAPIS0);
            }
            g = getResources().getConfiguration().orientation;
            setContentView(R$layout.inbox_activity);
            Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
            toolbar.setTitle(this.f2539b.e());
            toolbar.setTitleTextColor(Color.parseColor(this.f2539b.f()));
            toolbar.setBackgroundColor(Color.parseColor(this.f2539b.d()));
            Drawable drawableE = androidx.core.content.f.f.e(getResources(), R$drawable.ct_ic_arrow_back_white_24dp, null);
            if (drawableE != null) {
                drawableE.setColorFilter(Color.parseColor(this.f2539b.a()), PorterDuff.Mode.SRC_IN);
            }
            toolbar.setNavigationIcon(drawableE);
            toolbar.setNavigationOnClickListener(new a());
            LinearLayout linearLayout = (LinearLayout) findViewById(R$id.inbox_linear_layout);
            linearLayout.setBackgroundColor(Color.parseColor(this.f2539b.c()));
            this.c = (TabLayout) linearLayout.findViewById(R$id.tab_layout);
            this.d = (ViewPager) linearLayout.findViewById(R$id.view_pager);
            TextView textView = (TextView) findViewById(R$id.no_message_view);
            Bundle bundle3 = new Bundle();
            bundle3.putParcelable(PaymentConstants.Category.CONFIG, this.f2540e);
            bundle3.putParcelable("styleConfig", this.f2539b);
            int i = 0;
            if (!this.f2539b.n()) {
                this.d.setVisibility(8);
                this.c.setVisibility(8);
                ((FrameLayout) findViewById(R$id.list_view_fragment)).setVisibility(0);
                if (cleverTapAPIS0 != null && cleverTapAPIS0.b0() == 0) {
                    textView.setBackgroundColor(Color.parseColor(this.f2539b.c()));
                    textView.setVisibility(0);
                    textView.setText(this.f2539b.g());
                    textView.setTextColor(Color.parseColor(this.f2539b.h()));
                    return;
                }
                textView.setVisibility(8);
                for (Fragment fragment : getSupportFragmentManager().u0()) {
                    if (fragment.getTag() != null && !fragment.getTag().equalsIgnoreCase(j())) {
                        i = 1;
                    }
                }
                if (i == 0) {
                    Fragment hVar = new h();
                    hVar.setArguments(bundle3);
                    w wVarM = getSupportFragmentManager().m();
                    wVarM.c(R$id.list_view_fragment, hVar, j());
                    wVarM.h();
                    return;
                }
                return;
            }
            this.d.setVisibility(0);
            ArrayList<String> arrayListL = this.f2539b.l();
            this.a = new l(getSupportFragmentManager(), arrayListL.size() + 1);
            this.c.setVisibility(0);
            this.c.setTabGravity(0);
            this.c.setTabMode(1);
            this.c.setSelectedTabIndicatorColor(Color.parseColor(this.f2539b.j()));
            this.c.H(Color.parseColor(this.f2539b.m()), Color.parseColor(this.f2539b.i()));
            this.c.setBackgroundColor(Color.parseColor(this.f2539b.k()));
            Bundle bundle4 = (Bundle) bundle3.clone();
            bundle4.putInt("position", 0);
            h hVar2 = new h();
            hVar2.setArguments(bundle4);
            this.a.w(hVar2, this.f2539b.b(), 0);
            while (i < arrayListL.size()) {
                String str = arrayListL.get(i);
                i++;
                Bundle bundle5 = (Bundle) bundle3.clone();
                bundle5.putInt("position", i);
                bundle5.putString("filter", str);
                h hVar3 = new h();
                hVar3.setArguments(bundle5);
                this.a.w(hVar3, str, i);
                this.d.setOffscreenPageLimit(i);
            }
            this.d.setAdapter(this.a);
            this.a.j();
            this.d.c(new TabLayout.h(this.c));
            this.c.c(new b());
            this.c.setupWithViewPager(this.d);
        } catch (Throwable th) {
            d0.q("Cannot find a valid notification inbox bundle to show!", th);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        if (this.f2539b.n()) {
            for (Fragment fragment : getSupportFragmentManager().u0()) {
                if (fragment instanceof h) {
                    d0.n("Removing fragment - " + fragment.toString());
                    getSupportFragmentManager().u0().remove(fragment);
                }
            }
        }
        super.onDestroy();
    }
}
