package com.reactnativepagerview;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ViewPagerViewHolder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends RecyclerView.d0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final a f5161u = new a(null);

    /* JADX INFO: compiled from: ViewPagerViewHolder.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final h a(ViewGroup viewGroup) {
            l.e(viewGroup, "parent");
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            frameLayout.setSaveEnabled(false);
            return new h(frameLayout, null);
        }
    }

    private h(FrameLayout frameLayout) {
        super(frameLayout);
    }

    public /* synthetic */ h(FrameLayout frameLayout, kotlin.u.d.g gVar) {
        this(frameLayout);
    }

    public final FrameLayout M() {
        return (FrameLayout) this.a;
    }
}
