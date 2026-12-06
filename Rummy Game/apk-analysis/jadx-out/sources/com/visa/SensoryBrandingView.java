package com.visa;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.GradientDrawable;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public class SensoryBrandingView extends RelativeLayout {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static int f5333t;
    private View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f5334b;
    private View c;
    private View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f5335e;
    private View f;
    private View g;
    private AppCompatImageView h;
    private AppCompatImageView i;
    private Trapezoid j;
    private Trapezoid k;
    private RelativeLayout l;
    private Context m;
    private AttributeSet n;
    private boolean o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;

    class a implements Animation.AnimationListener {
        final /* synthetic */ SensoryBrandingCompletionHandler a;

        a(SensoryBrandingCompletionHandler sensoryBrandingCompletionHandler) {
            this.a = sensoryBrandingCompletionHandler;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SensoryBrandingView.this.o = false;
            SensoryBrandingCompletionHandler sensoryBrandingCompletionHandler = this.a;
            if (sensoryBrandingCompletionHandler != null) {
                sensoryBrandingCompletionHandler.onComplete(null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class b implements Animation.AnimationListener {
        final /* synthetic */ View a;

        b(View view) {
            this.a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.a.setVisibility(4);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public SensoryBrandingView(Context context) {
        this(context, null);
    }

    public SensoryBrandingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SensoryBrandingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = false;
        this.p = getResources().getColor(R.color.visa_blue);
        this.q = false;
        this.r = true;
        this.s = true;
        this.m = context;
        this.n = attributeSet;
        a();
    }

    private void a() {
        e();
        g();
        h();
        i();
    }

    private void b(View view, boolean z) {
        int i;
        int i2;
        if (z) {
            i = 1;
            i2 = -2;
        } else {
            i = 0;
            i2 = 2;
        }
        AnimationSet animationSet = new AnimationSet(true);
        Animation animationA = com.visa.a.a(0.0f, 1.0f, 1.0f, 1.0f, 1, i, 1, 1.0f, 85L);
        Animation animationD = com.visa.a.d(1, 0.0f, 1, i2, 0, 0.0f, 0, 0.0f, 366L);
        animationD.setStartOffset(85L);
        animationSet.addAnimation(animationA);
        animationSet.addAnimation(animationD);
        animationSet.setStartOffset(75L);
        animationSet.setAnimationListener(new b(view));
        view.startAnimation(animationSet);
    }

    private void c(SensoryBrandingCompletionHandler sensoryBrandingCompletionHandler) {
        if (!com.visa.b.b(getContext(), this.p)) {
            if (sensoryBrandingCompletionHandler != null) {
                sensoryBrandingCompletionHandler.onComplete(new Error("Invalid background color selected, contrast levels are below 3:1 against #FFFFFF and #1A1F71"));
                return;
            }
            return;
        }
        this.o = true;
        l();
        i();
        f(sensoryBrandingCompletionHandler);
        o();
        j();
        r();
        if (isCheckMarkShown()) {
            s();
        }
        if (isHapticFeedbackEnabled()) {
            n();
        }
    }

    private void e() {
        LayoutInflater layoutInflater = (LayoutInflater) this.m.getSystemService("layout_inflater");
        if (layoutInflater != null) {
            layoutInflater.inflate(R.layout.sensory_branding, (ViewGroup) this, true);
        }
    }

    private void f(SensoryBrandingCompletionHandler sensoryBrandingCompletionHandler) {
        Animation animationA = com.visa.a.a(0.8764242f, 1.0f, 0.8764242f, 1.0f, 1, 0.5f, 1, 0.5f, 1880L);
        this.l.startAnimation(animationA);
        animationA.setAnimationListener(new a(sensoryBrandingCompletionHandler));
    }

    private void g() {
        this.f5334b = findViewById(R.id.top_flag_constrained);
        this.c = findViewById(R.id.top_flag_constrained_small);
        this.f5335e = findViewById(R.id.bottom_flag_constrained);
        this.f = findViewById(R.id.bottom_flag_constrained_small);
        this.a = findViewById(R.id.top_flag);
        this.d = findViewById(R.id.bottom_flag);
        this.h = (AppCompatImageView) findViewById(R.id.visa_logo);
        this.k = (Trapezoid) findViewById(R.id.right_overlay);
        this.j = (Trapezoid) findViewById(R.id.left_overlay);
        this.l = (RelativeLayout) findViewById(R.id.container);
        this.g = findViewById(R.id.hide_mask);
        this.i = (AppCompatImageView) findViewById(R.id.checkmark);
        this.k.b(68.0d);
        this.j.b(68.0d);
    }

    private int getConfirmationImgHeight() {
        return getConfirmationImgWidth();
    }

    private int getConfirmationImgWidth() {
        return getLogoHeight();
    }

    private int getFlagHeight() {
        return (int) (((double) getFlagWidth()) * 0.09d);
    }

    private int getFlagWidth() {
        return getLogoWidth();
    }

    private GradientDrawable getGradientForBottomConstrainedFlag() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{getBackdropColor(), getResources().getColor(android.R.color.transparent)});
        gradientDrawable.setCornerRadius(0.0f);
        return gradientDrawable;
    }

    private GradientDrawable getGradientForTopConstrainedFlag() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{getBackdropColor(), getResources().getColor(android.R.color.transparent)});
        gradientDrawable.setCornerRadius(0.0f);
        return gradientDrawable;
    }

    private int getHideMaskParamsHeight() {
        return getHideMaskParamsWidth();
    }

    private int getHideMaskParamsWidth() {
        int logoWidth = getLogoWidth();
        int logoHeight = getLogoHeight();
        return (int) Math.sqrt((logoWidth * logoWidth) + (logoHeight * logoHeight));
    }

    private int getLogoHeight() {
        return (int) (((double) getLogoWidth()) * 0.32d);
    }

    private int getLogoWidth() {
        return f5333t;
    }

    private int getOverlayHeight() {
        return getLogoWidth();
    }

    private int getOverlayWidth() {
        return getLogoWidth() / 2;
    }

    private int getScreenWidth() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    private void h() {
        if (this.n != null) {
            TypedArray typedArrayObtainStyledAttributes = this.m.getTheme().obtainStyledAttributes(this.n, R.styleable.SensoryBrandingView, 0, 0);
            try {
                this.r = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SensoryBrandingView_soundEnabled, false);
                int integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.SensoryBrandingView_backdropColor, getBackdropColor());
                this.p = integer;
                setBackgroundColor(integer);
                this.q = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SensoryBrandingView_constrainedFlags, false);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private void i() {
        int flagWidth = getFlagWidth();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.width = flagWidth;
        layoutParams.height = getFlagHeight();
        this.a.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.width = flagWidth;
        layoutParams2.height = getFlagHeight();
        this.d.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams3.height = getFlagHeight();
        this.c.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams4.height = getFlagHeight();
        this.f.setLayoutParams(layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.f5334b.getLayoutParams();
        layoutParams5.width = flagWidth;
        layoutParams5.height = getFlagHeight();
        this.f5334b.setLayoutParams(layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.f5335e.getLayoutParams();
        layoutParams6.width = flagWidth;
        layoutParams6.height = getFlagHeight();
        this.f5335e.setLayoutParams(layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams7.width = getLogoWidth();
        layoutParams7.height = getLogoHeight();
        layoutParams7.topMargin = getFlagHeight();
        layoutParams7.bottomMargin = getFlagHeight();
        this.h.setLayoutParams(layoutParams7);
        RelativeLayout.LayoutParams layoutParams8 = (RelativeLayout.LayoutParams) this.g.getLayoutParams();
        layoutParams8.width = getHideMaskParamsWidth();
        layoutParams8.height = getHideMaskParamsHeight();
        this.g.setLayoutParams(layoutParams8);
        RelativeLayout.LayoutParams layoutParams9 = (RelativeLayout.LayoutParams) this.k.getLayoutParams();
        layoutParams9.width = getOverlayWidth();
        layoutParams9.height = getOverlayHeight();
        this.k.setLayoutParams(layoutParams9);
        RelativeLayout.LayoutParams layoutParams10 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
        layoutParams10.width = getOverlayWidth();
        layoutParams10.height = getOverlayHeight();
        this.j.setLayoutParams(layoutParams10);
        this.i.getLayoutParams().width = getConfirmationImgWidth();
        this.i.getLayoutParams().height = getConfirmationImgHeight();
    }

    private void j() {
        k();
        p();
        q();
    }

    private void k() {
        if (this.q) {
            this.a.setVisibility(4);
            this.d.setVisibility(4);
            this.f5334b.setVisibility(0);
            this.f5335e.setVisibility(0);
            this.c.setVisibility(0);
            this.f.setVisibility(0);
            return;
        }
        this.a.setVisibility(0);
        this.d.setVisibility(0);
        this.f5334b.setVisibility(4);
        this.f5335e.setVisibility(4);
        this.c.setVisibility(4);
        this.f.setVisibility(4);
    }

    private void l() {
        AppCompatImageView appCompatImageView;
        int i;
        this.k.c(getBackdropColor());
        this.j.c(getBackdropColor());
        if (hasConstrainedFlags()) {
            this.f5334b.setBackgroundColor(this.p);
            this.f5335e.setBackgroundColor(this.p);
            this.c.setBackground(getGradientForTopConstrainedFlag());
            this.f.setBackground(getGradientForBottomConstrainedFlag());
        }
        int color = getResources().getColor(R.color.visa_blue);
        int color2 = getResources().getColor(R.color.white);
        int color3 = getResources().getColor(R.color.dark_blue);
        int i2 = this.p;
        if (i2 != color) {
            if (i2 == color2) {
                this.d.setBackgroundColor(getResources().getColor(R.color.visa_gold));
            } else if (com.visa.b.a(getContext(), this.p) == color3) {
                this.d.setBackgroundColor(color3);
            } else {
                this.d.setBackgroundColor(color2);
                this.a.setBackgroundColor(color2);
            }
            this.a.setBackgroundColor(color3);
            this.h.setImageResource(R.drawable.visa_logo_dark_blue);
            appCompatImageView = this.i;
            i = R.drawable.animated_check_mark_dark_blue;
            appCompatImageView.setImageResource(i);
        }
        this.d.setBackground(getResources().getDrawable(R.drawable.gradient_orange));
        this.a.setBackground(getResources().getDrawable(R.drawable.gradient_blue));
        this.h.setImageResource(R.drawable.visa_logo_white);
        appCompatImageView = this.i;
        i = R.drawable.animated_check_mark_white;
        appCompatImageView.setImageResource(i);
    }

    private void m() {
        this.l.clearAnimation();
        for (int i = 0; i < this.l.getChildCount(); i++) {
            this.l.getChildAt(i).clearAnimation();
        }
    }

    private void n() {
        Vibrator vibrator = (Vibrator) getContext().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(new long[]{0, 102, 48, 114, 179, 84, 60, 90}, -1);
        }
    }

    private void o() {
        this.h.setVisibility(0);
        this.j.setRotation(180.0f);
        this.k.startAnimation(com.visa.a.d(1, 0.0f, 1, 1.0f, 0, 0.0f, 0, 0.0f, 206L));
        this.j.startAnimation(com.visa.a.d(1, 0.0f, 1, -1.0f, 0, 0.0f, 0, 0.0f, 206L));
    }

    private void p() {
        b(this.a, true);
    }

    private void q() {
        b(this.d, false);
    }

    private void r() {
        this.g.setVisibility(0);
        this.g.setBackgroundColor(getBackdropColor());
        Animation animationB = com.visa.a.b(0.0f, 22.0f, 1, 0.5f, 1, 0.5f, 0L);
        Animation animationA = com.visa.a.a(0.0f, 1.0f, 1.0f, 1.0f, 1, 0.5f, 1, 0.5f, 245L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(animationA);
        animationSet.addAnimation(animationB);
        animationSet.setStartOffset(695L);
        this.g.startAnimation(animationSet);
    }

    private void s() {
        Animation animationC = com.visa.a.c(0.0f, 1.0f, 489L);
        animationC.setStartOffset(714L);
        Animation animationB = com.visa.a.b(80.0f, 0.0f, 1, 0.5f, 1, 0.5f, 395L);
        animationB.setStartOffset(808L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setStartOffset(1636L);
        alphaAnimation.setDuration(244L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(animationC);
        animationSet.addAnimation(animationB);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setFillAfter(false);
        ((Animatable) this.i.getDrawable()).start();
        this.i.startAnimation(animationSet);
    }

    @Override // android.view.View
    public ViewPropertyAnimator animate() {
        if (!this.o) {
            c(null);
        }
        return null;
    }

    public void animate(SensoryBrandingCompletionHandler sensoryBrandingCompletionHandler) {
        if (this.o) {
            sensoryBrandingCompletionHandler.onComplete(new Error("Previous animation still in progress, cannot start a new animation."));
        } else {
            c(sensoryBrandingCompletionHandler);
        }
    }

    public int getBackdropColor() {
        return this.p;
    }

    public boolean hasConstrainedFlags() {
        return this.q;
    }

    public boolean isCheckMarkShown() {
        return this.s;
    }

    public boolean isSoundEnabled() {
        return this.r;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            getChildAt(i5).layout(i, i2, i3, i4);
        }
        this.l.setTop(0);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        double screenWidth = getScreenWidth();
        int i3 = (int) ((this.q ? 0.2d : 0.35d) * screenWidth);
        int i4 = (int) (screenWidth * 0.4d);
        if (mode != 0 && size >= i3) {
            i3 = size;
            if (size > i4) {
                size = i4;
            }
        } else {
            size = i3;
        }
        int i5 = (int) (((double) size) * 0.75d);
        if (mode2 == Integer.MIN_VALUE ? size2 < i5 : !(mode2 == 1073741824 && size2 >= i5)) {
            size2 = i5;
        }
        f5333t = size;
        setMeasuredDimension(i3, size2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth() / getChildCount(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            getChildAt(i6).measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        }
    }

    public void setBackdropColor(int i) {
        this.p = i;
        setBackgroundColor(i);
        this.g.setBackgroundColor(this.p);
        this.h.setVisibility(4);
        this.j.c(this.p);
        this.k.c(this.p);
        if (hasConstrainedFlags()) {
            this.f5334b.setVisibility(4);
            this.f5335e.setVisibility(4);
            this.c.setVisibility(4);
            this.f.setVisibility(4);
        }
        if (this.o) {
            m();
        }
    }

    public void setCheckMarkShown(boolean z) {
        this.s = z;
        if (this.o) {
            m();
        }
    }

    public void setConstrainedFlags(boolean z) {
        this.q = z;
        if (this.o) {
            m();
        }
    }

    public void setSoundEnabled(boolean z) {
        this.r = z;
    }
}
