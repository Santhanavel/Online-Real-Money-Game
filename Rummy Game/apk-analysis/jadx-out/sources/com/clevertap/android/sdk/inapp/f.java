package com.clevertap.android.sdk.inapp;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.clevertap.android.sdk.d0;
import java.net.URLDecoder;

/* JADX INFO: compiled from: CTInAppBasePartialHtmlFragment.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends e implements View.OnTouchListener, View.OnLongClickListener {
    private final GestureDetector h = new GestureDetector(new b());
    private x i;

    /* JADX INFO: compiled from: CTInAppBasePartialHtmlFragment.java */
    private class b extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: compiled from: CTInAppBasePartialHtmlFragment.java */
        class a implements Animation.AnimationListener {
            a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                f.this.g(null);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        }

        private b() {
        }

        private boolean a(MotionEvent motionEvent, MotionEvent motionEvent2, boolean z) {
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.addAnimation(z ? new TranslateAnimation(0.0f, f.this.l(50), 0.0f, 0.0f) : new TranslateAnimation(0.0f, -f.this.l(50), 0.0f, 0.0f));
            animationSet.addAnimation(new AlphaAnimation(1.0f, 0.0f));
            animationSet.setDuration(300L);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setAnimationListener(new a());
            f.this.i.startAnimation(animationSet);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f3) {
            if (motionEvent.getX() - motionEvent2.getX() > 120.0f && Math.abs(f) > 200.0f) {
                return a(motionEvent, motionEvent2, false);
            }
            if (motionEvent2.getX() - motionEvent.getX() <= 120.0f || Math.abs(f) <= 200.0f) {
                return false;
            }
            return a(motionEvent, motionEvent2, true);
        }
    }

    /* JADX INFO: compiled from: CTInAppBasePartialHtmlFragment.java */
    private class c extends WebViewClient {
        c() {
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
                f.this.f(bundleA, null);
                d0.a("Executing call to action for in-app: " + str);
                f.this.i(str, bundleA);
            } catch (Throwable th) {
                d0.q("Error parsing the in-app notification action!", th);
            }
            return true;
        }
    }

    private View p(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        try {
            View viewR = r(layoutInflater, viewGroup);
            ViewGroup viewGroupQ = q(viewR);
            this.i = new x(this.c, this.f2519e.F(), this.f2519e.l(), this.f2519e.G(), this.f2519e.m());
            this.i.setWebViewClient(new c());
            this.i.setOnTouchListener(this);
            this.i.setOnLongClickListener(this);
            if (viewGroupQ != null) {
                viewGroupQ.addView(this.i);
            }
            return viewR;
        } catch (Throwable th) {
            this.f2518b.m().t(this.f2518b.d(), "Fragment view not created", th);
            return null;
        }
    }

    private void s() {
        this.i.a();
        Point point = this.i.a;
        int i = point.y;
        int i2 = point.x;
        float f = getResources().getDisplayMetrics().density;
        String strReplaceFirst = this.f2519e.n().replaceFirst("<head>", "<head>" + ("<style>body{width:" + ((int) (i2 / f)) + "px; height: " + ((int) (i / f)) + "px; margin: 0; padding:0;}</style>"));
        d0.n("Density appears to be " + f);
        this.i.setInitialScale((int) (f * 100.0f));
        this.i.loadDataWithBaseURL(null, strReplaceFirst, "text/html", "utf-8", null);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        s();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return p(layoutInflater, viewGroup);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return true;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.h.onTouchEvent(motionEvent) || motionEvent.getAction() == 2;
    }

    @Override // com.clevertap.android.sdk.inapp.a, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        s();
    }

    abstract ViewGroup q(View view);

    abstract View r(LayoutInflater layoutInflater, ViewGroup viewGroup);
}
