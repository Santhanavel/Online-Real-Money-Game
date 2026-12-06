package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerModule;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: ScreenFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
public class ScreenFragment extends Fragment {
    public static final a h = new a(null);
    public Screen a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<f<?>> f5299b;
    private boolean c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5300e;
    private boolean f;
    private boolean g;

    /* JADX INFO: compiled from: ScreenFragment.kt */
    public enum ScreenLifecycleEvent {
        Appear,
        WillAppear,
        Disappear,
        WillDisappear
    }

    /* JADX INFO: compiled from: ScreenFragment.kt */
    public static final class a {
        private a() {
        }

        protected final View a(View view) {
            kotlin.u.d.l.e(view, "view");
            ViewParent parent = view.getParent();
            if (parent != null) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.endViewTransition(view);
                viewGroup.removeView(view);
            }
            view.setVisibility(0);
            return view;
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ScreenFragment.kt */
    private static final class b extends FrameLayout {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(context);
            kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void clearFocus() {
            if (getVisibility() != 4) {
                super.clearFocus();
            }
        }
    }

    /* JADX INFO: compiled from: ScreenFragment.kt */
    static final class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5301b;

        c(boolean z) {
            this.f5301b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f5301b) {
                ScreenFragment.this.k();
            } else {
                ScreenFragment.this.m();
            }
        }
    }

    public ScreenFragment() {
        this.f5299b = new ArrayList();
        this.d = -1.0f;
        this.f5300e = true;
        this.f = true;
        throw new IllegalStateException("Screen fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    private final void A() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            this.c = true;
            return;
        }
        n nVar = n.f5317e;
        Screen screen = this.a;
        if (screen != null) {
            nVar.q(screen, activity, y());
        } else {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
    }

    private final boolean g(ScreenLifecycleEvent screenLifecycleEvent) {
        int i = g.a[screenLifecycleEvent.ordinal()];
        if (i == 1) {
            return this.f5300e;
        }
        if (i == 2) {
            return this.f;
        }
        if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.f) {
                return false;
            }
        } else if (this.f5300e) {
            return false;
        }
        return true;
    }

    private final void h(ScreenLifecycleEvent screenLifecycleEvent, ScreenFragment screenFragment) {
        com.facebook.react.uimanager.events.c fVar;
        com.facebook.react.uimanager.events.d eventDispatcher;
        if ((screenFragment instanceof j) && screenFragment.g(screenLifecycleEvent)) {
            Screen screen = screenFragment.a;
            if (screen == null) {
                kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
                throw null;
            }
            screenFragment.w(screenLifecycleEvent);
            int i = g.c[screenLifecycleEvent.ordinal()];
            if (i == 1) {
                fVar = new com.swmansion.rnscreens.r.f(screen.getId());
            } else if (i == 2) {
                fVar = new com.swmansion.rnscreens.r.b(screen.getId());
            } else if (i == 3) {
                fVar = new com.swmansion.rnscreens.r.g(screen.getId());
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                fVar = new com.swmansion.rnscreens.r.c(screen.getId());
            }
            Context context = screen.getContext();
            if (context == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            }
            UIManagerModule uIManagerModule = (UIManagerModule) ((ReactContext) context).getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null && (eventDispatcher = uIManagerModule.getEventDispatcher()) != null) {
                eventDispatcher.c(fVar);
            }
            screenFragment.i(screenLifecycleEvent);
        }
    }

    private final void i(ScreenLifecycleEvent screenLifecycleEvent) {
        Screen topScreen;
        ScreenFragment fragment;
        for (f<?> fVar : this.f5299b) {
            if (fVar.getScreenCount() > 0 && fVar.getTopScreen() != null && (topScreen = fVar.getTopScreen()) != null && (fragment = topScreen.getFragment()) != null) {
                h(screenLifecycleEvent, fragment);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        h(ScreenLifecycleEvent.Appear, this);
        o(1.0f, false);
    }

    private final void l() {
        h(ScreenLifecycleEvent.Disappear, this);
        o(1.0f, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        h(ScreenLifecycleEvent.WillAppear, this);
        o(0.0f, false);
    }

    private final void n() {
        h(ScreenLifecycleEvent.WillDisappear, this);
        o(0.0f, true);
    }

    private final void p(boolean z) {
        this.g = !z;
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null || ((parentFragment instanceof ScreenFragment) && !((ScreenFragment) parentFragment).g)) {
            if (isResumed()) {
                UiThreadUtil.runOnUiThread(new c(z));
            } else if (z) {
                l();
            } else {
                n();
            }
        }
    }

    private final void w(ScreenLifecycleEvent screenLifecycleEvent) {
        int i = g.f5309b[screenLifecycleEvent.ordinal()];
        if (i == 1) {
            this.f5300e = false;
            return;
        }
        if (i == 2) {
            this.f = false;
        } else if (i == 3) {
            this.f5300e = true;
        } else {
            if (i != 4) {
                return;
            }
            this.f = true;
        }
    }

    public final void j() {
        com.facebook.react.uimanager.events.d eventDispatcher;
        Screen screen = this.a;
        if (screen == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        Context context = screen.getContext();
        if (context == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        UIManagerModule uIManagerModule = (UIManagerModule) ((ReactContext) context).getNativeModule(UIManagerModule.class);
        if (uIManagerModule == null || (eventDispatcher = uIManagerModule.getEventDispatcher()) == null) {
            return;
        }
        Screen screen2 = this.a;
        if (screen2 != null) {
            eventDispatcher.c(new com.swmansion.rnscreens.r.a(screen2.getId()));
        } else {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
    }

    public final void o(float f, boolean z) {
        int i;
        com.facebook.react.uimanager.events.d eventDispatcher;
        if (!(this instanceof j) || this.d == f) {
            return;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, f));
        this.d = fMax;
        if (fMax == 0.0f) {
            i = 1;
        } else {
            i = fMax == 1.0f ? 2 : 3;
        }
        short s = (short) i;
        Screen screen = this.a;
        if (screen == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        f<?> container = screen.getContainer();
        boolean goingForward = container instanceof h ? ((h) container).getGoingForward() : false;
        Screen screen2 = this.a;
        if (screen2 == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        Context context = screen2.getContext();
        if (context == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        UIManagerModule uIManagerModule = (UIManagerModule) ((ReactContext) context).getNativeModule(UIManagerModule.class);
        if (uIManagerModule == null || (eventDispatcher = uIManagerModule.getEventDispatcher()) == null) {
            return;
        }
        Screen screen3 = this.a;
        if (screen3 != null) {
            eventDispatcher.c(new com.swmansion.rnscreens.r.e(screen3.getId(), this.d, z, goingForward, s));
        } else {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        b bVar;
        kotlin.u.d.l.e(layoutInflater, "inflater");
        Context context = getContext();
        if (context != null) {
            kotlin.u.d.l.d(context, "it");
            bVar = new b(context);
        } else {
            bVar = null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        Screen screen = this.a;
        if (screen == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        screen.setLayoutParams(layoutParams);
        if (bVar != null) {
            a aVar = h;
            Screen screen2 = this.a;
            if (screen2 == null) {
                kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
                throw null;
            }
            aVar.a(screen2);
            bVar.addView(screen2);
        }
        return bVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        com.facebook.react.uimanager.events.d eventDispatcher;
        super.onDestroy();
        Screen screen = this.a;
        if (screen == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        f<?> container = screen.getContainer();
        if (container == null || !container.i(this)) {
            Screen screen2 = this.a;
            if (screen2 == null) {
                kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
                throw null;
            }
            if (screen2.getContext() instanceof ReactContext) {
                Screen screen3 = this.a;
                if (screen3 == null) {
                    kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
                    throw null;
                }
                Context context = screen3.getContext();
                if (context == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                }
                UIManagerModule uIManagerModule = (UIManagerModule) ((ReactContext) context).getNativeModule(UIManagerModule.class);
                if (uIManagerModule != null && (eventDispatcher = uIManagerModule.getEventDispatcher()) != null) {
                    Screen screen4 = this.a;
                    if (screen4 == null) {
                        kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
                        throw null;
                    }
                    eventDispatcher.c(new com.swmansion.rnscreens.r.d(screen4.getId()));
                }
            }
        }
        this.f5299b.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.c) {
            this.c = false;
            n nVar = n.f5317e;
            Screen screen = this.a;
            if (screen != null) {
                nVar.q(screen, x(), y());
            } else {
                kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
                throw null;
            }
        }
    }

    public final List<f<?>> q() {
        return this.f5299b;
    }

    public final Screen r() {
        Screen screen = this.a;
        if (screen != null) {
            return screen;
        }
        kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
        throw null;
    }

    public void s() {
        A();
    }

    public void t() {
        p(true);
    }

    public final void u() {
        p(false);
    }

    public final void v(f<?> fVar) {
        kotlin.u.d.l.e(fVar, "screenContainer");
        this.f5299b.add(fVar);
    }

    public final Activity x() {
        ScreenFragment fragment;
        FragmentActivity activity;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            return activity2;
        }
        Screen screen = this.a;
        if (screen == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        Context context = screen.getContext();
        if (context instanceof ReactContext) {
            ReactContext reactContext = (ReactContext) context;
            if (reactContext.getCurrentActivity() != null) {
                return reactContext.getCurrentActivity();
            }
        }
        Screen screen2 = this.a;
        if (screen2 == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        for (ViewParent container = screen2.getContainer(); container != null; container = container.getParent()) {
            if ((container instanceof Screen) && (fragment = ((Screen) container).getFragment()) != null && (activity = fragment.getActivity()) != null) {
                return activity;
            }
        }
        return null;
    }

    public final ReactContext y() {
        if (getContext() instanceof ReactContext) {
            Context context = getContext();
            if (context != null) {
                return (ReactContext) context;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        Screen screen = this.a;
        if (screen == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        if (screen.getContext() instanceof ReactContext) {
            Screen screen2 = this.a;
            if (screen2 == null) {
                kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
                throw null;
            }
            Context context2 = screen2.getContext();
            if (context2 != null) {
                return (ReactContext) context2;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        Screen screen3 = this.a;
        if (screen3 == null) {
            kotlin.u.d.l.q(PaymentConstants.Event.SCREEN);
            throw null;
        }
        for (ViewParent container = screen3.getContainer(); container != null; container = container.getParent()) {
            if (container instanceof Screen) {
                Screen screen4 = (Screen) container;
                if (screen4.getContext() instanceof ReactContext) {
                    Context context3 = screen4.getContext();
                    if (context3 != null) {
                        return (ReactContext) context3;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                }
            }
        }
        return null;
    }

    public final void z(f<?> fVar) {
        kotlin.u.d.l.e(fVar, "screenContainer");
        this.f5299b.remove(fVar);
    }

    @SuppressLint({"ValidFragment"})
    public ScreenFragment(Screen screen) {
        kotlin.u.d.l.e(screen, "screenView");
        this.f5299b = new ArrayList();
        this.d = -1.0f;
        this.f5300e = true;
        this.f = true;
        this.a = screen;
    }
}
