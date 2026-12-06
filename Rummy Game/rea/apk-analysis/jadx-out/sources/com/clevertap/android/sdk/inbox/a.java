package com.clevertap.android.sdk.inbox;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.clevertap.android.sdk.R$drawable;
import com.clevertap.android.sdk.R$id;

/* JADX INFO: compiled from: CTCarouselImageViewHolder.java */
/* JADX INFO: loaded from: classes.dex */
class a extends e {
    private final ImageView J;
    private final TextView K;
    private final RelativeLayout L;
    private final CTCarouselViewPager M;
    private final LinearLayout N;

    /* JADX INFO: renamed from: com.clevertap.android.sdk.inbox.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CTCarouselImageViewHolder.java */
    class RunnableC0151a implements Runnable {
        final /* synthetic */ h a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f2541b;
        final /* synthetic */ int c;

        /* JADX INFO: renamed from: com.clevertap.android.sdk.inbox.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CTCarouselImageViewHolder.java */
        class RunnableC0152a implements Runnable {
            RunnableC0152a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0151a runnableC0151a;
                h hVar;
                if (a.this.J.getVisibility() == 0 && (hVar = (runnableC0151a = RunnableC0151a.this).f2541b) != null) {
                    hVar.f(null, runnableC0151a.c);
                }
                a.this.J.setVisibility(8);
            }
        }

        RunnableC0151a(h hVar, h hVar2, int i) {
            this.a = hVar;
            this.f2541b = hVar2;
            this.c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentActivity activity = this.a.getActivity();
            if (activity == null) {
                return;
            }
            activity.runOnUiThread(new RunnableC0152a());
        }
    }

    /* JADX INFO: compiled from: CTCarouselImageViewHolder.java */
    class b implements ViewPager.j {
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImageView[] f2542b;
        private final i c;

        b(a aVar, Context context, a aVar2, ImageView[] imageViewArr, i iVar) {
            this.a = context;
            this.f2542b = imageViewArr;
            this.c = iVar;
            imageViewArr[0].setImageDrawable(androidx.core.content.f.f.e(context.getResources(), R$drawable.ct_selected_dot, null));
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void a(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void b(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void c(int i) {
            for (ImageView imageView : this.f2542b) {
                imageView.setImageDrawable(androidx.core.content.f.f.e(this.a.getResources(), R$drawable.ct_unselected_dot, null));
            }
            this.f2542b[i].setImageDrawable(androidx.core.content.f.f.e(this.a.getResources(), R$drawable.ct_selected_dot, null));
        }
    }

    a(View view) {
        super(view);
        this.M = (CTCarouselViewPager) view.findViewById(R$id.image_carousel_viewpager);
        this.N = (LinearLayout) view.findViewById(R$id.sliderDots);
        this.K = (TextView) view.findViewById(R$id.carousel_timestamp);
        this.J = (ImageView) view.findViewById(R$id.carousel_read_circle);
        this.L = (RelativeLayout) view.findViewById(R$id.body_linear_layout);
    }

    @Override // com.clevertap.android.sdk.inbox.e
    void P(i iVar, h hVar, int i) {
        super.P(iVar, hVar, i);
        h hVarS = S();
        Context applicationContext = hVar.getActivity().getApplicationContext();
        k kVar = iVar.e().get(0);
        this.K.setVisibility(0);
        if (iVar.k()) {
            this.J.setVisibility(8);
        } else {
            this.J.setVisibility(0);
        }
        this.K.setText(O(iVar.d()));
        this.K.setTextColor(Color.parseColor(kVar.q()));
        this.L.setBackgroundColor(Color.parseColor(iVar.a()));
        this.M.setAdapter(new c(applicationContext, hVar, iVar, (LinearLayout.LayoutParams) this.M.getLayoutParams(), i));
        int size = iVar.e().size();
        if (this.N.getChildCount() > 0) {
            this.N.removeAllViews();
        }
        ImageView[] imageViewArr = new ImageView[size];
        X(imageViewArr, size, applicationContext, this.N);
        imageViewArr[0].setImageDrawable(androidx.core.content.f.f.e(applicationContext.getResources(), R$drawable.ct_selected_dot, null));
        this.M.c(new b(this, hVar.getActivity().getApplicationContext(), this, imageViewArr, iVar));
        this.L.setOnClickListener(new f(i, iVar, (String) null, hVarS, this.M));
        new Handler().postDelayed(new RunnableC0151a(hVar, hVarS, i), 2000L);
    }
}
