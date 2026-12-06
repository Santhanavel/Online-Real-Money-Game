package com.clevertap.android.sdk.inbox;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.clevertap.android.sdk.R$drawable;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.util.Util;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: CTInboxBaseMessageViewHolder.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends RecyclerView.d0 {
    RelativeLayout A;
    FrameLayout B;
    RelativeLayout C;
    RelativeLayout D;
    private k E;
    private i F;
    private ImageView G;
    private WeakReference<h> H;
    private boolean I;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Context f2550u;
    LinearLayout v;
    LinearLayout w;
    FrameLayout x;
    ImageView y;
    ImageView z;

    /* JADX INFO: compiled from: CTInboxBaseMessageViewHolder.java */
    class a implements View.OnClickListener {
        final /* synthetic */ SimpleExoPlayer a;

        a(SimpleExoPlayer simpleExoPlayer) {
            this.a = simpleExoPlayer;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SimpleExoPlayer simpleExoPlayer = this.a;
            float volume = simpleExoPlayer != null ? simpleExoPlayer.getVolume() : 0.0f;
            if (volume > 0.0f) {
                this.a.setVolume(0.0f);
                e.this.G.setImageDrawable(androidx.core.content.f.f.e(e.this.f2550u.getResources(), R$drawable.ct_volume_off, null));
            } else if (volume == 0.0f) {
                SimpleExoPlayer simpleExoPlayer2 = this.a;
                if (simpleExoPlayer2 != null) {
                    simpleExoPlayer2.setVolume(1.0f);
                }
                e.this.G.setImageDrawable(androidx.core.content.f.f.e(e.this.f2550u.getResources(), R$drawable.ct_volume_on, null));
            }
        }
    }

    e(View view) {
        super(view);
    }

    private FrameLayout R() {
        return this.x;
    }

    public boolean N(PlayerView playerView) {
        FrameLayout frameLayoutR;
        int measuredHeight;
        int iRound;
        if (!this.I || (frameLayoutR = R()) == null) {
            return false;
        }
        frameLayoutR.removeAllViews();
        frameLayoutR.setVisibility(8);
        Resources resources = this.f2550u.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (CTInboxActivity.g != 2) {
            measuredHeight = resources.getDisplayMetrics().widthPixels;
            iRound = this.F.g().equalsIgnoreCase("l") ? Math.round(measuredHeight * 0.5625f) : measuredHeight;
        } else if (this.F.g().equalsIgnoreCase("l")) {
            measuredHeight = Math.round(this.y.getMeasuredHeight() * 1.76f);
            iRound = this.y.getMeasuredHeight();
        } else {
            measuredHeight = this.z.getMeasuredHeight();
        }
        playerView.setLayoutParams(new FrameLayout.LayoutParams(measuredHeight, iRound));
        frameLayoutR.addView(playerView);
        frameLayoutR.setBackgroundColor(Color.parseColor(this.F.a()));
        FrameLayout frameLayout = this.B;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        SimpleExoPlayer player = playerView.getPlayer();
        float volume = player != null ? player.getVolume() : 0.0f;
        if (this.E.v()) {
            ImageView imageView = new ImageView(this.f2550u);
            this.G = imageView;
            imageView.setVisibility(8);
            if (volume > 0.0f) {
                this.G.setImageDrawable(androidx.core.content.f.f.e(this.f2550u.getResources(), R$drawable.ct_volume_on, null));
            } else {
                this.G.setImageDrawable(androidx.core.content.f.f.e(this.f2550u.getResources(), R$drawable.ct_volume_off, null));
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 30.0f, displayMetrics), (int) TypedValue.applyDimension(1, 30.0f, displayMetrics));
            layoutParams.setMargins(0, (int) TypedValue.applyDimension(1, 4.0f, displayMetrics), (int) TypedValue.applyDimension(1, 2.0f, displayMetrics), 0);
            layoutParams.gravity = 8388613;
            this.G.setLayoutParams(layoutParams);
            this.G.setOnClickListener(new a(player));
            frameLayoutR.addView(this.G);
        }
        playerView.requestFocus();
        playerView.setShowBuffering(0);
        DefaultBandwidthMeter defaultBandwidthMeterBuild = new DefaultBandwidthMeter.Builder(this.f2550u).build();
        Context context = this.f2550u;
        DefaultDataSourceFactory defaultDataSourceFactory = new DefaultDataSourceFactory(context, Util.getUserAgent(context, context.getPackageName()), defaultBandwidthMeterBuild);
        String strL = this.E.l();
        if (strL != null) {
            HlsMediaSource hlsMediaSourceCreateMediaSource = new HlsMediaSource.Factory(defaultDataSourceFactory).createMediaSource(Uri.parse(strL));
            if (player != null) {
                player.prepare(hlsMediaSourceCreateMediaSource);
                if (this.E.s()) {
                    playerView.showController();
                    player.setPlayWhenReady(false);
                    player.setVolume(1.0f);
                } else if (this.E.v()) {
                    player.setPlayWhenReady(true);
                    player.setVolume(volume);
                }
            }
        }
        return true;
    }

    String O(long j) {
        StringBuilder sb;
        String str;
        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - j;
        if (jCurrentTimeMillis < 60) {
            return "Just Now";
        }
        if (jCurrentTimeMillis > 60 && jCurrentTimeMillis < 3540) {
            return (jCurrentTimeMillis / 60) + " mins ago";
        }
        if (jCurrentTimeMillis <= 3540 || jCurrentTimeMillis >= 81420) {
            return (jCurrentTimeMillis <= 86400 || jCurrentTimeMillis >= 172800) ? new SimpleDateFormat("dd MMM").format(new Date(j * 1000)) : "Yesterday";
        }
        long j2 = jCurrentTimeMillis / 3600;
        if (j2 > 1) {
            sb = new StringBuilder();
            sb.append(j2);
            str = " hours ago";
        } else {
            sb = new StringBuilder();
            sb.append(j2);
            str = " hour ago";
        }
        sb.append(str);
        return sb.toString();
    }

    void P(i iVar, h hVar, int i) {
        this.f2550u = hVar.getContext();
        this.H = new WeakReference<>(hVar);
        this.F = iVar;
        k kVar = iVar.e().get(0);
        this.E = kVar;
        this.I = kVar.s() || this.E.v();
    }

    int Q() {
        return 0;
    }

    h S() {
        return this.H.get();
    }

    void T(Button button, Button button2, Button button3) {
        button3.setVisibility(8);
        button.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 3.0f));
        button2.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 3.0f));
        button3.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 0.0f));
    }

    void U(Button button, Button button2, Button button3) {
        button2.setVisibility(8);
        button3.setVisibility(8);
        button.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 6.0f));
        button2.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 0.0f));
        button3.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 0.0f));
    }

    public boolean V() {
        return this.I;
    }

    public void W() {
        FrameLayout frameLayout = this.B;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ImageView imageView = this.G;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        FrameLayout frameLayoutR = R();
        if (frameLayoutR != null) {
            frameLayoutR.removeAllViews();
        }
    }

    void X(ImageView[] imageViewArr, int i, Context context, LinearLayout linearLayout) {
        for (int i2 = 0; i2 < i; i2++) {
            imageViewArr[i2] = new ImageView(context);
            imageViewArr[i2].setVisibility(0);
            imageViewArr[i2].setImageDrawable(androidx.core.content.f.f.e(context.getResources(), R$drawable.ct_unselected_dot, null));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(8, 6, 4, 6);
            layoutParams.gravity = 17;
            if (linearLayout.getChildCount() < i) {
                linearLayout.addView(imageViewArr[i2], layoutParams);
            }
        }
    }

    public boolean Y() {
        return this.E.v();
    }
}
