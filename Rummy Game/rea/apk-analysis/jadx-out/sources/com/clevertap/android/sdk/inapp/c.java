package com.clevertap.android.sdk.inapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.customviews.CloseImageView;
import com.clevertap.android.sdk.d0;
import java.net.URLDecoder;

/* JADX INFO: compiled from: CTInAppBaseFullHtmlFragment.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends com.clevertap.android.sdk.inapp.b {
    protected x h;

    /* JADX INFO: compiled from: CTInAppBaseFullHtmlFragment.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            c.this.g(null);
        }
    }

    /* JADX INFO: compiled from: CTInAppBaseFullHtmlFragment.java */
    private class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            String string;
            try {
                Bundle bundleA = com.clevertap.android.sdk.p0.e.a(str, false);
                if (bundleA.containsKey("wzrk_c2a") && (string = bundleA.getString("wzrk_c2a")) != null) {
                    String[] strArrSplit = string.split("__dl__");
                    if (strArrSplit.length == 2) {
                        bundleA.putString("wzrk_c2a", URLDecoder.decode(strArrSplit[0], "UTF-8"));
                        str = strArrSplit[1];
                    }
                }
                c.this.f(bundleA, null);
                d0.a("Executing call to action for in-app: " + str);
                c.this.i(str, bundleA);
            } catch (Throwable th) {
                d0.q("Error parsing the in-app notification action!", th);
            }
            return true;
        }
    }

    private void A(RelativeLayout.LayoutParams layoutParams) {
        char cY = this.f2519e.y();
        if (cY == 'b') {
            layoutParams.addRule(12);
        } else if (cY == 'c') {
            layoutParams.addRule(13);
        } else if (cY == 'l') {
            layoutParams.addRule(9);
        } else if (cY == 'r') {
            layoutParams.addRule(11);
        } else if (cY == 't') {
            layoutParams.addRule(10);
        }
        layoutParams.setMargins(0, 0, 0, 0);
    }

    private boolean B() {
        return this.f2519e.Q();
    }

    private boolean C() {
        return this.f2519e.I();
    }

    private void D() {
        this.h.a();
        if (!this.f2519e.i().isEmpty()) {
            String strI = this.f2519e.i();
            this.h.setWebViewClient(new WebViewClient());
            this.h.loadUrl(strI);
            return;
        }
        Point point = this.h.a;
        int i = point.y;
        int i2 = point.x;
        float f = getResources().getDisplayMetrics().density;
        String strReplaceFirst = this.f2519e.n().replaceFirst("<head>", "<head>" + ("<style>body{width:" + ((int) (i2 / f)) + "px; height: " + ((int) (i / f)) + "px; margin: 0; padding:0;}</style>"));
        d0.n("Density appears to be " + f);
        this.h.setInitialScale((int) (f * 100.0f));
        this.h.loadDataWithBaseURL(null, strReplaceFirst, "text/html", "utf-8", null);
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    private View y(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        try {
            View viewInflate = layoutInflater.inflate(R$layout.inapp_html_full, viewGroup, false);
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R$id.inapp_html_full_relative_layout);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            A(layoutParams);
            this.h = new x(this.c, this.f2519e.F(), this.f2519e.l(), this.f2519e.G(), this.f2519e.m());
            this.h.setWebViewClient(new b());
            if (this.f2519e.M()) {
                this.h.getSettings().setJavaScriptEnabled(true);
                this.h.getSettings().setJavaScriptCanOpenWindowsAutomatically(false);
                this.h.getSettings().setAllowContentAccess(false);
                this.h.getSettings().setAllowFileAccess(false);
                if (Build.VERSION.SDK_INT >= 16) {
                    this.h.getSettings().setAllowFileAccessFromFileURLs(false);
                }
                this.h.addJavascriptInterface(new com.clevertap.android.sdk.k(CleverTapAPI.s0(getActivity(), this.f2518b)), "CleverTap");
            }
            if (C()) {
                relativeLayout.setBackground(new ColorDrawable(-1157627904));
            } else {
                relativeLayout.setBackground(new ColorDrawable(0));
            }
            relativeLayout.addView(this.h, layoutParams);
            if (B()) {
                this.a = new CloseImageView(this.c);
                RelativeLayout.LayoutParams layoutParamsZ = z();
                this.a.setOnClickListener(new a());
                relativeLayout.addView(this.a, layoutParamsZ);
            }
            return viewInflate;
        } catch (Throwable th) {
            this.f2518b.m().t(this.f2518b.d(), "Fragment view not created", th);
            return null;
        }
    }

    @Override // com.clevertap.android.sdk.inapp.a, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        D();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return y(layoutInflater, viewGroup);
    }

    @Override // com.clevertap.android.sdk.inapp.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        D();
    }

    protected RelativeLayout.LayoutParams z() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(2, this.h.getId());
        layoutParams.addRule(1, this.h.getId());
        int i = -(l(40) / 2);
        layoutParams.setMargins(i, 0, 0, i);
        return layoutParams;
    }
}
