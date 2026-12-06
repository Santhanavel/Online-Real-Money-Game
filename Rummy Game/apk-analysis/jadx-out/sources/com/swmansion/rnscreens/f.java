package com.swmansion.rnscreens;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.s;
import com.swmansion.rnscreens.ScreenFragment;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ScreenContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
public class f<T extends ScreenFragment> extends ViewGroup {
    protected final ArrayList<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected androidx.fragment.app.m f5306b;
    private boolean c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5307e;
    private final com.facebook.react.modules.core.a.AbstractC0189a f;
    private ScreenFragment g;

    /* JADX INFO: compiled from: ScreenContainer.kt */
    public static final class a extends com.facebook.react.modules.core.a.AbstractC0189a {
        a() {
        }

        @Override // com.facebook.react.modules.core.a.AbstractC0189a
        public void a(long j) {
            f.this.f5307e = false;
            f fVar = f.this;
            fVar.measure(View.MeasureSpec.makeMeasureSpec(fVar.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(f.this.getHeight(), 1073741824));
            f fVar2 = f.this;
            fVar2.layout(fVar2.getLeft(), f.this.getTop(), f.this.getRight(), f.this.getBottom());
        }
    }

    /* JADX INFO: compiled from: ScreenContainer.kt */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f.this.n();
        }
    }

    public f(Context context) {
        super(context);
        this.a = new ArrayList<>();
        this.f = new a();
    }

    private final void d(w wVar, ScreenFragment screenFragment) {
        wVar.b(getId(), screenFragment);
    }

    private final void f(w wVar, ScreenFragment screenFragment) {
        wVar.o(screenFragment);
    }

    private final Screen.ActivityState g(ScreenFragment screenFragment) {
        return screenFragment.r().getActivityState();
    }

    private final void l() {
        this.d = true;
        Context context = getContext();
        if (!(context instanceof ReactContext)) {
            context = null;
        }
        ReactContext reactContext = (ReactContext) context;
        if (reactContext != null) {
            reactContext.runOnUiQueueThread(new b());
        }
    }

    private final void q(androidx.fragment.app.m mVar) {
        w wVarM = mVar.m();
        kotlin.u.d.l.d(wVarM, "fragmentManager.beginTransaction()");
        boolean z = false;
        for (Fragment fragment : mVar.u0()) {
            if ((fragment instanceof ScreenFragment) && ((ScreenFragment) fragment).r().getContainer() == this) {
                wVarM.o(fragment);
                z = true;
            }
        }
        if (z) {
            wVarM.k();
        }
    }

    private final void s() {
        boolean z;
        boolean z2;
        ViewParent parent = this;
        while (true) {
            z = parent instanceof s;
            if (z || (parent instanceof Screen) || parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
            kotlin.u.d.l.d(parent, "parent.parent");
        }
        if (parent instanceof Screen) {
            ScreenFragment fragment = ((Screen) parent).getFragment();
            if (!(fragment != null)) {
                throw new IllegalStateException("Parent Screen does not have its Fragment attached".toString());
            }
            this.g = fragment;
            fragment.v(this);
            androidx.fragment.app.m childFragmentManager = fragment.getChildFragmentManager();
            kotlin.u.d.l.d(childFragmentManager, "screenFragment.childFragmentManager");
            setFragmentManager(childFragmentManager);
            return;
        }
        if (!z) {
            throw new IllegalStateException("ScreenContainer is not attached under ReactRootView".toString());
        }
        Context context = ((s) parent).getContext();
        while (true) {
            z2 = context instanceof FragmentActivity;
            if (z2 || !(context instanceof ContextWrapper)) {
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (!z2) {
            throw new IllegalStateException("In order to use RNScreens components your app's activity need to extend ReactActivity".toString());
        }
        androidx.fragment.app.m supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        kotlin.u.d.l.d(supportFragmentManager, "context.supportFragmentManager");
        setFragmentManager(supportFragmentManager);
    }

    private final void setFragmentManager(androidx.fragment.app.m mVar) {
        this.f5306b = mVar;
        o();
    }

    protected T b(Screen screen) {
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        return (T) new ScreenFragment(screen);
    }

    public final void c(Screen screen, int i) {
        kotlin.u.d.l.e(screen, PaymentConstants.Event.SCREEN);
        ScreenFragment screenFragmentB = b(screen);
        screen.setFragment(screenFragmentB);
        this.a.add(i, (T) screenFragmentB);
        screen.setContainer(this);
        l();
    }

    protected final w e() {
        androidx.fragment.app.m mVar = this.f5306b;
        if (mVar == null) {
            throw new IllegalArgumentException("mFragmentManager is null when creating transaction".toString());
        }
        w wVarM = mVar.m();
        kotlin.u.d.l.d(wVarM, "fragmentManager.beginTransaction()");
        wVarM.v(true);
        return wVarM;
    }

    public final int getScreenCount() {
        return this.a.size();
    }

    public Screen getTopScreen() {
        for (T t2 : this.a) {
            kotlin.u.d.l.d(t2, "screenFragment");
            if (g(t2) == Screen.ActivityState.ON_TOP) {
                return t2.r();
            }
        }
        return null;
    }

    public final Screen h(int i) {
        return this.a.get(i).r();
    }

    public boolean i(ScreenFragment screenFragment) {
        return kotlin.collections.w.B(this.a, screenFragment);
    }

    public final void j() {
        o();
    }

    protected void k() {
        ScreenFragment fragment;
        Screen topScreen = getTopScreen();
        if (topScreen == null || (fragment = topScreen.getFragment()) == null) {
            return;
        }
        fragment.s();
    }

    public void m() {
        w wVarE = e();
        androidx.fragment.app.m mVar = this.f5306b;
        if (mVar == null) {
            throw new IllegalArgumentException("mFragmentManager is null when performing update in ScreenContainer".toString());
        }
        HashSet hashSet = new HashSet(mVar.u0());
        for (T t2 : this.a) {
            kotlin.u.d.l.d(t2, "screenFragment");
            if (g(t2) == Screen.ActivityState.INACTIVE && t2.isAdded()) {
                f(wVarE, t2);
            }
            hashSet.remove(t2);
        }
        boolean z = false;
        if (!hashSet.isEmpty()) {
            Object[] array = hashSet.toArray(new Fragment[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            for (Fragment fragment : (Fragment[]) array) {
                if (fragment instanceof ScreenFragment) {
                    ScreenFragment screenFragment = (ScreenFragment) fragment;
                    if (screenFragment.r().getContainer() == null) {
                        f(wVarE, screenFragment);
                    }
                }
            }
        }
        boolean z2 = getTopScreen() == null;
        ArrayList<ScreenFragment> arrayList = new ArrayList();
        for (T t3 : this.a) {
            kotlin.u.d.l.d(t3, "screenFragment");
            Screen.ActivityState activityStateG = g(t3);
            if (activityStateG != Screen.ActivityState.INACTIVE && !t3.isAdded()) {
                d(wVarE, t3);
                z = true;
            } else if (activityStateG != Screen.ActivityState.INACTIVE && z) {
                f(wVarE, t3);
                arrayList.add(t3);
            }
            t3.r().setTransitioning(z2);
        }
        for (ScreenFragment screenFragment2 : arrayList) {
            kotlin.u.d.l.d(screenFragment2, "screenFragment");
            d(wVarE, screenFragment2);
        }
        wVarE.k();
    }

    public final void n() {
        androidx.fragment.app.m mVar;
        if (this.d && this.c && (mVar = this.f5306b) != null) {
            if (mVar == null || !mVar.G0()) {
                this.d = false;
                m();
                k();
            }
        }
    }

    protected final void o() {
        this.d = true;
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
        s();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.fragment.app.m mVar = this.f5306b;
        if (mVar != null && !mVar.G0()) {
            q(mVar);
            mVar.f0();
        }
        ScreenFragment screenFragment = this.g;
        if (screenFragment != null) {
            screenFragment.z(this);
        }
        this.g = null;
        super.onDetachedFromWindow();
        this.c = false;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            removeViewAt(childCount);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            getChildAt(i5).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(i, i2);
        }
    }

    public void p() {
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().r().setContainer(null);
        }
        this.a.clear();
        l();
    }

    public void r(int i) {
        this.a.get(i).r().setContainer(null);
        this.a.remove(i);
        l();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        kotlin.u.d.l.e(view, "view");
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
        if (this.f5307e || this.f == null) {
            return;
        }
        this.f5307e = true;
        ReactChoreographer.i().m(ReactChoreographer.CallbackType.NATIVE_ANIMATED_MODULE, this.f);
    }
}
