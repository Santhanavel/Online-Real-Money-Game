package com.clevertap.android.sdk.customviews;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.f.f;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.clevertap.android.sdk.R$drawable;
import com.clevertap.android.sdk.inbox.CTInboxActivity;
import com.clevertap.android.sdk.inbox.e;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.ui.PlayerView;

/* JADX INFO: compiled from: MediaPlayerRecyclerView.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends RecyclerView {
    SimpleExoPlayer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f2474b;
    private e c;
    private PlayerView d;

    /* JADX INFO: renamed from: com.clevertap.android.sdk.customviews.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaPlayerRecyclerView.java */
    class C0143a extends RecyclerView.t {
        C0143a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void a(RecyclerView recyclerView, int i) {
            super.a(recyclerView, i);
            if (i == 0) {
                a.this.g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i, int i2) {
            super.b(recyclerView, i, i2);
        }
    }

    /* JADX INFO: compiled from: MediaPlayerRecyclerView.java */
    class b implements RecyclerView.q {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void a(View view) {
            if (a.this.c == null || !a.this.c.a.equals(view)) {
                return;
            }
            a.this.j();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void b(View view) {
        }
    }

    /* JADX INFO: compiled from: MediaPlayerRecyclerView.java */
    class c implements Player.Listener {
        c() {
        }
    }

    public a(Context context) {
        super(context);
        d(context);
    }

    private e c() {
        e eVar;
        int iY1 = ((LinearLayoutManager) getLayoutManager()).Y1();
        int iA2 = ((LinearLayoutManager) getLayoutManager()).a2();
        e eVar2 = null;
        int i = 0;
        for (int i2 = iY1; i2 <= iA2; i2++) {
            View childAt = getChildAt(i2 - iY1);
            if (childAt != null && (eVar = (e) childAt.getTag()) != null && eVar.V()) {
                Rect rect = new Rect();
                int iHeight = eVar.a.getGlobalVisibleRect(rect) ? rect.height() : 0;
                if (iHeight > i) {
                    eVar2 = eVar;
                    i = iHeight;
                }
            }
        }
        return eVar2;
    }

    private void d(Context context) {
        this.f2474b = context.getApplicationContext();
        PlayerView playerView = new PlayerView(this.f2474b);
        this.d = playerView;
        playerView.setBackgroundColor(0);
        if (CTInboxActivity.g == 2) {
            this.d.setResizeMode(3);
        } else {
            this.d.setResizeMode(0);
        }
        this.d.setUseArtwork(true);
        this.d.setDefaultArtwork(f.e(context.getResources(), R$drawable.ct_audio, null));
        SimpleExoPlayer simpleExoPlayerBuild = new SimpleExoPlayer.Builder(context).setTrackSelector(new DefaultTrackSelector(this.f2474b, new AdaptiveTrackSelection.Factory())).build();
        this.a = simpleExoPlayerBuild;
        simpleExoPlayerBuild.setVolume(0.0f);
        this.d.setUseController(true);
        this.d.setControllerAutoShow(false);
        this.d.setPlayer(this.a);
        addOnScrollListener(new C0143a());
        addOnChildAttachStateChangeListener(new b());
        this.a.addListener(new c());
    }

    private void i() {
        ViewGroup viewGroup;
        int iIndexOfChild;
        PlayerView playerView = this.d;
        if (playerView == null || (viewGroup = (ViewGroup) playerView.getParent()) == null || (iIndexOfChild = viewGroup.indexOfChild(this.d)) < 0) {
            return;
        }
        viewGroup.removeViewAt(iIndexOfChild);
        SimpleExoPlayer simpleExoPlayer = this.a;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.stop();
        }
        e eVar = this.c;
        if (eVar != null) {
            eVar.W();
            this.c = null;
        }
    }

    public void e() {
        SimpleExoPlayer simpleExoPlayer = this.a;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setPlayWhenReady(false);
        }
    }

    public void f() {
        if (this.d == null) {
            d(this.f2474b);
            g();
        }
    }

    public void g() {
        if (this.d == null) {
            return;
        }
        e eVarC = c();
        if (eVarC == null) {
            j();
            i();
            return;
        }
        e eVar = this.c;
        if (eVar == null || !eVar.a.equals(eVarC.a)) {
            i();
            if (eVarC.N(this.d)) {
                this.c = eVarC;
                return;
            }
            return;
        }
        Rect rect = new Rect();
        int iHeight = this.c.a.getGlobalVisibleRect(rect) ? rect.height() : 0;
        if (this.a != null) {
            if (!(iHeight >= 400)) {
                this.a.setPlayWhenReady(false);
            } else if (this.c.Y()) {
                this.a.setPlayWhenReady(true);
            }
        }
    }

    public void h() {
        SimpleExoPlayer simpleExoPlayer = this.a;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.stop();
            this.a.release();
            this.a = null;
        }
        this.c = null;
        this.d = null;
    }

    public void j() {
        SimpleExoPlayer simpleExoPlayer = this.a;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.stop();
        }
        this.c = null;
    }
}
