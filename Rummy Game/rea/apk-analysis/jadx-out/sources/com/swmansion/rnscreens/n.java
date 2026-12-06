package com.swmansion.rnscreens;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.h0;
import androidx.core.view.w;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: ScreenWindowTraits.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n {
    private static boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f5316b;
    private static boolean c;
    private static Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f5317e = new n();

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    public static final class a extends GuardedRunnable {
        final /* synthetic */ Activity a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Integer f5318b;
        final /* synthetic */ boolean c;

        /* JADX INFO: renamed from: com.swmansion.rnscreens.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScreenWindowTraits.kt */
        static final class C0309a implements ValueAnimator.AnimatorUpdateListener {
            C0309a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Window window = a.this.a.getWindow();
                kotlin.u.d.l.d(window, "activity.window");
                kotlin.u.d.l.d(valueAnimator, "animator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
                window.setStatusBarColor(((Integer) animatedValue).intValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Activity activity, Integer num, boolean z, ReactContext reactContext, ReactContext reactContext2) {
            super(reactContext2);
            this.a = activity;
            this.f5318b = num;
            this.c = z;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            this.a.getWindow().addFlags(RecyclerView.UNDEFINED_DURATION);
            Window window = this.a.getWindow();
            kotlin.u.d.l.d(window, "activity.window");
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(window.getStatusBarColor()), this.f5318b);
            valueAnimatorOfObject.addUpdateListener(new C0309a());
            if (this.c) {
                ValueAnimator duration = valueAnimatorOfObject.setDuration(300L);
                kotlin.u.d.l.d(duration, "colorAnimation.setDuration(300)");
                duration.setStartDelay(0L);
            } else {
                ValueAnimator duration2 = valueAnimatorOfObject.setDuration(0L);
                kotlin.u.d.l.d(duration2, "colorAnimation.setDuration(0)");
                duration2.setStartDelay(300L);
            }
            valueAnimatorOfObject.start();
        }
    }

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    static final class b implements Runnable {
        final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f5319b;

        b(boolean z, Activity activity) {
            this.a = z;
            this.f5319b = activity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a) {
                this.f5319b.getWindow().addFlags(1024);
                this.f5319b.getWindow().clearFlags(2048);
            } else {
                this.f5319b.getWindow().addFlags(2048);
                this.f5319b.getWindow().clearFlags(1024);
            }
        }
    }

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    static final class c implements Runnable {
        final /* synthetic */ Window a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5320b;

        c(Window window, int i) {
            this.a = window;
            this.f5320b = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Window window = this.a;
            kotlin.u.d.l.d(window, "window");
            new h0(window, window.getDecorView()).b(n.f5317e.i(this.f5320b));
        }
    }

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    static final class d implements Runnable {
        final /* synthetic */ Activity a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5321b;

        d(Activity activity, String str) {
            this.a = activity;
            this.f5321b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Window window = this.a.getWindow();
            kotlin.u.d.l.d(window, "activity.window");
            View decorView = window.getDecorView();
            kotlin.u.d.l.d(decorView, "activity.window.decorView");
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(kotlin.u.d.l.a("dark", this.f5321b) ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        }
    }

    /* JADX INFO: compiled from: ScreenWindowTraits.kt */
    public static final class e extends GuardedRunnable {
        final /* synthetic */ Activity a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5322b;

        /* JADX INFO: compiled from: ScreenWindowTraits.kt */
        static final class a implements View.OnApplyWindowInsetsListener {
            public static final a a = new a();

            a() {
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsets);
                kotlin.u.d.l.d(windowInsetsOnApplyWindowInsets, "defaultInsets");
                return windowInsetsOnApplyWindowInsets.replaceSystemWindowInsets(windowInsetsOnApplyWindowInsets.getSystemWindowInsetLeft(), 0, windowInsetsOnApplyWindowInsets.getSystemWindowInsetRight(), windowInsetsOnApplyWindowInsets.getSystemWindowInsetBottom());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Activity activity, boolean z, ReactContext reactContext, ReactContext reactContext2) {
            super(reactContext2);
            this.a = activity;
            this.f5322b = z;
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        @TargetApi(21)
        public void runGuarded() {
            Window window = this.a.getWindow();
            kotlin.u.d.l.d(window, "activity.window");
            View decorView = window.getDecorView();
            kotlin.u.d.l.d(decorView, "activity.window.decorView");
            if (this.f5322b) {
                decorView.setOnApplyWindowInsetsListener(a.a);
            } else {
                decorView.setOnApplyWindowInsetsListener(null);
            }
            w.m0(decorView);
        }
    }

    private n() {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004b A[ORIG_RETURN, RETURN] */
    private final boolean e(Screen screen, Screen.WindowTraits windowTraits) {
        switch (m.a[windowTraits.ordinal()]) {
            case 1:
                if (screen.getScreenOrientation() != null) {
                    return true;
                }
                return false;
            case 2:
                if (screen.getStatusBarColor() != null) {
                    return true;
                }
                return false;
            case 3:
                if (screen.getStatusBarStyle() != null) {
                    return true;
                }
                return false;
            case 4:
                if (screen.f() != null) {
                    return true;
                }
                return false;
            case 5:
                if (screen.e() != null) {
                    return true;
                }
                return false;
            case 6:
                if (screen.d() != null) {
                    return true;
                }
                return false;
            case 7:
                if (screen.getNavigationBarColor() != null) {
                    return true;
                }
                return false;
            case 8:
                if (screen.c() != null) {
                    return true;
                }
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final Screen f(Screen screen, Screen.WindowTraits windowTraits) {
        ScreenFragment fragment;
        if (screen == null || (fragment = screen.getFragment()) == null) {
            return null;
        }
        Iterator<f<?>> it = fragment.q().iterator();
        while (it.hasNext()) {
            Screen topScreen = it.next().getTopScreen();
            Screen screenF = f5317e.f(topScreen, windowTraits);
            if (screenF != null) {
                return screenF;
            }
            if (topScreen != null && f5317e.e(topScreen, windowTraits)) {
                return topScreen;
            }
        }
        return null;
    }

    private final Screen g(Screen screen, Screen.WindowTraits windowTraits) {
        for (ViewParent container = screen.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof Screen) {
                Screen screen2 = (Screen) container;
                if (e(screen2, windowTraits)) {
                    return screen2;
                }
            }
        }
        return null;
    }

    private final Screen h(Screen screen, Screen.WindowTraits windowTraits) {
        Screen screenF = f(screen, windowTraits);
        if (screenF != null) {
            return screenF;
        }
        return e(screen, windowTraits) ? screen : g(screen, windowTraits);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i(int i) {
        return ((double) 1) - ((((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d)) / ((double) 255)) < 0.5d;
    }

    public final void b() {
        c = true;
    }

    public final void c() {
        a = true;
    }

    public final void d() {
        f5316b = true;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    public final void j(Screen screen, Activity activity, ReactContext reactContext) {
        Integer statusBarColor;
        Boolean boolD;
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        if (activity == null || reactContext == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        if (d == null) {
            Window window = activity.getWindow();
            kotlin.u.d.l.d(window, "activity.window");
            d = Integer.valueOf(window.getStatusBarColor());
        }
        Screen screenH = h(screen, Screen.WindowTraits.COLOR);
        Screen screenH2 = h(screen, Screen.WindowTraits.ANIMATED);
        if (screenH == null || (statusBarColor = screenH.getStatusBarColor()) == null) {
            statusBarColor = d;
        }
        UiThreadUtil.runOnUiThread(new a(activity, statusBarColor, (screenH2 == null || (boolD = screenH2.d()) == null) ? false : boolD.booleanValue(), reactContext, reactContext));
    }

    public final void k(Screen screen, Activity activity) {
        Boolean boolE;
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        if (activity == null) {
            return;
        }
        Screen screenH = h(screen, Screen.WindowTraits.HIDDEN);
        UiThreadUtil.runOnUiThread(new b((screenH == null || (boolE = screenH.e()) == null) ? false : boolE.booleanValue(), activity));
    }

    public final void l(Screen screen, Activity activity) {
        int navigationBarColor;
        Integer navigationBarColor2;
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        Screen screenH = h(screen, Screen.WindowTraits.NAVIGATION_BAR_COLOR);
        if (screenH == null || (navigationBarColor2 = screenH.getNavigationBarColor()) == null) {
            kotlin.u.d.l.d(window, "window");
            navigationBarColor = window.getNavigationBarColor();
        } else {
            navigationBarColor = navigationBarColor2.intValue();
        }
        UiThreadUtil.runOnUiThread(new c(window, navigationBarColor));
        kotlin.u.d.l.d(window, "window");
        window.setNavigationBarColor(navigationBarColor);
    }

    public final void m(Screen screen, Activity activity) {
        Boolean boolC;
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        Screen screenH = h(screen, Screen.WindowTraits.NAVIGATION_BAR_HIDDEN);
        boolean zBooleanValue = (screenH == null || (boolC = screenH.c()) == null) ? false : boolC.booleanValue();
        f0.a(window, zBooleanValue);
        if (!zBooleanValue) {
            kotlin.u.d.l.d(window, "window");
            new h0(window, window.getDecorView()).d(g0.m.b());
        } else {
            kotlin.u.d.l.d(window, "window");
            h0 h0Var = new h0(window, window.getDecorView());
            h0Var.a(g0.m.b());
            h0Var.c(2);
        }
    }

    public final void n(Screen screen, Activity activity) {
        Integer screenOrientation;
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        if (activity == null) {
            return;
        }
        Screen screenH = h(screen, Screen.WindowTraits.ORIENTATION);
        activity.setRequestedOrientation((screenH == null || (screenOrientation = screenH.getScreenOrientation()) == null) ? -1 : screenOrientation.intValue());
    }

    public final void o(Screen screen, Activity activity, ReactContext reactContext) {
        String statusBarStyle;
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        if (activity == null || reactContext == null || Build.VERSION.SDK_INT < 23) {
            return;
        }
        Screen screenH = h(screen, Screen.WindowTraits.STYLE);
        if (screenH == null || (statusBarStyle = screenH.getStatusBarStyle()) == null) {
            statusBarStyle = "light";
        }
        UiThreadUtil.runOnUiThread(new d(activity, statusBarStyle));
    }

    public final void p(Screen screen, Activity activity, ReactContext reactContext) {
        Boolean boolF;
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        if (activity == null || reactContext == null) {
            return;
        }
        Screen screenH = h(screen, Screen.WindowTraits.TRANSLUCENT);
        UiThreadUtil.runOnUiThread(new e(activity, (screenH == null || (boolF = screenH.f()) == null) ? false : boolF.booleanValue(), reactContext, reactContext));
    }

    public final void q(Screen screen, Activity activity, ReactContext reactContext) {
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        if (a) {
            n(screen, activity);
        }
        if (f5316b) {
            j(screen, activity, reactContext);
            o(screen, activity, reactContext);
            p(screen, activity, reactContext);
            k(screen, activity);
        }
        if (c) {
            l(screen, activity);
            m(screen, activity);
        }
    }
}
