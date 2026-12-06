package com.clevertap.android.sdk.inbox;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.clevertap.android.sdk.R$id;
import com.clevertap.android.sdk.R$layout;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.j0;
import com.gameskraft.rummyculture.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: CTCarouselViewPagerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends androidx.viewpager.widget.a {
    private final ArrayList<String> c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f2546e;
    private LayoutInflater f;
    private final LinearLayout.LayoutParams g;
    private final WeakReference<h> h;
    private final int i;
    private View j;

    /* JADX INFO: compiled from: CTCarouselViewPagerAdapter.java */
    class a implements View.OnClickListener {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            h hVarV = c.this.v();
            if (hVarV != null) {
                hVarV.l(c.this.i, this.a);
            }
        }
    }

    c(Context context, h hVar, i iVar, LinearLayout.LayoutParams layoutParams, int i) {
        this.d = context;
        this.h = new WeakReference<>(hVar);
        this.c = iVar.b();
        this.g = layoutParams;
        this.f2546e = iVar;
        this.i = i;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int d() {
        return this.c.size();
    }

    @Override // androidx.viewpager.widget.a
    public Object h(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = (LayoutInflater) this.d.getSystemService("layout_inflater");
        this.f = layoutInflater;
        this.j = layoutInflater.inflate(R$layout.inbox_carousel_image_layout, viewGroup, false);
        try {
            if (this.f2546e.g().equalsIgnoreCase("l")) {
                u((ImageView) this.j.findViewById(R$id.imageView), this.j, i, viewGroup);
            } else if (this.f2546e.g().equalsIgnoreCase(BuildConfig.SERVICE_USED)) {
                u((ImageView) this.j.findViewById(R$id.squareImageView), this.j, i, viewGroup);
            }
        } catch (NoClassDefFoundError unused) {
            d0.a("CleverTap SDK requires Glide dependency. Please refer CleverTap Documentation for more info");
        }
        return this.j;
    }

    @Override // androidx.viewpager.widget.a
    public boolean i(View view, Object obj) {
        return view == obj;
    }

    void u(ImageView imageView, View view, int i, ViewGroup viewGroup) {
        imageView.setVisibility(0);
        try {
            com.bumptech.glide.c.C(imageView.getContext()).mo16load(this.c.get(i)).apply((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().placeholder(j0.q(this.d, "ct_image")).error(j0.q(this.d, "ct_image"))).into(imageView);
        } catch (NoSuchMethodError unused) {
            d0.a("CleverTap SDK requires Glide v4.9.0 or above. Please refer CleverTap Documentation for more info");
            com.bumptech.glide.c.C(imageView.getContext()).mo16load(this.c.get(i)).into(imageView);
        }
        viewGroup.addView(view, this.g);
        view.setOnClickListener(new a(i));
    }

    h v() {
        return this.h.get();
    }
}
