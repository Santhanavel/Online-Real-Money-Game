package com.clevertap.android.sdk.inapp;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.customviews.CloseImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: CTInAppNativeHalfInterstitialFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class p extends d {
    private RelativeLayout h;

    /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialFragment.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ CloseImageView a;

        a(CloseImageView closeImageView) {
            this.a = closeImageView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p.this.h.getLayoutParams();
            if (p.this.f2519e.R() && p.this.p()) {
                p pVar = p.this;
                pVar.q(pVar.h, layoutParams, this.a);
            } else if (p.this.p()) {
                p pVar2 = p.this;
                pVar2.r(pVar2.h, layoutParams, this.a);
            } else {
                p pVar3 = p.this;
                pVar3.q(pVar3.h, layoutParams, this.a);
            }
            p.this.h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialFragment.java */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ FrameLayout a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CloseImageView f2522b;

        /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialFragment.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int measuredWidth = b.this.f2522b.getMeasuredWidth() / 2;
                b bVar = b.this;
                bVar.f2522b.setX(p.this.h.getRight() - measuredWidth);
                b bVar2 = b.this;
                bVar2.f2522b.setY(p.this.h.getTop() - measuredWidth);
            }
        }

        /* JADX INFO: renamed from: com.clevertap.android.sdk.inapp.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialFragment.java */
        class RunnableC0149b implements Runnable {
            RunnableC0149b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int measuredWidth = b.this.f2522b.getMeasuredWidth() / 2;
                b bVar = b.this;
                bVar.f2522b.setX(p.this.h.getRight() - measuredWidth);
                b bVar2 = b.this;
                bVar2.f2522b.setY(p.this.h.getTop() - measuredWidth);
            }
        }

        /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialFragment.java */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int measuredWidth = b.this.f2522b.getMeasuredWidth() / 2;
                b bVar = b.this;
                bVar.f2522b.setX(p.this.h.getRight() - measuredWidth);
                b bVar2 = b.this;
                bVar2.f2522b.setY(p.this.h.getTop() - measuredWidth);
            }
        }

        b(FrameLayout frameLayout, CloseImageView closeImageView) {
            this.a = frameLayout;
            this.f2522b = closeImageView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RelativeLayout relativeLayout = (RelativeLayout) this.a.findViewById(R$id.half_interstitial_relative_layout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            if (p.this.f2519e.R() && p.this.p()) {
                layoutParams.width = (int) (relativeLayout.getMeasuredHeight() * 1.3f);
                layoutParams.gravity = 17;
                relativeLayout.setLayoutParams(layoutParams);
                new Handler().post(new c());
            } else if (p.this.p()) {
                layoutParams.setMargins(p.this.l(140), p.this.l(100), p.this.l(140), p.this.l(100));
                int measuredHeight = relativeLayout.getMeasuredHeight() - p.this.l(130);
                layoutParams.height = measuredHeight;
                layoutParams.width = (int) (measuredHeight * 1.3f);
                layoutParams.gravity = 17;
                relativeLayout.setLayoutParams(layoutParams);
                new Handler().post(new a());
            } else {
                layoutParams.width = (int) (relativeLayout.getMeasuredHeight() * 1.3f);
                layoutParams.gravity = 1;
                relativeLayout.setLayoutParams(layoutParams);
                new Handler().post(new RunnableC0149b());
            }
            p.this.h.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeHalfInterstitialFragment.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p.this.g(null);
            p.this.getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        View viewInflate = (this.f2519e.R() && p()) ? layoutInflater.inflate(R$layout.tab_inapp_half_interstitial, viewGroup, false) : layoutInflater.inflate(R$layout.inapp_half_interstitial, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.inapp_half_interstitial_frame_layout);
        CloseImageView closeImageView = (CloseImageView) frameLayout.findViewById(199272);
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(R$id.half_interstitial_relative_layout);
        this.h = relativeLayout;
        relativeLayout.setBackgroundColor(Color.parseColor(this.f2519e.c()));
        int i = this.d;
        if (i == 1) {
            this.h.getViewTreeObserver().addOnGlobalLayoutListener(new a(closeImageView));
        } else if (i == 2) {
            this.h.getViewTreeObserver().addOnGlobalLayoutListener(new b(frameLayout, closeImageView));
        }
        if (this.f2519e.q(this.d) != null) {
            u uVar = this.f2519e;
            if (uVar.p(uVar.q(this.d)) != null) {
                ImageView imageView = (ImageView) this.h.findViewById(R$id.backgroundImage);
                u uVar2 = this.f2519e;
                imageView.setImageBitmap(uVar2.p(uVar2.q(this.d)));
            }
        }
        LinearLayout linearLayout = (LinearLayout) this.h.findViewById(R$id.half_interstitial_linear_layout);
        Button button = (Button) linearLayout.findViewById(R$id.half_interstitial_button1);
        arrayList.add(button);
        Button button2 = (Button) linearLayout.findViewById(R$id.half_interstitial_button2);
        arrayList.add(button2);
        TextView textView = (TextView) this.h.findViewById(R$id.half_interstitial_title);
        textView.setText(this.f2519e.A());
        textView.setTextColor(Color.parseColor(this.f2519e.B()));
        TextView textView2 = (TextView) this.h.findViewById(R$id.half_interstitial_message);
        textView2.setText(this.f2519e.v());
        textView2.setTextColor(Color.parseColor(this.f2519e.w()));
        ArrayList<v> arrayListF = this.f2519e.f();
        if (arrayListF.size() == 1) {
            int i2 = this.d;
            if (i2 == 2) {
                button.setVisibility(8);
            } else if (i2 == 1) {
                button.setVisibility(4);
            }
            z(button2, arrayListF.get(0), 0);
        } else if (!arrayListF.isEmpty()) {
            for (int i3 = 0; i3 < arrayListF.size(); i3++) {
                if (i3 < 2) {
                    z((Button) arrayList.get(i3), arrayListF.get(i3), i3);
                }
            }
        }
        frameLayout.setBackground(new ColorDrawable(-1157627904));
        closeImageView.setOnClickListener(new c());
        if (this.f2519e.L()) {
            closeImageView.setVisibility(0);
        } else {
            closeImageView.setVisibility(8);
        }
        return viewInflate;
    }
}
