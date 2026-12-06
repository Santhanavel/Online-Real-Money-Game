package com.clevertap.android.sdk.inapp;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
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
import com.clevertap.android.sdk.R$drawable;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.customviews.CloseImageView;
import com.clevertap.android.sdk.gif.GifImageView;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;

/* JADX INFO: compiled from: CTInAppNativeInterstitialFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends com.clevertap.android.sdk.inapp.d {
    private static long s;
    private boolean h = false;
    private Dialog i;
    private ImageView j;
    private GifImageView k;
    private SimpleExoPlayer l;
    private PlayerView m;
    private RelativeLayout n;
    private FrameLayout o;
    private ViewGroup.LayoutParams p;
    private ViewGroup.LayoutParams q;
    private ViewGroup.LayoutParams r;

    /* JADX INFO: compiled from: CTInAppNativeInterstitialFragment.java */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ FrameLayout a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CloseImageView f2525b;

        a(FrameLayout frameLayout, CloseImageView closeImageView) {
            this.a = frameLayout;
            this.f2525b = closeImageView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RelativeLayout relativeLayout = (RelativeLayout) this.a.findViewById(R$id.interstitial_relative_layout);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
            if (s.this.f2519e.R() && s.this.p()) {
                s sVar = s.this;
                sVar.u(sVar.n, layoutParams, this.a, this.f2525b);
            } else if (s.this.p()) {
                s sVar2 = s.this;
                sVar2.t(sVar2.n, layoutParams, this.a, this.f2525b);
            } else {
                s.this.s(relativeLayout, layoutParams, this.f2525b);
            }
            s.this.n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeInterstitialFragment.java */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ FrameLayout a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CloseImageView f2526b;

        b(FrameLayout frameLayout, CloseImageView closeImageView) {
            this.a = frameLayout;
            this.f2526b = closeImageView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s.this.n.getLayoutParams();
            if (s.this.f2519e.R() && s.this.p()) {
                s sVar = s.this;
                sVar.x(sVar.n, layoutParams, this.a, this.f2526b);
            } else if (s.this.p()) {
                s sVar2 = s.this;
                sVar2.w(sVar2.n, layoutParams, this.a, this.f2526b);
            } else {
                s sVar3 = s.this;
                sVar3.v(sVar3.n, layoutParams, this.f2526b);
            }
            s.this.n.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeInterstitialFragment.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            s.this.g(null);
            if (s.this.k != null) {
                s.this.k.i();
            }
            s.this.getActivity().finish();
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeInterstitialFragment.java */
    class d extends Dialog {
        d(Context context, int i) {
            super(context, i);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (s.this.h) {
                s.this.F();
            }
            super.onBackPressed();
        }
    }

    /* JADX INFO: compiled from: CTInAppNativeInterstitialFragment.java */
    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (s.this.h) {
                s.this.F();
            } else {
                s.this.I();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        ((ViewGroup) this.m.getParent()).removeView(this.m);
        this.m.setLayoutParams(this.q);
        ((FrameLayout) this.o.findViewById(R$id.video_frame)).addView(this.m);
        this.j.setLayoutParams(this.r);
        ((FrameLayout) this.o.findViewById(R$id.video_frame)).addView(this.j);
        this.o.setLayoutParams(this.p);
        ((RelativeLayout) this.n.findViewById(R$id.interstitial_relative_layout)).addView(this.o);
        this.h = false;
        this.i.dismiss();
        this.j.setImageDrawable(androidx.core.content.b.f(this.c, R$drawable.ct_ic_fullscreen_expand));
    }

    private void G() {
        this.j.setVisibility(8);
    }

    private void H() {
        this.i = new d(this.c, R.style.Theme.Black.NoTitleBar.Fullscreen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.r = this.j.getLayoutParams();
        this.q = this.m.getLayoutParams();
        this.p = this.o.getLayoutParams();
        ((ViewGroup) this.m.getParent()).removeView(this.m);
        ((ViewGroup) this.j.getParent()).removeView(this.j);
        ((ViewGroup) this.o.getParent()).removeView(this.o);
        this.i.addContentView(this.m, new ViewGroup.LayoutParams(-1, -1));
        this.h = true;
        this.i.show();
    }

    private void J() {
        this.m.requestFocus();
        this.m.setVisibility(0);
        this.m.setPlayer(this.l);
        this.l.setPlayWhenReady(true);
    }

    private void K() {
        FrameLayout frameLayout = (FrameLayout) this.n.findViewById(R$id.video_frame);
        this.o = frameLayout;
        frameLayout.setVisibility(0);
        this.m = new PlayerView(this.c);
        ImageView imageView = new ImageView(this.c);
        this.j = imageView;
        imageView.setImageDrawable(androidx.core.content.f.f.e(this.c.getResources(), R$drawable.ct_ic_fullscreen_expand, null));
        this.j.setOnClickListener(new e());
        if (this.f2519e.R() && p()) {
            this.m.setLayoutParams(new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 408.0f, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 229.0f, getResources().getDisplayMetrics())));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 30.0f, getResources().getDisplayMetrics()));
            layoutParams.gravity = 8388613;
            layoutParams.setMargins(0, (int) TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics()), 0);
            this.j.setLayoutParams(layoutParams);
        } else {
            this.m.setLayoutParams(new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 240.0f, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 134.0f, getResources().getDisplayMetrics())));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics()));
            layoutParams2.gravity = 8388613;
            layoutParams2.setMargins(0, (int) TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics()), (int) TypedValue.applyDimension(1, 2.0f, getResources().getDisplayMetrics()), 0);
            this.j.setLayoutParams(layoutParams2);
        }
        this.m.setShowBuffering(1);
        this.m.setUseArtwork(true);
        this.m.setControllerAutoShow(false);
        this.o.addView(this.m);
        this.o.addView(this.j);
        this.m.setDefaultArtwork(androidx.core.content.f.f.e(this.c.getResources(), R$drawable.ct_audio, null));
        TransferListener transferListenerBuild = new DefaultBandwidthMeter.Builder(this.c).build();
        this.l = new SimpleExoPlayer.Builder(this.c).setTrackSelector(new DefaultTrackSelector(this.c, new AdaptiveTrackSelection.Factory())).build();
        Context context = this.c;
        this.l.prepare(new HlsMediaSource.Factory(new DefaultDataSourceFactory(context, Util.getUserAgent(context, context.getApplicationContext().getPackageName()), transferListenerBuild)).createMediaSource(Uri.parse(this.f2519e.u().get(0).c())));
        this.l.setRepeatMode(1);
        this.l.seekTo(s);
    }

    @Override // com.clevertap.android.sdk.inapp.b, com.clevertap.android.sdk.inapp.a
    void e() {
        super.e();
        GifImageView gifImageView = this.k;
        if (gifImageView != null) {
            gifImageView.i();
        }
        SimpleExoPlayer simpleExoPlayer = this.l;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.stop();
            this.l.release();
            this.l = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList arrayList = new ArrayList();
        View viewInflate = (this.f2519e.R() && p()) ? layoutInflater.inflate(R$layout.tab_inapp_interstitial, viewGroup, false) : layoutInflater.inflate(R$layout.inapp_interstitial, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(R$id.inapp_interstitial_frame_layout);
        CloseImageView closeImageView = (CloseImageView) frameLayout.findViewById(199272);
        RelativeLayout relativeLayout = (RelativeLayout) frameLayout.findViewById(R$id.interstitial_relative_layout);
        this.n = relativeLayout;
        relativeLayout.setBackgroundColor(Color.parseColor(this.f2519e.c()));
        int i = this.d;
        if (i == 1) {
            this.n.getViewTreeObserver().addOnGlobalLayoutListener(new a(frameLayout, closeImageView));
        } else if (i == 2) {
            this.n.getViewTreeObserver().addOnGlobalLayoutListener(new b(frameLayout, closeImageView));
        }
        if (!this.f2519e.u().isEmpty()) {
            if (this.f2519e.u().get(0).h()) {
                u uVar = this.f2519e;
                if (uVar.p(uVar.u().get(0)) != null) {
                    ImageView imageView = (ImageView) this.n.findViewById(R$id.backgroundImage);
                    imageView.setVisibility(0);
                    u uVar2 = this.f2519e;
                    imageView.setImageBitmap(uVar2.p(uVar2.u().get(0)));
                }
            } else if (this.f2519e.u().get(0).g()) {
                u uVar3 = this.f2519e;
                if (uVar3.k(uVar3.u().get(0)) != null) {
                    GifImageView gifImageView = (GifImageView) this.n.findViewById(R$id.gifImage);
                    this.k = gifImageView;
                    gifImageView.setVisibility(0);
                    GifImageView gifImageView2 = this.k;
                    u uVar4 = this.f2519e;
                    gifImageView2.setBytes(uVar4.k(uVar4.u().get(0)));
                    this.k.k();
                }
            } else if (this.f2519e.u().get(0).i()) {
                H();
                K();
                J();
            } else if (this.f2519e.u().get(0).f()) {
                K();
                J();
                G();
            }
        }
        LinearLayout linearLayout = (LinearLayout) this.n.findViewById(R$id.interstitial_linear_layout);
        Button button = (Button) linearLayout.findViewById(R$id.interstitial_button1);
        arrayList.add(button);
        Button button2 = (Button) linearLayout.findViewById(R$id.interstitial_button2);
        arrayList.add(button2);
        TextView textView = (TextView) this.n.findViewById(R$id.interstitial_title);
        textView.setText(this.f2519e.A());
        textView.setTextColor(Color.parseColor(this.f2519e.B()));
        TextView textView2 = (TextView) this.n.findViewById(R$id.interstitial_message);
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

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        GifImageView gifImageView = this.k;
        if (gifImageView != null) {
            gifImageView.i();
        }
        if (this.h) {
            F();
        }
        SimpleExoPlayer simpleExoPlayer = this.l;
        if (simpleExoPlayer != null) {
            s = simpleExoPlayer.getCurrentPosition();
            this.l.stop();
            this.l.release();
            this.l = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f2519e.u().isEmpty() || this.l != null) {
            return;
        }
        if (this.f2519e.u().get(0).i() || this.f2519e.u().get(0).f()) {
            K();
            J();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        GifImageView gifImageView = this.k;
        if (gifImageView != null) {
            u uVar = this.f2519e;
            gifImageView.setBytes(uVar.k(uVar.u().get(0)));
            this.k.k();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        GifImageView gifImageView = this.k;
        if (gifImageView != null) {
            gifImageView.i();
        }
        SimpleExoPlayer simpleExoPlayer = this.l;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.stop();
            this.l.release();
        }
    }
}
