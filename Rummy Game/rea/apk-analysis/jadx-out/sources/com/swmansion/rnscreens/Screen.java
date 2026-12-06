package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: Screen.kt */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public final class Screen extends c {
    private ScreenFragment a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f<?> f5296b;
    private ActivityState c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private StackPresentation f5297e;
    private ReplaceAnimation f;
    private StackAnimation g;
    private Integer h;
    private String i;
    private Boolean j;
    private Boolean k;
    private Integer l;
    private Integer m;
    private Boolean n;
    private Boolean o;
    private boolean p;

    /* JADX INFO: compiled from: Screen.kt */
    public enum ActivityState {
        INACTIVE,
        TRANSITIONING_OR_BELOW_TOP,
        ON_TOP
    }

    /* JADX INFO: compiled from: Screen.kt */
    public enum ReplaceAnimation {
        PUSH,
        POP
    }

    /* JADX INFO: compiled from: Screen.kt */
    public enum StackAnimation {
        DEFAULT,
        NONE,
        FADE,
        SLIDE_FROM_BOTTOM,
        SLIDE_FROM_RIGHT,
        SLIDE_FROM_LEFT,
        FADE_FROM_BOTTOM
    }

    /* JADX INFO: compiled from: Screen.kt */
    public enum StackPresentation {
        PUSH,
        MODAL,
        TRANSPARENT_MODAL
    }

    /* JADX INFO: compiled from: Screen.kt */
    public enum WindowTraits {
        ORIENTATION,
        COLOR,
        STYLE,
        TRANSLUCENT,
        HIDDEN,
        ANIMATED,
        NAVIGATION_BAR_COLOR,
        NAVIGATION_BAR_HIDDEN
    }

    /* JADX INFO: compiled from: Screen.kt */
    public static final class a extends GuardedRunnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReactContext f5298b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ReactContext reactContext, int i, int i2, ReactContext reactContext2) {
            super(reactContext2);
            this.f5298b = reactContext;
            this.c = i;
            this.d = i2;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            UIManagerModule uIManagerModule = (UIManagerModule) this.f5298b.getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.updateNodeSize(Screen.this.getId(), this.c, this.d);
            }
        }
    }

    public Screen(ReactContext reactContext) {
        super(reactContext);
        this.f5297e = StackPresentation.PUSH;
        this.f = ReplaceAnimation.POP;
        this.g = StackAnimation.DEFAULT;
        this.p = true;
        setLayoutParams(new WindowManager.LayoutParams(2));
    }

    private final boolean b(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof WebView) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && b((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    private final void g(int i, int i2) {
        Context context = getContext();
        if (context == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        ReactContext reactContext = (ReactContext) context;
        reactContext.runOnNativeModulesQueueThread(new a(reactContext, i, i2, reactContext));
    }

    public final void a(int i) {
        b toolbar;
        setImportantForAccessibility(i);
        l headerConfig = getHeaderConfig();
        if (headerConfig == null || (toolbar = headerConfig.getToolbar()) == null) {
            return;
        }
        toolbar.setImportantForAccessibility(i);
    }

    public final Boolean c() {
        return this.n;
    }

    public final Boolean d() {
        return this.o;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        kotlin.u.d.l.e(sparseArray, "container");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        kotlin.u.d.l.e(sparseArray, "container");
    }

    public final Boolean e() {
        return this.j;
    }

    public final Boolean f() {
        return this.k;
    }

    public final ActivityState getActivityState() {
        return this.c;
    }

    public final f<?> getContainer() {
        return this.f5296b;
    }

    public final ScreenFragment getFragment() {
        return this.a;
    }

    public final l getHeaderConfig() {
        View childAt = getChildAt(0);
        if (childAt instanceof l) {
            return (l) childAt;
        }
        return null;
    }

    public final boolean getNativeBackButtonDismissalEnabled() {
        return this.p;
    }

    public final Integer getNavigationBarColor() {
        return this.m;
    }

    public final ReplaceAnimation getReplaceAnimation() {
        return this.f;
    }

    public final Integer getScreenOrientation() {
        return this.h;
    }

    public final StackAnimation getStackAnimation() {
        return this.g;
    }

    public final StackPresentation getStackPresentation() {
        return this.f5297e;
    }

    public final Integer getStatusBarColor() {
        return this.l;
    }

    public final String getStatusBarStyle() {
        return this.i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            g(i3 - i, i4 - i2);
        }
    }

    public final void setActivityState(ActivityState activityState) {
        kotlin.u.d.l.e(activityState, "activityState");
        if (activityState == this.c) {
            return;
        }
        this.c = activityState;
        f<?> fVar = this.f5296b;
        if (fVar != null) {
            fVar.j();
        }
    }

    public final void setContainer(f<?> fVar) {
        this.f5296b = fVar;
    }

    public final void setFragment(ScreenFragment screenFragment) {
        this.a = screenFragment;
    }

    public final void setGestureEnabled(boolean z) {
    }

    @Override // android.view.View
    public void setLayerType(int i, Paint paint) {
    }

    public final void setNativeBackButtonDismissalEnabled(boolean z) {
        this.p = z;
    }

    public final void setNavigationBarColor(Integer num) {
        if (num != null) {
            n.f5317e.b();
        }
        this.m = num;
        ScreenFragment screenFragment = this.a;
        if (screenFragment != null) {
            n.f5317e.l(this, screenFragment.x());
        }
    }

    public final void setNavigationBarHidden(Boolean bool) {
        if (bool != null) {
            n.f5317e.b();
        }
        this.n = bool;
        ScreenFragment screenFragment = this.a;
        if (screenFragment != null) {
            n.f5317e.m(this, screenFragment.x());
        }
    }

    public final void setReplaceAnimation(ReplaceAnimation replaceAnimation) {
        kotlin.u.d.l.e(replaceAnimation, "<set-?>");
        this.f = replaceAnimation;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    public final void setScreenOrientation(String str) {
        int i;
        if (str == null) {
            this.h = null;
            return;
        }
        n.f5317e.c();
        switch (str) {
            case "portrait_down":
                i = 9;
                break;
            case "all":
                i = 10;
                break;
            case "portrait":
                i = 7;
                break;
            case "landscape":
                i = 6;
                break;
            case "portrait_up":
                i = 1;
                break;
            case "landscape_left":
                i = 8;
                break;
            case "landscape_right":
                i = 0;
                break;
            default:
                i = -1;
                break;
        }
        this.h = i;
        ScreenFragment screenFragment = this.a;
        if (screenFragment != null) {
            n.f5317e.n(this, screenFragment.x());
        }
    }

    public final void setStackAnimation(StackAnimation stackAnimation) {
        kotlin.u.d.l.e(stackAnimation, "<set-?>");
        this.g = stackAnimation;
    }

    public final void setStackPresentation(StackPresentation stackPresentation) {
        kotlin.u.d.l.e(stackPresentation, "<set-?>");
        this.f5297e = stackPresentation;
    }

    public final void setStatusBarAnimated(Boolean bool) {
        this.o = bool;
    }

    public final void setStatusBarColor(Integer num) {
        if (num != null) {
            n.f5317e.d();
        }
        this.l = num;
        ScreenFragment screenFragment = this.a;
        if (screenFragment != null) {
            n.f5317e.j(this, screenFragment.x(), screenFragment.y());
        }
    }

    public final void setStatusBarHidden(Boolean bool) {
        if (bool != null) {
            n.f5317e.d();
        }
        this.j = bool;
        ScreenFragment screenFragment = this.a;
        if (screenFragment != null) {
            n.f5317e.k(this, screenFragment.x());
        }
    }

    public final void setStatusBarStyle(String str) {
        if (str != null) {
            n.f5317e.d();
        }
        this.i = str;
        ScreenFragment screenFragment = this.a;
        if (screenFragment != null) {
            n.f5317e.o(this, screenFragment.x(), screenFragment.y());
        }
    }

    public final void setStatusBarTranslucent(Boolean bool) {
        if (bool != null) {
            n.f5317e.d();
        }
        this.k = bool;
        ScreenFragment screenFragment = this.a;
        if (screenFragment != null) {
            n.f5317e.p(this, screenFragment.x(), screenFragment.y());
        }
    }

    public final void setTransitioning(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        boolean zB = b(this);
        if (!zB || getLayerType() == 2) {
            super.setLayerType((!z || zB) ? 0 : 2, null);
        }
    }
}
