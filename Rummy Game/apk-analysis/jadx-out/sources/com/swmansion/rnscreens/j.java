package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.AppBarLayout;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: ScreenStackFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends ScreenFragment {
    private AppBarLayout i;
    private Toolbar j;
    private boolean k;
    private boolean l;
    private com.swmansion.rnscreens.a m;
    private kotlin.u.c.l<? super com.swmansion.rnscreens.a, kotlin.q> n;

    /* JADX INFO: compiled from: ScreenStackFragment.kt */
    private static final class a extends Animation {
        private final ScreenFragment a;

        public a(ScreenFragment screenFragment) {
            kotlin.u.d.l.e(screenFragment, "mFragment");
            this.a = screenFragment;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float f, Transformation transformation) {
            kotlin.u.d.l.e(transformation, "t");
            super.applyTransformation(f, transformation);
            ScreenFragment screenFragment = this.a;
            screenFragment.o(f, !screenFragment.isResumed());
        }
    }

    /* JADX INFO: compiled from: ScreenStackFragment.kt */
    private static final class b extends CoordinatorLayout {
        private final ScreenFragment A;
        private final Animation.AnimationListener z;

        /* JADX INFO: compiled from: ScreenStackFragment.kt */
        public static final class a implements Animation.AnimationListener {
            a() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                kotlin.u.d.l.e(animation, "animation");
                b.this.A.t();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                kotlin.u.d.l.e(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                kotlin.u.d.l.e(animation, "animation");
                b.this.A.u();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, ScreenFragment screenFragment) {
            super(context);
            kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
            kotlin.u.d.l.e(screenFragment, "mFragment");
            this.A = screenFragment;
            this.z = new a();
        }

        @Override // android.view.ViewGroup, android.view.View
        public void clearFocus() {
            if (getVisibility() != 4) {
                super.clearFocus();
            }
        }

        @Override // android.view.View
        public void startAnimation(Animation animation) {
            kotlin.u.d.l.e(animation, "animation");
            a aVar = new a(this.A);
            aVar.setDuration(animation.getDuration());
            if ((animation instanceof AnimationSet) && !this.A.isRemoving()) {
                ((AnimationSet) animation).addAnimation(aVar);
                animation.setAnimationListener(this.z);
                super.startAnimation(animation);
            } else {
                AnimationSet animationSet = new AnimationSet(true);
                animationSet.addAnimation(animation);
                animationSet.addAnimation(aVar);
                animationSet.setAnimationListener(this.z);
                super.startAnimation(animationSet);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"ValidFragment"})
    public j(Screen screen) {
        super(screen);
        kotlin.u.d.l.e(screen, "screenView");
    }

    private final void E() {
        View view = getView();
        ViewParent parent = view != null ? view.getParent() : null;
        if (parent instanceof h) {
            ((h) parent).z();
        }
    }

    private final boolean K() {
        l headerConfig = r().getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() : 0;
        if (headerConfig != null && configSubviewsCount > 0) {
            for (int i = 0; i < configSubviewsCount; i++) {
                if (headerConfig.d(i).getType() == ScreenStackHeaderSubview.Type.SEARCH_BAR) {
                    return true;
                }
            }
        }
        return false;
    }

    private final void L(Menu menu) {
        menu.clear();
        if (K()) {
            Context context = getContext();
            if (this.m == null && context != null) {
                com.swmansion.rnscreens.a aVar = new com.swmansion.rnscreens.a(context, this);
                this.m = aVar;
                kotlin.u.c.l<? super com.swmansion.rnscreens.a, kotlin.q> lVar = this.n;
                if (lVar != null) {
                    lVar.invoke(aVar);
                }
            }
            MenuItem menuItemAdd = menu.add("");
            menuItemAdd.setShowAsAction(2);
            kotlin.u.d.l.d(menuItemAdd, "item");
            menuItemAdd.setActionView(this.m);
        }
    }

    public final boolean B() {
        f<?> container = r().getContainer();
        if (!(container instanceof h)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container".toString());
        }
        if (!kotlin.u.d.l.a(((h) container).getRootScreen(), r())) {
            return true;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof j) {
            return ((j) parentFragment).B();
        }
        return false;
    }

    public final void C() {
        f<?> container = r().getContainer();
        if (!(container instanceof h)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container".toString());
        }
        ((h) container).v(this);
    }

    public final com.swmansion.rnscreens.a D() {
        return this.m;
    }

    public final void F() {
        Toolbar toolbar;
        AppBarLayout appBarLayout = this.i;
        if (appBarLayout != null && (toolbar = this.j) != null && toolbar.getParent() == appBarLayout) {
            appBarLayout.removeView(toolbar);
        }
        this.j = null;
    }

    public final void G(kotlin.u.c.l<? super com.swmansion.rnscreens.a, kotlin.q> lVar) {
        this.n = lVar;
    }

    public final void H(Toolbar toolbar) {
        kotlin.u.d.l.e(toolbar, "toolbar");
        AppBarLayout appBarLayout = this.i;
        if (appBarLayout != null) {
            appBarLayout.addView(toolbar);
        }
        AppBarLayout.d dVar = new AppBarLayout.d(-1, -2);
        dVar.d(0);
        toolbar.setLayoutParams(dVar);
        this.j = toolbar;
    }

    public final void I(boolean z) {
        if (this.k != z) {
            AppBarLayout appBarLayout = this.i;
            if (appBarLayout != null) {
                appBarLayout.setTargetElevation(z ? 0.0f : com.facebook.react.uimanager.o.c(4.0f));
            }
            this.k = z;
        }
    }

    public final void J(boolean z) {
        if (this.l != z) {
            ViewGroup.LayoutParams layoutParams = r().getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            }
            ((CoordinatorLayout.f) layoutParams).o(z ? null : new AppBarLayout.ScrollingViewBehavior());
            this.l = z;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        kotlin.u.d.l.e(menu, "menu");
        kotlin.u.d.l.e(menuInflater, "inflater");
        L(menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // com.swmansion.rnscreens.ScreenFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b bVar;
        AppBarLayout appBarLayout;
        AppBarLayout appBarLayout2;
        kotlin.u.d.l.e(layoutInflater, "inflater");
        Context context = getContext();
        if (context != null) {
            kotlin.u.d.l.d(context, "it");
            bVar = new b(context, this);
        } else {
            bVar = null;
        }
        CoordinatorLayout.f fVar = new CoordinatorLayout.f(-1, -1);
        fVar.o(this.l ? null : new AppBarLayout.ScrollingViewBehavior());
        r().setLayoutParams(fVar);
        if (bVar != null) {
            ScreenFragment.a aVar = ScreenFragment.h;
            Screen screenR = r();
            aVar.a(screenR);
            bVar.addView(screenR);
        }
        Context context2 = getContext();
        AppBarLayout appBarLayout3 = context2 != null ? new AppBarLayout(context2) : null;
        this.i = appBarLayout3;
        if (appBarLayout3 != null) {
            appBarLayout3.setBackgroundColor(0);
        }
        AppBarLayout appBarLayout4 = this.i;
        if (appBarLayout4 != null) {
            appBarLayout4.setLayoutParams(new AppBarLayout.d(-1, -2));
        }
        if (bVar != null) {
            bVar.addView(this.i);
        }
        if (this.k && (appBarLayout2 = this.i) != null) {
            appBarLayout2.setTargetElevation(0.0f);
        }
        Toolbar toolbar = this.j;
        if (toolbar != null && (appBarLayout = this.i) != null) {
            ScreenFragment.h.a(toolbar);
            appBarLayout.addView(toolbar);
        }
        setHasOptionsMenu(true);
        return bVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        kotlin.u.d.l.e(menu, "menu");
        L(menu);
        super.onPrepareOptionsMenu(menu);
    }

    @Override // com.swmansion.rnscreens.ScreenFragment
    public void s() {
        l headerConfig = r().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.f();
        }
    }

    @Override // com.swmansion.rnscreens.ScreenFragment
    public void t() {
        super.t();
        E();
    }

    public j() {
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }
}
