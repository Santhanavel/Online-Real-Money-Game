package com.clevertap.android.sdk.inapp;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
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

/* JADX INFO: compiled from: CTInAppNativeInterstitialImageFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class t extends com.clevertap.android.sdk.inapp.b {
    private RelativeLayout h;

    /* JADX INFO: compiled from: CTInAppNativeInterstitialImageFragment.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ FrameLayout a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CloseImageView f2527b;

        a(FrameLayout frameLayout, CloseImageView closeImageView) {
            this.a = frameLayout;
            this.f2527b = closeImageView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t.this.h.getLayoutParams();
            if (t.this.f2519e.R() && t.this.p()) {
                t tVar = t.this;
                tVar.u(tVar.h, layoutParams, this.a, this.f2527b);
            } else if (t.this.p()) {
                t tVar2 = t.this;
                tVar2.t(tVar2.h, layoutParams, this.a, this.f2527b);
            } else {
                t tVar3 = t.this;
                tVar3.s(tVar3.h, layoutParams, this.f2527b);
            }
            t.this.h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeInterstitialImageFragment.java */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ FrameLayout a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CloseImageView f2528b;

        b(FrameLayout frameLayout, CloseImageView closeImageView) {
            this.a = frameLayout;
            this.f2528b = closeImageView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) t.this.h.getLayoutParams();
            if (t.this.f2519e.R() && t.this.p()) {
                t tVar = t.this;
                tVar.x(tVar.h, layoutParams, this.a, this.f2528b);
            } else if (t.this.p()) {
                t tVar2 = t.this;
                tVar2.w(tVar2.h, layoutParams, this.a, this.f2528b);
            } else {
                t tVar3 = t.this;
                tVar3.v(tVar3.h, layoutParams, this.f2528b);
            }
            t.this.h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeInterstitialImageFragment.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t.this.g(null);
            t.this.getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = (this.f2519e.R() && p()) ? layoutInflater.inflate(R$layout.tab_inapp_interstitial_image, viewGroup, false) : layoutInflater.inflate(R$layout.inapp_interstitial_image, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.inapp_interstitial_image_frame_layout);
        frameLayout.setBackground(new ColorDrawable(-1157627904));
        CloseImageView closeImageView = (CloseImageView) frameLayout.findViewById(199272);
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(R$id.interstitial_image_relative_layout);
        this.h = relativeLayout;
        relativeLayout.setBackgroundColor(Color.parseColor(this.f2519e.c()));
        ImageView imageView = (ImageView) this.h.findViewById(R$id.interstitial_image);
        int i = this.d;
        if (i == 1) {
            this.h.getViewTreeObserver().addOnGlobalLayoutListener(new a(frameLayout, closeImageView));
        } else if (i == 2) {
            this.h.getViewTreeObserver().addOnGlobalLayoutListener(new b(frameLayout, closeImageView));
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
