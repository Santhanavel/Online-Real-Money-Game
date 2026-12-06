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

/* JADX INFO: compiled from: CTCarouselMessageViewHolder.java */
/* JADX INFO: loaded from: classes.dex */
class b extends e {
    private final RelativeLayout J;
    private final CTCarouselViewPager K;
    private final ImageView L;
    private ImageView M;
    private final LinearLayout N;
    private final TextView O;
    private final TextView P;
    private final TextView Q;

    /* JADX INFO: compiled from: CTCarouselMessageViewHolder.java */
    class a implements Runnable {
        final /* synthetic */ h a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i f2543b;
        final /* synthetic */ h c;
        final /* synthetic */ int d;

        /* JADX INFO: renamed from: com.clevertap.android.sdk.inbox.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CTCarouselMessageViewHolder.java */
        class RunnableC0153a implements Runnable {
            RunnableC0153a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar;
                h hVar;
                a aVar2;
                h hVar2;
                if (a.this.f2543b.i() == CTInboxMessageType.CarouselImageMessage) {
                    if (b.this.M.getVisibility() == 0 && (hVar2 = (aVar2 = a.this).c) != null) {
                        hVar2.f(null, aVar2.d);
                    }
                    b.this.M.setVisibility(8);
                    return;
                }
                if (b.this.L.getVisibility() == 0 && (hVar = (aVar = a.this).c) != null) {
                    hVar.f(null, aVar.d);
                }
                b.this.L.setVisibility(8);
            }
        }

        a(h hVar, i iVar, h hVar2, int i) {
            this.a = hVar;
            this.f2543b = iVar;
            this.c = hVar2;
            this.d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentActivity activity = this.a.getActivity();
            if (activity == null) {
                return;
            }
            activity.runOnUiThread(new RunnableC0153a());
        }
    }

    /* JADX INFO: renamed from: com.clevertap.android.sdk.inbox.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CTCarouselMessageViewHolder.java */
    class C0154b implements ViewPager.j {
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImageView[] f2545b;
        private final i c;
        private final b d;

        C0154b(b bVar, Context context, b bVar2, ImageView[] imageViewArr, i iVar) {
            this.a = context;
            this.d = bVar2;
            this.f2545b = imageViewArr;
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
            for (ImageView imageView : this.f2545b) {
                imageView.setImageDrawable(androidx.core.content.f.f.e(this.a.getResources(), R$drawable.ct_unselected_dot, null));
            }
            this.f2545b[i].setImageDrawable(androidx.core.content.f.f.e(this.a.getResources(), R$drawable.ct_selected_dot, null));
            this.d.O.setText(this.c.e().get(i).p());
            this.d.O.setTextColor(Color.parseColor(this.c.e().get(i).q()));
            this.d.P.setText(this.c.e().get(i).m());
            this.d.P.setTextColor(Color.parseColor(this.c.e().get(i).n()));
        }
    }

    b(View view) {
        super(view);
        this.K = (CTCarouselViewPager) view.findViewById(R$id.image_carousel_viewpager);
        this.N = (LinearLayout) view.findViewById(R$id.sliderDots);
        this.O = (TextView) view.findViewById(R$id.messageTitle);
        this.P = (TextView) view.findViewById(R$id.messageText);
        this.Q = (TextView) view.findViewById(R$id.timestamp);
        this.L = (ImageView) view.findViewById(R$id.read_circle);
        this.J = (RelativeLayout) view.findViewById(R$id.body_linear_layout);
    }

    @Override // com.clevertap.android.sdk.inbox.e
    void P(i iVar, h hVar, int i) {
        super.P(iVar, hVar, i);
        h hVarS = S();
        Context applicationContext = hVar.getActivity().getApplicationContext();
        k kVar = iVar.e().get(0);
        this.O.setVisibility(0);
        this.P.setVisibility(0);
        this.O.setText(kVar.p());
        this.O.setTextColor(Color.parseColor(kVar.q()));
        this.P.setText(kVar.m());
        this.P.setTextColor(Color.parseColor(kVar.n()));
        if (iVar.k()) {
            this.L.setVisibility(8);
        } else {
            this.L.setVisibility(0);
        }
        this.Q.setVisibility(0);
        this.Q.setText(O(iVar.d()));
        this.Q.setTextColor(Color.parseColor(kVar.q()));
        this.J.setBackgroundColor(Color.parseColor(iVar.a()));
        this.K.setAdapter(new c(applicationContext, hVar, iVar, (LinearLayout.LayoutParams) this.K.getLayoutParams(), i));
        int size = iVar.e().size();
        if (this.N.getChildCount() > 0) {
            this.N.removeAllViews();
        }
        ImageView[] imageViewArr = new ImageView[size];
        X(imageViewArr, size, applicationContext, this.N);
        imageViewArr[0].setImageDrawable(androidx.core.content.f.f.e(applicationContext.getResources(), R$drawable.ct_selected_dot, null));
        this.K.c(new C0154b(this, hVar.getActivity().getApplicationContext(), this, imageViewArr, iVar));
        this.J.setOnClickListener(new f(i, iVar, (String) null, hVarS, this.K));
        new Handler().postDelayed(new a(hVar, iVar, hVarS, i), 2000L);
    }
}
