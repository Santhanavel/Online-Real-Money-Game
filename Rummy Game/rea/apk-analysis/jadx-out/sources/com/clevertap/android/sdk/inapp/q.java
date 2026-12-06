package com.clevertap.android.sdk.inapp;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.customviews.CloseImageView;

/* JADX INFO: compiled from: CTInAppNativeHalfInterstitialImageFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends com.clevertap.android.sdk.inapp.b {
    private RelativeLayout h;

    /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialImageFragment.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ CloseImageView a;

        a(CloseImageView closeImageView) {
            this.a = closeImageView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) q.this.h.getLayoutParams();
            if (q.this.f2519e.R() && q.this.p()) {
                q qVar = q.this;
                qVar.q(qVar.h, layoutParams, this.a);
            } else if (q.this.p()) {
                q qVar2 = q.this;
                qVar2.r(qVar2.h, layoutParams, this.a);
            } else {
                q qVar3 = q.this;
                qVar3.q(qVar3.h, layoutParams, this.a);
            }
            q.this.h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialImageFragment.java */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ CloseImageView a;

        /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialImageFragment.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int measuredWidth = b.this.a.getMeasuredWidth() / 2;
                b bVar = b.this;
                bVar.a.setX(q.this.h.getRight() - measuredWidth);
                b bVar2 = b.this;
                bVar2.a.setY(q.this.h.getTop() - measuredWidth);
            }
        }

        /* JADX INFO: renamed from: com.clevertap.android.sdk.inapp.q$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialImageFragment.java */
        class RunnableC0150b implements Runnable {
            RunnableC0150b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int measuredWidth = b.this.a.getMeasuredWidth() / 2;
                b bVar = b.this;
                bVar.a.setX(q.this.h.getRight() - measuredWidth);
                b bVar2 = b.this;
                bVar2.a.setY(q.this.h.getTop() - measuredWidth);
            }
        }

        /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialImageFragment.java */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int measuredWidth = b.this.a.getMeasuredWidth() / 2;
                b bVar = b.this;
                bVar.a.setX(q.this.h.getRight() - measuredWidth);
                b bVar2 = b.this;
                bVar2.a.setY(q.this.h.getTop() - measuredWidth);
            }
        }

        b(CloseImageView closeImageView) {
            this.a = closeImageView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) q.this.h.getLayoutParams();
            if (q.this.f2519e.R() && q.this.p()) {
                layoutParams.width = (int) (q.this.h.getMeasuredHeight() * 1.3f);
                layoutParams.gravity = 17;
                q.this.h.setLayoutParams(layoutParams);
                new Handler().post(new c());
            } else if (q.this.p()) {
                layoutParams.setMargins(q.this.l(140), q.this.l(100), q.this.l(140), q.this.l(100));
                int measuredHeight = q.this.h.getMeasuredHeight() - q.this.l(130);
                layoutParams.height = measuredHeight;
                layoutParams.width = (int) (measuredHeight * 1.3f);
                layoutParams.gravity = 17;
                q.this.h.setLayoutParams(layoutParams);
                new Handler().post(new a());
            } else {
                layoutParams.width = (int) (q.this.h.getMeasuredHeight() * 1.3f);
                layoutParams.gravity = 1;
                q.this.h.setLayoutParams(layoutParams);
                new Handler().post(new RunnableC0150b());
            }
            q.this.h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialImageFragment.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.this.g(null);
            q.this.getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = (this.f2519e.R() && p()) ? layoutInflater.inflate(R$layout.tab_inapp_half_interstitial_image, viewGroup, false) : layoutInflater.inflate(R$layout.inapp_half_interstitial_image, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.inapp_half_interstitial_image_frame_layout);
        CloseImageView closeImageView = (CloseImageView) frameLayout.findViewById(199272);
        frameLayout.setBackground(new ColorDrawable(-1157627904));
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(R$id.half_interstitial_image_relative_layout);
        this.h = relativeLayout;
        relativeLayout.setBackgroundColor(Color.parseColor(this.f2519e.c()));
        ImageView imageView = (ImageView) this.h.findViewById(R$id.half_interstitial_image);
        int i = this.d;
        if (i == 1) {
            this.h.getViewTreeObserver().addOnGlobalLayoutListener(new a(closeImageView));
        } else if (i == 2) {
            this.h.getViewTreeObserver().addOnGlobalLayoutListener(new b(closeImageView));
        }
        if (this.f2519e.q(this.d) != null) {
            u uVar = this.f2519e;
            if (uVar.p(uVar.q(this.d)) != null) {
                u uVar2 = this.f2519e;
                imageView.setImageBitmap(uVar2.p(uVar2.q(this.d)));
                imageView.setTag(0);
                imageView.setOnClickListener(new com.clevertap.android.sdk.inapp.a.ViewOnClickListenerC0148a());
            }
        }
        closeImageView.setOnClickListener(new c());
        if (this.f2519e.L()) {
            closeImageView.setVisibility(0);
        } else {
            closeImageView.setVisibility(8);
        }
        return viewInflate;
    }
}
