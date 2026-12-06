package com.clevertap.android.sdk.inapp;

import android.os.Handler;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.clevertap.android.sdk.InAppNotificationActivity;
import com.clevertap.android.sdk.R$bool;
import com.clevertap.android.sdk.customviews.CloseImageView;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.j0;
import com.google.logging.type.LogSeverity;

/* JADX INFO: compiled from: CTInAppBaseFullFragment.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends com.clevertap.android.sdk.inapp.a {

    /* JADX INFO: compiled from: CTInAppBaseFullFragment.java */
    class a implements Runnable {
        final /* synthetic */ CloseImageView a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RelativeLayout f2520b;

        a(b bVar, CloseImageView closeImageView, RelativeLayout relativeLayout) {
            this.a = closeImageView;
            this.f2520b = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            int measuredWidth = this.a.getMeasuredWidth() / 2;
            this.a.setX(this.f2520b.getRight() - measuredWidth);
            this.a.setY(this.f2520b.getTop() - measuredWidth);
        }
    }

    @Override // com.clevertap.android.sdk.inapp.a
    void e() {
    }

    @Override // com.clevertap.android.sdk.inapp.a
    void j() {
        Object obj = this.c;
        if (obj instanceof InAppNotificationActivity) {
            n((y) obj);
        }
    }

    void o(RelativeLayout relativeLayout, CloseImageView closeImageView) {
        new Handler().post(new a(this, closeImageView, relativeLayout));
    }

    boolean p() {
        if (j0.s(getActivity())) {
            return false;
        }
        try {
            return getResources().getBoolean(R$bool.ctIsTablet);
        } catch (Exception e2) {
            d0.a("Failed to decide whether device is a smart phone or tablet!");
            e2.printStackTrace();
            return false;
        }
    }

    void q(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams, CloseImageView closeImageView) {
        layoutParams.height = (int) (relativeLayout.getMeasuredWidth() * 1.3f);
        relativeLayout.setLayoutParams(layoutParams);
        o(relativeLayout, closeImageView);
    }

    void r(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams, CloseImageView closeImageView) {
        layoutParams.setMargins(l(140), l(140), l(140), l(140));
        int measuredWidth = relativeLayout.getMeasuredWidth() - l(210);
        layoutParams.width = measuredWidth;
        layoutParams.height = (int) (measuredWidth * 1.3f);
        relativeLayout.setLayoutParams(layoutParams);
        o(relativeLayout, closeImageView);
    }

    void s(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams, CloseImageView closeImageView) {
        layoutParams.height = (int) (relativeLayout.getMeasuredWidth() * 1.78f);
        relativeLayout.setLayoutParams(layoutParams);
        o(relativeLayout, closeImageView);
    }

    void t(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams, FrameLayout frameLayout, CloseImageView closeImageView) {
        int measuredWidth = (int) ((relativeLayout.getMeasuredWidth() - l(LogSeverity.INFO_VALUE)) * 1.78f);
        int measuredHeight = frameLayout.getMeasuredHeight() - l(280);
        if (measuredWidth > measuredHeight) {
            layoutParams.height = measuredHeight;
            layoutParams.width = (int) (measuredHeight / 1.78f);
        } else {
            layoutParams.height = measuredWidth;
            layoutParams.width = relativeLayout.getMeasuredWidth() - l(LogSeverity.INFO_VALUE);
        }
        layoutParams.setMargins(l(140), l(140), l(140), l(140));
        relativeLayout.setLayoutParams(layoutParams);
        o(relativeLayout, closeImageView);
    }

    void u(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams, FrameLayout frameLayout, CloseImageView closeImageView) {
        int measuredWidth = (int) (relativeLayout.getMeasuredWidth() * 1.78f);
        int measuredHeight = frameLayout.getMeasuredHeight() - l(80);
        if (measuredWidth > measuredHeight) {
            layoutParams.height = measuredHeight;
            layoutParams.width = (int) (measuredHeight / 1.78f);
        } else {
            layoutParams.height = measuredWidth;
        }
        relativeLayout.setLayoutParams(layoutParams);
        o(relativeLayout, closeImageView);
    }

    void v(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams, CloseImageView closeImageView) {
        layoutParams.width = (int) (relativeLayout.getMeasuredHeight() * 1.78f);
        layoutParams.gravity = 1;
        relativeLayout.setLayoutParams(layoutParams);
        o(relativeLayout, closeImageView);
    }

    void w(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams, FrameLayout frameLayout, CloseImageView closeImageView) {
        int measuredHeight = (int) ((relativeLayout.getMeasuredHeight() - l(120)) * 1.78f);
        int measuredWidth = frameLayout.getMeasuredWidth() - l(280);
        if (measuredHeight > measuredWidth) {
            layoutParams.width = measuredWidth;
            layoutParams.height = (int) (measuredWidth / 1.78f);
        } else {
            layoutParams.width = measuredHeight;
            layoutParams.height = relativeLayout.getMeasuredHeight() - l(120);
        }
        layoutParams.setMargins(l(140), l(100), l(140), l(100));
        layoutParams.gravity = 17;
        relativeLayout.setLayoutParams(layoutParams);
        o(relativeLayout, closeImageView);
    }

    void x(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams, FrameLayout frameLayout, CloseImageView closeImageView) {
        int measuredHeight = (int) (relativeLayout.getMeasuredHeight() * 1.78f);
        int measuredWidth = frameLayout.getMeasuredWidth() - l(80);
        if (measuredHeight > measuredWidth) {
            layoutParams.width = measuredWidth;
            layoutParams.height = (int) (measuredWidth / 1.78f);
        } else {
            layoutParams.width = measuredHeight;
        }
        layoutParams.gravity = 17;
        relativeLayout.setLayoutParams(layoutParams);
        o(relativeLayout, closeImageView);
    }
}
