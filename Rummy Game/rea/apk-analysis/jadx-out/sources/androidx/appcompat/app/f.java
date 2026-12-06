package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$color;
import androidx.appcompat.R$id;
import androidx.appcompat.R$layout;
import androidx.appcompat.R$style;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.x0;
import androidx.core.view.b0;
import androidx.core.view.d0;
import androidx.core.view.g0;
import androidx.core.view.w;
import androidx.lifecycle.Lifecycle;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: classes.dex */
class f extends androidx.appcompat.app.e implements androidx.appcompat.view.menu.g.a, LayoutInflater.Factory2 {
    private static final u.b.g<String, Integer> q0 = new u.b.g<>();
    private static final boolean r0;
    private static final int[] s0;
    private static final boolean t0;
    private static final boolean u0;
    private static boolean v0;
    boolean A;
    boolean B;
    boolean C;
    boolean S;
    boolean T;
    private boolean U;
    private u[] V;
    private u W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private boolean a0;
    boolean b0;
    private int c0;
    final Object d;
    private int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Context f912e;
    private boolean e0;
    Window f;
    private boolean f0;
    private o g;
    private q g0;
    final androidx.appcompat.app.d h;
    private q h0;
    androidx.appcompat.app.a i;
    boolean i0;
    MenuInflater j;
    int j0;
    private CharSequence k;
    private final Runnable k0;
    private c0 l;
    private boolean l0;
    private i m;
    private Rect m0;
    private v n;
    private Rect n0;
    androidx.appcompat.d.b o;
    private androidx.appcompat.app.h o0;
    ActionBarContextView p;
    private androidx.appcompat.app.i p0;
    PopupWindow q;
    Runnable r;
    b0 s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f913t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f914u;
    ViewGroup v;
    private TextView w;
    private View x;
    private boolean y;
    private boolean z;

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class a implements Thread.UncaughtExceptionHandler {
        final /* synthetic */ Thread.UncaughtExceptionHandler a;

        a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            this.a = uncaughtExceptionHandler;
        }

        private boolean a(Throwable th) {
            String message;
            if (!(th instanceof Resources.NotFoundException) || (message = th.getMessage()) == null) {
                return false;
            }
            return message.contains("drawable") || message.contains("Drawable");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (!a(th)) {
                this.a.uncaughtException(thread, th);
                return;
            }
            Resources.NotFoundException notFoundException = new Resources.NotFoundException(th.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
            notFoundException.initCause(th.getCause());
            notFoundException.setStackTrace(th.getStackTrace());
            this.a.uncaughtException(thread, notFoundException);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            if ((fVar.j0 & 1) != 0) {
                fVar.Y(0);
            }
            f fVar2 = f.this;
            if ((fVar2.j0 & 4096) != 0) {
                fVar2.Y(108);
            }
            f fVar3 = f.this;
            fVar3.i0 = false;
            fVar3.j0 = 0;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class c implements androidx.core.view.q {
        c() {
        }

        @Override // androidx.core.view.q
        public g0 a(View view, g0 g0Var) {
            int iK = g0Var.k();
            int iO0 = f.this.O0(g0Var, null);
            if (iK != iO0) {
                g0Var = g0Var.o(g0Var.i(), iO0, g0Var.j(), g0Var.h());
            }
            return w.b0(view, g0Var);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class d implements androidx.appcompat.widget.g0.a {
        d() {
        }

        @Override // androidx.appcompat.widget.g0.a
        public void a(Rect rect) {
            rect.top = f.this.O0(null, rect);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class e implements ContentFrameLayout.a {
        e() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            f.this.W();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class RunnableC0015f implements Runnable {

        /* JADX INFO: renamed from: androidx.appcompat.app.f$f$a */
        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends d0 {
            a() {
            }

            @Override // androidx.core.view.c0
            public void b(View view) {
                f.this.p.setAlpha(1.0f);
                f.this.s.f(null);
                f.this.s = null;
            }

            @Override // androidx.core.view.d0, androidx.core.view.c0
            public void c(View view) {
                f.this.p.setVisibility(0);
            }
        }

        RunnableC0015f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.q.showAtLocation(fVar.p, 55, 0, 0);
            f.this.Z();
            if (!f.this.H0()) {
                f.this.p.setAlpha(1.0f);
                f.this.p.setVisibility(0);
                return;
            }
            f.this.p.setAlpha(0.0f);
            f fVar2 = f.this;
            b0 b0VarC = w.c(fVar2.p);
            b0VarC.a(1.0f);
            fVar2.s = b0VarC;
            f.this.s.f(new a());
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class g extends d0 {
        g() {
        }

        @Override // androidx.core.view.c0
        public void b(View view) {
            f.this.p.setAlpha(1.0f);
            f.this.s.f(null);
            f.this.s = null;
        }

        @Override // androidx.core.view.d0, androidx.core.view.c0
        public void c(View view) {
            f.this.p.setVisibility(0);
            f.this.p.sendAccessibilityEvent(32);
            if (f.this.p.getParent() instanceof View) {
                w.m0((View) f.this.p.getParent());
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class h implements androidx.appcompat.app.b {
        h(f fVar) {
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class i implements androidx.appcompat.view.menu.m.a {
        i() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z) {
            f.this.P(gVar);
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackJ0 = f.this.j0();
            if (callbackJ0 == null) {
                return true;
            }
            callbackJ0.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class j implements androidx.appcompat.d.b.a {
        private androidx.appcompat.d.b.a a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends d0 {
            a() {
            }

            @Override // androidx.core.view.c0
            public void b(View view) {
                f.this.p.setVisibility(8);
                f fVar = f.this;
                PopupWindow popupWindow = fVar.q;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (fVar.p.getParent() instanceof View) {
                    w.m0((View) f.this.p.getParent());
                }
                f.this.p.k();
                f.this.s.f(null);
                f fVar2 = f.this;
                fVar2.s = null;
                w.m0(fVar2.v);
            }
        }

        public j(androidx.appcompat.d.b.a aVar) {
            this.a = aVar;
        }

        @Override // androidx.appcompat.d.b.a
        public void a(androidx.appcompat.d.b bVar) {
            this.a.a(bVar);
            f fVar = f.this;
            if (fVar.q != null) {
                fVar.f.getDecorView().removeCallbacks(f.this.r);
            }
            f fVar2 = f.this;
            if (fVar2.p != null) {
                fVar2.Z();
                f fVar3 = f.this;
                b0 b0VarC = w.c(fVar3.p);
                b0VarC.a(0.0f);
                fVar3.s = b0VarC;
                f.this.s.f(new a());
            }
            f fVar4 = f.this;
            androidx.appcompat.app.d dVar = fVar4.h;
            if (dVar != null) {
                dVar.onSupportActionModeFinished(fVar4.o);
            }
            f fVar5 = f.this;
            fVar5.o = null;
            w.m0(fVar5.v);
        }

        @Override // androidx.appcompat.d.b.a
        public boolean b(androidx.appcompat.d.b bVar, Menu menu) {
            return this.a.b(bVar, menu);
        }

        @Override // androidx.appcompat.d.b.a
        public boolean c(androidx.appcompat.d.b bVar, Menu menu) {
            w.m0(f.this.v);
            return this.a.c(bVar, menu);
        }

        @Override // androidx.appcompat.d.b.a
        public boolean d(androidx.appcompat.d.b bVar, MenuItem menuItem) {
            return this.a.d(bVar, menuItem);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class k {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i = configuration.densityDpi;
            int i2 = configuration2.densityDpi;
            if (i != i2) {
                configuration3.densityDpi = i2;
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class l {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    static class n {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i = configuration.colorMode & 3;
            int i2 = configuration2.colorMode;
            if (i != (i2 & 3)) {
                configuration3.colorMode |= i2 & 3;
            }
            int i3 = configuration.colorMode & 12;
            int i4 = configuration2.colorMode;
            if (i3 != (i4 & 12)) {
                configuration3.colorMode |= i4 & 12;
            }
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class p extends q {
        private final PowerManager c;

        p(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.f.q
        IntentFilter b() {
            if (Build.VERSION.SDK_INT < 21) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.f.q
        public int c() {
            return (Build.VERSION.SDK_INT < 21 || !l.a(this.c)) ? 1 : 2;
        }

        @Override // androidx.appcompat.app.f.q
        public void d() {
            f.this.J();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    abstract class q {
        private BroadcastReceiver a;

        /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                q.this.d();
            }
        }

        q() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.a;
            if (broadcastReceiver != null) {
                try {
                    f.this.f912e.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.a == null) {
                this.a = new a();
            }
            f.this.f912e.registerReceiver(this.a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class r extends q {
        private final androidx.appcompat.app.m c;

        r(androidx.appcompat.app.m mVar) {
            super();
            this.c = mVar;
        }

        @Override // androidx.appcompat.app.f.q
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.f.q
        public int c() {
            return this.c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.f.q
        public void d() {
            f.this.J();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private static class s {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private class t extends ContentFrameLayout {
        public t(Context context) {
            super(context);
        }

        private boolean c(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return f.this.X(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !c((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            f.this.R(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(androidx.appcompat.a.a.a.d(getContext(), i));
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    protected static final class u {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f918b;
        int c;
        int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f919e;
        int f;
        ViewGroup g;
        View h;
        View i;
        androidx.appcompat.view.menu.g j;
        androidx.appcompat.view.menu.e k;
        Context l;
        boolean m;
        boolean n;
        boolean o;
        public boolean p;
        boolean q = false;
        boolean r;
        Bundle s;

        u(int i) {
            this.a = i;
        }

        androidx.appcompat.view.menu.n a(androidx.appcompat.view.menu.m.a aVar) {
            if (this.j == null) {
                return null;
            }
            if (this.k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.l, R$layout.abc_list_menu_item_layout);
                this.k = eVar;
                eVar.g(aVar);
                this.j.b(this.k);
            }
            return this.k.h(this.g);
        }

        public boolean b() {
            if (this.h == null) {
                return false;
            }
            return this.i != null || this.k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.O(this.k);
            }
            this.j = gVar;
            if (gVar == null || (eVar = this.k) == null) {
                return;
            }
            gVar.b(eVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(R$attr.actionBarPopupTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                themeNewTheme.applyStyle(i, true);
            }
            themeNewTheme.resolveAttribute(R$attr.panelMenuListTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                themeNewTheme.applyStyle(i2, true);
            } else {
                themeNewTheme.applyStyle(R$style.Theme_AppCompat_CompactMenu, true);
            }
            androidx.appcompat.d.d dVar = new androidx.appcompat.d.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(R$styleable.AppCompatTheme);
            this.f918b = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_panelBackground, 0);
            this.f = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    private final class v implements androidx.appcompat.view.menu.m.a {
        v() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void b(androidx.appcompat.view.menu.g gVar, boolean z) {
            androidx.appcompat.view.menu.g gVarD = gVar.D();
            boolean z2 = gVarD != gVar;
            f fVar = f.this;
            if (z2) {
                gVar = gVarD;
            }
            u uVarC0 = fVar.c0(gVar);
            if (uVarC0 != null) {
                if (!z2) {
                    f.this.S(uVarC0, z);
                } else {
                    f.this.O(uVarC0.a, uVarC0, gVarD);
                    f.this.S(uVarC0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackJ0;
            if (gVar != gVar.D()) {
                return true;
            }
            f fVar = f.this;
            if (!fVar.A || (callbackJ0 = fVar.j0()) == null || f.this.b0) {
                return true;
            }
            callbackJ0.onMenuOpened(108, gVar);
            return true;
        }
    }

    static {
        r0 = Build.VERSION.SDK_INT < 21;
        s0 = new int[]{R.attr.windowBackground};
        t0 = !"robolectric".equals(Build.FINGERPRINT);
        u0 = Build.VERSION.SDK_INT >= 17;
        if (!r0 || v0) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new a(Thread.getDefaultUncaughtExceptionHandler()));
        v0 = true;
    }

    f(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private void B0(u uVar, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (uVar.o || this.b0) {
            return;
        }
        if (uVar.a == 0) {
            if ((this.f912e.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackJ0 = j0();
        if (callbackJ0 != null && !callbackJ0.onMenuOpened(uVar.a, uVar.j)) {
            S(uVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f912e.getSystemService("window");
        if (windowManager != null && E0(uVar, keyEvent)) {
            if (uVar.g != null && !uVar.q) {
                View view = uVar.i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i2 = -1;
                }
                uVar.n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, uVar.d, uVar.f919e, RNCWebViewManager.COMMAND_CLEAR_HISTORY, 8519680, -3);
                layoutParams2.gravity = uVar.c;
                layoutParams2.windowAnimations = uVar.f;
                windowManager.addView(uVar.g, layoutParams2);
                uVar.o = true;
            }
            ViewGroup viewGroup = uVar.g;
            if (viewGroup == null) {
                if (!m0(uVar) || uVar.g == null) {
                    return;
                }
            } else if (uVar.q && viewGroup.getChildCount() > 0) {
                uVar.g.removeAllViews();
            }
            if (!l0(uVar) || !uVar.b()) {
                uVar.q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = uVar.h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            uVar.g.setBackgroundResource(uVar.f918b);
            ViewParent parent = uVar.h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(uVar.h);
            }
            uVar.g.addView(uVar.h, layoutParams3);
            if (!uVar.h.hasFocus()) {
                uVar.h.requestFocus();
            }
            i2 = -2;
            uVar.n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i2, -2, uVar.d, uVar.f919e, RNCWebViewManager.COMMAND_CLEAR_HISTORY, 8519680, -3);
            layoutParams4.gravity = uVar.c;
            layoutParams4.windowAnimations = uVar.f;
            windowManager.addView(uVar.g, layoutParams4);
            uVar.o = true;
        }
    }

    private boolean D0(u uVar, int i2, KeyEvent keyEvent, int i3) {
        androidx.appcompat.view.menu.g gVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((uVar.m || E0(uVar, keyEvent)) && (gVar = uVar.j) != null) {
            zPerformShortcut = gVar.performShortcut(i2, keyEvent, i3);
        }
        if (zPerformShortcut && (i3 & 1) == 0 && this.l == null) {
            S(uVar, true);
        }
        return zPerformShortcut;
    }

    private boolean E0(u uVar, KeyEvent keyEvent) {
        c0 c0Var;
        c0 c0Var2;
        c0 c0Var3;
        if (this.b0) {
            return false;
        }
        if (uVar.m) {
            return true;
        }
        u uVar2 = this.W;
        if (uVar2 != null && uVar2 != uVar) {
            S(uVar2, false);
        }
        Window.Callback callbackJ0 = j0();
        if (callbackJ0 != null) {
            uVar.i = callbackJ0.onCreatePanelView(uVar.a);
        }
        int i2 = uVar.a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (c0Var3 = this.l) != null) {
            c0Var3.c();
        }
        if (uVar.i == null && (!z || !(C0() instanceof androidx.appcompat.app.k))) {
            if (uVar.j == null || uVar.r) {
                if (uVar.j == null && (!n0(uVar) || uVar.j == null)) {
                    return false;
                }
                if (z && this.l != null) {
                    if (this.m == null) {
                        this.m = new i();
                    }
                    this.l.a(uVar.j, this.m);
                }
                uVar.j.d0();
                if (!callbackJ0.onCreatePanelMenu(uVar.a, uVar.j)) {
                    uVar.c(null);
                    if (z && (c0Var = this.l) != null) {
                        c0Var.a(null, this.m);
                    }
                    return false;
                }
                uVar.r = false;
            }
            uVar.j.d0();
            Bundle bundle = uVar.s;
            if (bundle != null) {
                uVar.j.P(bundle);
                uVar.s = null;
            }
            if (!callbackJ0.onPreparePanel(0, uVar.i, uVar.j)) {
                if (z && (c0Var2 = this.l) != null) {
                    c0Var2.a(null, this.m);
                }
                uVar.j.c0();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            uVar.p = z2;
            uVar.j.setQwertyMode(z2);
            uVar.j.c0();
        }
        uVar.m = true;
        uVar.n = false;
        this.W = uVar;
        return true;
    }

    private void F0(boolean z) {
        c0 c0Var = this.l;
        if (c0Var == null || !c0Var.d() || (ViewConfiguration.get(this.f912e).hasPermanentMenuKey() && !this.l.e())) {
            u uVarH0 = h0(0, true);
            uVarH0.q = true;
            S(uVarH0, false);
            B0(uVarH0, null);
            return;
        }
        Window.Callback callbackJ0 = j0();
        if (this.l.b() && z) {
            this.l.f();
            if (this.b0) {
                return;
            }
            callbackJ0.onPanelClosed(108, h0(0, true).j);
            return;
        }
        if (callbackJ0 == null || this.b0) {
            return;
        }
        if (this.i0 && (this.j0 & 1) != 0) {
            this.f.getDecorView().removeCallbacks(this.k0);
            this.k0.run();
        }
        u uVarH1 = h0(0, true);
        androidx.appcompat.view.menu.g gVar = uVarH1.j;
        if (gVar == null || uVarH1.r || !callbackJ0.onPreparePanel(0, uVarH1.i, gVar)) {
            return;
        }
        callbackJ0.onMenuOpened(108, uVarH1.j);
        this.l.g();
    }

    private int G0(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i2 != 9) {
            return i2;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean I0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || w.T((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private boolean K(boolean z) {
        if (this.b0) {
            return false;
        }
        int iN = N();
        boolean zM0 = M0(r0(this.f912e, iN), z);
        if (iN == 0) {
            g0(this.f912e).e();
        } else {
            q qVar = this.g0;
            if (qVar != null) {
                qVar.a();
            }
        }
        if (iN == 3) {
            f0(this.f912e).e();
        } else {
            q qVar2 = this.h0;
            if (qVar2 != null) {
                qVar2.a();
            }
        }
        return zM0;
    }

    private void K0() {
        if (this.f914u) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void L() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.v.findViewById(R.id.content);
        View decorView = this.f.getDecorView();
        contentFrameLayout.b(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f912e.obtainStyledAttributes(R$styleable.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes.getValue(R$styleable.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private AppCompatActivity L0() {
        for (Context baseContext = this.f912e; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void M(Window window) {
        if (this.f != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof o) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        o oVar = new o(callback);
        this.g = oVar;
        window.setCallback(oVar);
        x0 x0VarU = x0.u(this.f912e, null, s0);
        Drawable drawableH = x0VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        x0VarU.w();
        this.f = window;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    private boolean M0(int i2, boolean z) {
        boolean z2;
        Configuration configurationT = T(this.f912e, i2, null);
        boolean zP0 = p0();
        int i3 = this.f912e.getResources().getConfiguration().uiMode & 48;
        int i4 = configurationT.uiMode & 48;
        boolean z3 = true;
        if (i3 != i4 && z && !zP0 && this.Y && (t0 || this.Z)) {
            Object obj = this.d;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z2 = false;
            } else {
                androidx.core.app.a.p((Activity) this.d);
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2 || i3 == i4) {
            z3 = z2;
        } else {
            N0(i4, zP0, null);
        }
        if (z3) {
            Object obj2 = this.d;
            if (obj2 instanceof AppCompatActivity) {
                ((AppCompatActivity) obj2).onNightModeChanged(i2);
            }
        }
        return z3;
    }

    private int N() {
        int i2 = this.c0;
        return i2 != -100 ? i2 : androidx.appcompat.app.e.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N0(int i2, boolean z, Configuration configuration) {
        Resources resources = this.f912e.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i2 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            androidx.appcompat.app.j.a(resources);
        }
        int i3 = this.d0;
        if (i3 != 0) {
            this.f912e.setTheme(i3);
            if (Build.VERSION.SDK_INT >= 23) {
                this.f912e.getTheme().applyStyle(this.d0, true);
            }
        }
        if (z) {
            Object obj = this.d;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof androidx.lifecycle.l) {
                    if (((androidx.lifecycle.l) activity).getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                        activity.onConfigurationChanged(configuration2);
                    }
                } else if (this.a0) {
                    activity.onConfigurationChanged(configuration2);
                }
            }
        }
    }

    private void P0(View view) {
        view.setBackgroundColor((w.M(view) & 8192) != 0 ? androidx.core.content.b.d(this.f912e, R$color.abc_decor_view_status_guard_light) : androidx.core.content.b.d(this.f912e, R$color.abc_decor_view_status_guard));
    }

    private void Q() {
        q qVar = this.g0;
        if (qVar != null) {
            qVar.a();
        }
        q qVar2 = this.h0;
        if (qVar2 != null) {
            qVar2.a();
        }
    }

    private Configuration T(Context context, int i2, Configuration configuration) {
        int i3;
        if (i2 != 1) {
            i3 = i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i3 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    private ViewGroup U() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f912e.obtainStyledAttributes(R$styleable.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowNoTitle, false)) {
            A(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBar, false)) {
            A(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionBarOverlay, false)) {
            A(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_windowActionModeOverlay, false)) {
            A(10);
        }
        this.S = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        b0();
        this.f.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f912e);
        if (this.T) {
            viewGroup = this.C ? (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.S) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(R$layout.abc_dialog_title_material, (ViewGroup) null);
            this.B = false;
            this.A = false;
        } else if (this.A) {
            TypedValue typedValue = new TypedValue();
            this.f912e.getTheme().resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.d.d(this.f912e, typedValue.resourceId) : this.f912e).inflate(R$layout.abc_screen_toolbar, (ViewGroup) null);
            c0 c0Var = (c0) viewGroup.findViewById(R$id.decor_content_parent);
            this.l = c0Var;
            c0Var.setWindowCallback(j0());
            if (this.B) {
                this.l.h(109);
            }
            if (this.y) {
                this.l.h(2);
            }
            if (this.z) {
                this.l.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.A + ", windowActionBarOverlay: " + this.B + ", android:windowIsFloating: " + this.S + ", windowActionModeOverlay: " + this.C + ", windowNoTitle: " + this.T + " }");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            w.B0(viewGroup, new c());
        } else if (viewGroup instanceof androidx.appcompat.widget.g0) {
            ((androidx.appcompat.widget.g0) viewGroup).setOnFitSystemWindowsListener(new d());
        }
        if (this.l == null) {
            this.w = (TextView) viewGroup.findViewById(R$id.title);
        }
        d1.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(R$id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new e());
        return viewGroup;
    }

    private void a0() {
        if (this.f914u) {
            return;
        }
        this.v = U();
        CharSequence charSequenceI0 = i0();
        if (!TextUtils.isEmpty(charSequenceI0)) {
            c0 c0Var = this.l;
            if (c0Var != null) {
                c0Var.setWindowTitle(charSequenceI0);
            } else if (C0() != null) {
                C0().x(charSequenceI0);
            } else {
                TextView textView = this.w;
                if (textView != null) {
                    textView.setText(charSequenceI0);
                }
            }
        }
        L();
        A0(this.v);
        this.f914u = true;
        u uVarH0 = h0(0, false);
        if (this.b0) {
            return;
        }
        if (uVarH0 == null || uVarH0.j == null) {
            o0(108);
        }
    }

    private void b0() {
        if (this.f == null) {
            Object obj = this.d;
            if (obj instanceof Activity) {
                M(((Activity) obj).getWindow());
            }
        }
        if (this.f == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration d0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f = configuration.fontScale;
            float f3 = configuration2.fontScale;
            if (f != f3) {
                configuration3.fontScale = f3;
            }
            int i2 = configuration.mcc;
            int i3 = configuration2.mcc;
            if (i2 != i3) {
                configuration3.mcc = i3;
            }
            int i4 = configuration.mnc;
            int i5 = configuration2.mnc;
            if (i4 != i5) {
                configuration3.mnc = i5;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                m.a(configuration, configuration2, configuration3);
            } else if (!androidx.core.util.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i6 = configuration.touchscreen;
            int i7 = configuration2.touchscreen;
            if (i6 != i7) {
                configuration3.touchscreen = i7;
            }
            int i8 = configuration.keyboard;
            int i9 = configuration2.keyboard;
            if (i8 != i9) {
                configuration3.keyboard = i9;
            }
            int i10 = configuration.keyboardHidden;
            int i11 = configuration2.keyboardHidden;
            if (i10 != i11) {
                configuration3.keyboardHidden = i11;
            }
            int i12 = configuration.navigation;
            int i13 = configuration2.navigation;
            if (i12 != i13) {
                configuration3.navigation = i13;
            }
            int i14 = configuration.navigationHidden;
            int i15 = configuration2.navigationHidden;
            if (i14 != i15) {
                configuration3.navigationHidden = i15;
            }
            int i16 = configuration.orientation;
            int i17 = configuration2.orientation;
            if (i16 != i17) {
                configuration3.orientation = i17;
            }
            int i18 = configuration.screenLayout & 15;
            int i19 = configuration2.screenLayout;
            if (i18 != (i19 & 15)) {
                configuration3.screenLayout |= i19 & 15;
            }
            int i20 = configuration.screenLayout & 192;
            int i21 = configuration2.screenLayout;
            if (i20 != (i21 & 192)) {
                configuration3.screenLayout |= i21 & 192;
            }
            int i22 = configuration.screenLayout & 48;
            int i23 = configuration2.screenLayout;
            if (i22 != (i23 & 48)) {
                configuration3.screenLayout |= i23 & 48;
            }
            int i24 = configuration.screenLayout & 768;
            int i25 = configuration2.screenLayout;
            if (i24 != (i25 & 768)) {
                configuration3.screenLayout |= i25 & 768;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                n.a(configuration, configuration2, configuration3);
            }
            int i26 = configuration.uiMode & 15;
            int i27 = configuration2.uiMode;
            if (i26 != (i27 & 15)) {
                configuration3.uiMode |= i27 & 15;
            }
            int i28 = configuration.uiMode & 48;
            int i29 = configuration2.uiMode;
            if (i28 != (i29 & 48)) {
                configuration3.uiMode |= i29 & 48;
            }
            int i30 = configuration.screenWidthDp;
            int i31 = configuration2.screenWidthDp;
            if (i30 != i31) {
                configuration3.screenWidthDp = i31;
            }
            int i32 = configuration.screenHeightDp;
            int i33 = configuration2.screenHeightDp;
            if (i32 != i33) {
                configuration3.screenHeightDp = i33;
            }
            int i34 = configuration.smallestScreenWidthDp;
            int i35 = configuration2.smallestScreenWidthDp;
            if (i34 != i35) {
                configuration3.smallestScreenWidthDp = i35;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                k.b(configuration, configuration2, configuration3);
            }
        }
        return configuration3;
    }

    private q f0(Context context) {
        if (this.h0 == null) {
            this.h0 = new p(context);
        }
        return this.h0;
    }

    private q g0(Context context) {
        if (this.g0 == null) {
            this.g0 = new r(androidx.appcompat.app.m.a(context));
        }
        return this.g0;
    }

    private void k0() {
        a0();
        if (this.A && this.i == null) {
            Object obj = this.d;
            if (obj instanceof Activity) {
                this.i = new androidx.appcompat.app.n((Activity) this.d, this.B);
            } else if (obj instanceof Dialog) {
                this.i = new androidx.appcompat.app.n((Dialog) this.d);
            }
            androidx.appcompat.app.a aVar = this.i;
            if (aVar != null) {
                aVar.r(this.l0);
            }
        }
    }

    private boolean l0(u uVar) {
        View view = uVar.i;
        if (view != null) {
            uVar.h = view;
            return true;
        }
        if (uVar.j == null) {
            return false;
        }
        if (this.n == null) {
            this.n = new v();
        }
        View view2 = (View) uVar.a(this.n);
        uVar.h = view2;
        return view2 != null;
    }

    private boolean m0(u uVar) {
        uVar.d(e0());
        uVar.g = new t(uVar.l);
        uVar.c = 81;
        return true;
    }

    private boolean n0(u uVar) {
        Context context = this.f912e;
        int i2 = uVar.a;
        if ((i2 == 0 || i2 == 108) && this.l != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
            Resources.Theme themeNewTheme = null;
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.d.d dVar = new androidx.appcompat.d.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.R(this);
        uVar.c(gVar);
        return true;
    }

    private void o0(int i2) {
        this.j0 = (1 << i2) | this.j0;
        if (this.i0) {
            return;
        }
        w.h0(this.f.getDecorView(), this.k0);
        this.i0 = true;
    }

    private boolean p0() {
        int i2;
        if (!this.f0 && (this.d instanceof Activity)) {
            PackageManager packageManager = this.f912e.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                if (Build.VERSION.SDK_INT >= 29) {
                    i2 = 269221888;
                } else {
                    i2 = Build.VERSION.SDK_INT >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f912e, this.d.getClass()), i2);
                this.e0 = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e2) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e2);
                this.e0 = false;
            }
        }
        this.f0 = true;
        return this.e0;
    }

    private boolean u0(int i2, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        u uVarH0 = h0(i2, true);
        if (uVarH0.o) {
            return false;
        }
        return E0(uVarH0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean x0(int i2, KeyEvent keyEvent) {
        boolean zE0;
        c0 c0Var;
        if (this.o != null) {
            return false;
        }
        boolean zF = true;
        u uVarH0 = h0(i2, true);
        if (i2 != 0 || (c0Var = this.l) == null || !c0Var.d() || ViewConfiguration.get(this.f912e).hasPermanentMenuKey()) {
            if (uVarH0.o || uVarH0.n) {
                boolean z = uVarH0.o;
                S(uVarH0, true);
                zF = z;
            } else if (uVarH0.m) {
                if (uVarH0.r) {
                    uVarH0.m = false;
                    zE0 = E0(uVarH0, keyEvent);
                } else {
                    zE0 = true;
                }
                if (zE0) {
                    B0(uVarH0, keyEvent);
                } else {
                    zF = false;
                }
            } else {
                zF = false;
            }
        } else if (this.l.b()) {
            zF = this.l.f();
        } else if (this.b0 || !E0(uVarH0, keyEvent)) {
            zF = false;
        } else {
            zF = this.l.g();
        }
        if (zF) {
            AudioManager audioManager = (AudioManager) this.f912e.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return zF;
    }

    @Override // androidx.appcompat.app.e
    public boolean A(int i2) {
        int iG0 = G0(i2);
        if (this.T && iG0 == 108) {
            return false;
        }
        if (this.A && iG0 == 1) {
            this.A = false;
        }
        if (iG0 == 1) {
            K0();
            this.T = true;
            return true;
        }
        if (iG0 == 2) {
            K0();
            this.y = true;
            return true;
        }
        if (iG0 == 5) {
            K0();
            this.z = true;
            return true;
        }
        if (iG0 == 10) {
            K0();
            this.C = true;
            return true;
        }
        if (iG0 == 108) {
            K0();
            this.A = true;
            return true;
        }
        if (iG0 != 109) {
            return this.f.requestFeature(iG0);
        }
        K0();
        this.B = true;
        return true;
    }

    void A0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.e
    public void C(int i2) {
        a0();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f912e).inflate(i2, viewGroup);
        this.g.a().onContentChanged();
    }

    final androidx.appcompat.app.a C0() {
        return this.i;
    }

    @Override // androidx.appcompat.app.e
    public void D(View view) {
        a0();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.g.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.e
    public void E(View view, ViewGroup.LayoutParams layoutParams) {
        a0();
        ViewGroup viewGroup = (ViewGroup) this.v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.g.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.e
    public void F(Toolbar toolbar) {
        if (this.d instanceof Activity) {
            androidx.appcompat.app.a aVarN = n();
            if (aVarN instanceof androidx.appcompat.app.n) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.j = null;
            if (aVarN != null) {
                aVarN.n();
            }
            if (toolbar != null) {
                androidx.appcompat.app.k kVar = new androidx.appcompat.app.k(toolbar, i0(), this.g);
                this.i = kVar;
                this.f.setCallback(kVar.A());
            } else {
                this.i = null;
                this.f.setCallback(this.g);
            }
            p();
        }
    }

    @Override // androidx.appcompat.app.e
    public void G(int i2) {
        this.d0 = i2;
    }

    @Override // androidx.appcompat.app.e
    public final void H(CharSequence charSequence) {
        this.k = charSequence;
        c0 c0Var = this.l;
        if (c0Var != null) {
            c0Var.setWindowTitle(charSequence);
            return;
        }
        if (C0() != null) {
            C0().x(charSequence);
            return;
        }
        TextView textView = this.w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    final boolean H0() {
        ViewGroup viewGroup;
        return this.f914u && (viewGroup = this.v) != null && w.U(viewGroup);
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.d.b I(androidx.appcompat.d.b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.d.b bVar = this.o;
        if (bVar != null) {
            bVar.c();
        }
        j jVar = new j(aVar);
        androidx.appcompat.app.a aVarN = n();
        if (aVarN != null) {
            androidx.appcompat.d.b bVarY = aVarN.y(jVar);
            this.o = bVarY;
            if (bVarY != null && (dVar = this.h) != null) {
                dVar.onSupportActionModeStarted(bVarY);
            }
        }
        if (this.o == null) {
            this.o = J0(jVar);
        }
        return this.o;
    }

    public boolean J() {
        return K(true);
    }

    androidx.appcompat.d.b J0(androidx.appcompat.d.b.a aVar) {
        androidx.appcompat.d.b bVarOnWindowStartingSupportActionMode;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        Z();
        androidx.appcompat.d.b bVar = this.o;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof j)) {
            aVar = new j(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.h;
        if (dVar3 == null || this.b0) {
            bVarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                bVarOnWindowStartingSupportActionMode = dVar3.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
                bVarOnWindowStartingSupportActionMode = null;
            }
        }
        if (bVarOnWindowStartingSupportActionMode != null) {
            this.o = bVarOnWindowStartingSupportActionMode;
        } else {
            if (this.p == null) {
                if (this.S) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f912e.getTheme();
                    theme.resolveAttribute(R$attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f912e.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.d.d(this.f912e, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f912e;
                    }
                    this.p = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, R$attr.actionModePopupWindowStyle);
                    this.q = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.q.setContentView(this.p);
                    this.q.setWidth(-1);
                    dVar.getTheme().resolveAttribute(R$attr.actionBarSize, typedValue, true);
                    this.p.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.q.setHeight(-2);
                    this.r = new RunnableC0015f();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.v.findViewById(R$id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(e0()));
                        this.p = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.p != null) {
                Z();
                this.p.k();
                androidx.appcompat.d.e eVar = new androidx.appcompat.d.e(this.p.getContext(), this.p, aVar, this.q == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.p.h(eVar);
                    this.o = eVar;
                    if (H0()) {
                        this.p.setAlpha(0.0f);
                        b0 b0VarC = w.c(this.p);
                        b0VarC.a(1.0f);
                        this.s = b0VarC;
                        b0VarC.f(new g());
                    } else {
                        this.p.setAlpha(1.0f);
                        this.p.setVisibility(0);
                        this.p.sendAccessibilityEvent(32);
                        if (this.p.getParent() instanceof View) {
                            w.m0((View) this.p.getParent());
                        }
                    }
                    if (this.q != null) {
                        this.f.getDecorView().post(this.r);
                    }
                } else {
                    this.o = null;
                }
            }
        }
        androidx.appcompat.d.b bVar2 = this.o;
        if (bVar2 != null && (dVar2 = this.h) != null) {
            dVar2.onSupportActionModeStarted(bVar2);
        }
        return this.o;
    }

    void O(int i2, u uVar, Menu menu) {
        if (menu == null) {
            if (uVar == null && i2 >= 0) {
                u[] uVarArr = this.V;
                if (i2 < uVarArr.length) {
                    uVar = uVarArr[i2];
                }
            }
            if (uVar != null) {
                menu = uVar.j;
            }
        }
        if ((uVar == null || uVar.o) && !this.b0) {
            this.g.a().onPanelClosed(i2, menu);
        }
    }

    final int O0(g0 g0Var, Rect rect) {
        int iK;
        boolean z;
        boolean z2;
        if (g0Var != null) {
            iK = g0Var.k();
        } else {
            iK = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.p;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.p.getLayoutParams();
            boolean z3 = true;
            if (this.p.isShown()) {
                if (this.m0 == null) {
                    this.m0 = new Rect();
                    this.n0 = new Rect();
                }
                Rect rect2 = this.m0;
                Rect rect3 = this.n0;
                if (g0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(g0Var.i(), g0Var.k(), g0Var.j(), g0Var.h());
                }
                d1.a(this.v, rect2, rect3);
                int i2 = rect2.top;
                int i3 = rect2.left;
                int i4 = rect2.right;
                g0 g0VarI = w.I(this.v);
                int i5 = g0VarI == null ? 0 : g0VarI.i();
                int iJ = g0VarI == null ? 0 : g0VarI.j();
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 <= 0 || this.x != null) {
                    View view = this.x;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        if (marginLayoutParams2.height != marginLayoutParams.topMargin || marginLayoutParams2.leftMargin != i5 || marginLayoutParams2.rightMargin != iJ) {
                            marginLayoutParams2.height = marginLayoutParams.topMargin;
                            marginLayoutParams2.leftMargin = i5;
                            marginLayoutParams2.rightMargin = iJ;
                            this.x.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f912e);
                    this.x = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i5;
                    layoutParams.rightMargin = iJ;
                    this.v.addView(this.x, -1, layoutParams);
                }
                z3 = this.x != null;
                if (z3 && this.x.getVisibility() != 0) {
                    P0(this.x);
                }
                if (!this.C && z3) {
                    iK = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.p.setLayoutParams(marginLayoutParams);
            }
        }
        View view3 = this.x;
        if (view3 != null) {
            view3.setVisibility(z ? 0 : 8);
        }
        return iK;
    }

    void P(androidx.appcompat.view.menu.g gVar) {
        if (this.U) {
            return;
        }
        this.U = true;
        this.l.i();
        Window.Callback callbackJ0 = j0();
        if (callbackJ0 != null && !this.b0) {
            callbackJ0.onPanelClosed(108, gVar);
        }
        this.U = false;
    }

    void R(int i2) {
        S(h0(i2, true), true);
    }

    void S(u uVar, boolean z) {
        ViewGroup viewGroup;
        c0 c0Var;
        if (z && uVar.a == 0 && (c0Var = this.l) != null && c0Var.b()) {
            P(uVar.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f912e.getSystemService("window");
        if (windowManager != null && uVar.o && (viewGroup = uVar.g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                O(uVar.a, uVar, null);
            }
        }
        uVar.m = false;
        uVar.n = false;
        uVar.o = false;
        uVar.h = null;
        uVar.q = true;
        if (this.W == uVar) {
            this.W = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View V(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        boolean zI0 = false;
        if (this.o0 == null) {
            String string = this.f912e.obtainStyledAttributes(R$styleable.AppCompatTheme).getString(R$styleable.AppCompatTheme_viewInflaterClass);
            if (string == null) {
                this.o0 = new androidx.appcompat.app.h();
            } else {
                try {
                    this.o0 = (androidx.appcompat.app.h) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.o0 = new androidx.appcompat.app.h();
                }
            }
        }
        if (r0) {
            if (this.p0 == null) {
                this.p0 = new androidx.appcompat.app.i();
            }
            if (this.p0.a(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zI0 = I0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zI0 = true;
                }
                z = zI0;
            }
        } else {
            z = false;
        }
        return this.o0.createView(view, str, context, attributeSet, z, r0, true, c1.c());
    }

    void W() {
        androidx.appcompat.view.menu.g gVar;
        c0 c0Var = this.l;
        if (c0Var != null) {
            c0Var.i();
        }
        if (this.q != null) {
            this.f.getDecorView().removeCallbacks(this.r);
            if (this.q.isShowing()) {
                try {
                    this.q.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.q = null;
        }
        Z();
        u uVarH0 = h0(0, false);
        if (uVarH0 == null || (gVar = uVarH0.j) == null) {
            return;
        }
        gVar.close();
    }

    boolean X(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.d;
        if (((obj instanceof androidx.core.view.f.a) || (obj instanceof androidx.appcompat.app.g)) && (decorView = this.f.getDecorView()) != null && androidx.core.view.f.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.g.a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? t0(keyCode, keyEvent) : w0(keyCode, keyEvent);
    }

    void Y(int i2) {
        u uVarH0;
        u uVarH1 = h0(i2, true);
        if (uVarH1.j != null) {
            Bundle bundle = new Bundle();
            uVarH1.j.Q(bundle);
            if (bundle.size() > 0) {
                uVarH1.s = bundle;
            }
            uVarH1.j.d0();
            uVarH1.j.clear();
        }
        uVarH1.r = true;
        uVarH1.q = true;
        if ((i2 != 108 && i2 != 0) || this.l == null || (uVarH0 = h0(0, false)) == null) {
            return;
        }
        uVarH0.m = false;
        E0(uVarH0, null);
    }

    void Z() {
        b0 b0Var = this.s;
        if (b0Var != null) {
            b0Var.b();
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        u uVarC0;
        Window.Callback callbackJ0 = j0();
        if (callbackJ0 == null || this.b0 || (uVarC0 = c0(gVar.D())) == null) {
            return false;
        }
        return callbackJ0.onMenuItemSelected(uVarC0.a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        F0(true);
    }

    u c0(Menu menu) {
        u[] uVarArr = this.V;
        int length = uVarArr != null ? uVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            u uVar = uVarArr[i2];
            if (uVar != null && uVar.j == menu) {
                return uVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.e
    public void d(View view, ViewGroup.LayoutParams layoutParams) {
        a0();
        ((ViewGroup) this.v.findViewById(R.id.content)).addView(view, layoutParams);
        this.g.a().onContentChanged();
    }

    final Context e0() {
        androidx.appcompat.app.a aVarN = n();
        Context contextK = aVarN != null ? aVarN.k() : null;
        return contextK == null ? this.f912e : contextK;
    }

    @Override // androidx.appcompat.app.e
    public Context f(Context context) {
        this.Y = true;
        int iR0 = r0(context, N());
        Configuration configurationD0 = null;
        if (u0 && (context instanceof ContextThemeWrapper)) {
            try {
                s.a((ContextThemeWrapper) context, T(context, iR0, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof androidx.appcompat.d.d) {
            try {
                ((androidx.appcompat.d.d) context).a(T(context, iR0, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!t0) {
            super.f(context);
            return context;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Configuration configuration = new Configuration();
            configuration.uiMode = -1;
            configuration.fontScale = 0.0f;
            Configuration configuration2 = k.a(context, configuration).getResources().getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            configuration2.uiMode = configuration3.uiMode;
            if (!configuration2.equals(configuration3)) {
                configurationD0 = d0(configuration2, configuration3);
            }
        }
        Configuration configurationT = T(context, iR0, configurationD0);
        androidx.appcompat.d.d dVar = new androidx.appcompat.d.d(context, R$style.Theme_AppCompat_Empty);
        dVar.a(configurationT);
        boolean z = false;
        try {
            z = context.getTheme() != null;
        } catch (NullPointerException unused3) {
        }
        if (z) {
            androidx.core.content.f.f.d.a(dVar.getTheme());
        }
        super.f(dVar);
        return dVar;
    }

    protected u h0(int i2, boolean z) {
        u[] uVarArr = this.V;
        if (uVarArr == null || uVarArr.length <= i2) {
            u[] uVarArr2 = new u[i2 + 1];
            if (uVarArr != null) {
                System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
            }
            this.V = uVarArr2;
            uVarArr = uVarArr2;
        }
        u uVar = uVarArr[i2];
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(i2);
        uVarArr[i2] = uVar2;
        return uVar2;
    }

    @Override // androidx.appcompat.app.e
    public <T extends View> T i(int i2) {
        a0();
        return (T) this.f.findViewById(i2);
    }

    final CharSequence i0() {
        Object obj = this.d;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.k;
    }

    final Window.Callback j0() {
        return this.f.getCallback();
    }

    @Override // androidx.appcompat.app.e
    public final androidx.appcompat.app.b k() {
        return new h(this);
    }

    @Override // androidx.appcompat.app.e
    public int l() {
        return this.c0;
    }

    @Override // androidx.appcompat.app.e
    public MenuInflater m() {
        if (this.j == null) {
            k0();
            androidx.appcompat.app.a aVar = this.i;
            this.j = new androidx.appcompat.d.g(aVar != null ? aVar.k() : this.f912e);
        }
        return this.j;
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.app.a n() {
        k0();
        return this.i;
    }

    @Override // androidx.appcompat.app.e
    public void o() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f912e);
        if (layoutInflaterFrom.getFactory() == null) {
            androidx.core.view.g.b(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof f) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return V(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.e
    public void p() {
        androidx.appcompat.app.a aVarN = n();
        if (aVarN == null || !aVarN.l()) {
            o0(0);
        }
    }

    @Override // androidx.appcompat.app.e
    public void q(Configuration configuration) {
        androidx.appcompat.app.a aVarN;
        if (this.A && this.f914u && (aVarN = n()) != null) {
            aVarN.m(configuration);
        }
        androidx.appcompat.widget.j.b().g(this.f912e);
        K(false);
    }

    public boolean q0() {
        return this.f913t;
    }

    @Override // androidx.appcompat.app.e
    public void r(Bundle bundle) {
        this.Y = true;
        K(false);
        b0();
        Object obj = this.d;
        if (obj instanceof Activity) {
            String strC = null;
            try {
                strC = androidx.core.app.g.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarC0 = C0();
                if (aVarC0 == null) {
                    this.l0 = true;
                } else {
                    aVarC0.r(true);
                }
            }
            androidx.appcompat.app.e.c(this);
        }
        this.Z = true;
    }

    int r0(Context context, int i2) {
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return g0(context).c();
                }
                return -1;
            }
            if (i2 != 1 && i2 != 2) {
                if (i2 == 3) {
                    return f0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    @Override // androidx.appcompat.app.e
    public void s() {
        if (this.d instanceof Activity) {
            androidx.appcompat.app.e.y(this);
        }
        if (this.i0) {
            this.f.getDecorView().removeCallbacks(this.k0);
        }
        this.a0 = false;
        this.b0 = true;
        if (this.c0 != -100) {
            Object obj = this.d;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                q0.put(this.d.getClass().getName(), Integer.valueOf(this.c0));
            } else {
                q0.remove(this.d.getClass().getName());
            }
        } else {
            q0.remove(this.d.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.i;
        if (aVar != null) {
            aVar.n();
        }
        Q();
    }

    boolean s0() {
        androidx.appcompat.d.b bVar = this.o;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarN = n();
        return aVarN != null && aVarN.h();
    }

    @Override // androidx.appcompat.app.e
    public void t(Bundle bundle) {
        a0();
    }

    boolean t0(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            this.X = (keyEvent.getFlags() & 128) != 0;
        } else if (i2 == 82) {
            u0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.e
    public void u() {
        androidx.appcompat.app.a aVarN = n();
        if (aVarN != null) {
            aVarN.v(true);
        }
    }

    @Override // androidx.appcompat.app.e
    public void v(Bundle bundle) {
    }

    boolean v0(int i2, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarN = n();
        if (aVarN != null && aVarN.o(i2, keyEvent)) {
            return true;
        }
        u uVar = this.W;
        if (uVar != null && D0(uVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            u uVar2 = this.W;
            if (uVar2 != null) {
                uVar2.n = true;
            }
            return true;
        }
        if (this.W == null) {
            u uVarH0 = h0(0, true);
            E0(uVarH0, keyEvent);
            boolean zD0 = D0(uVarH0, keyEvent.getKeyCode(), keyEvent, 1);
            uVarH0.m = false;
            if (zD0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.e
    public void w() {
        this.a0 = true;
        J();
    }

    boolean w0(int i2, KeyEvent keyEvent) {
        if (i2 == 4) {
            boolean z = this.X;
            this.X = false;
            u uVarH0 = h0(0, false);
            if (uVarH0 != null && uVarH0.o) {
                if (!z) {
                    S(uVarH0, true);
                }
                return true;
            }
            if (s0()) {
                return true;
            }
        } else if (i2 == 82) {
            x0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.e
    public void x() {
        this.a0 = false;
        androidx.appcompat.app.a aVarN = n();
        if (aVarN != null) {
            aVarN.v(false);
        }
    }

    void y0(int i2) {
        androidx.appcompat.app.a aVarN;
        if (i2 != 108 || (aVarN = n()) == null) {
            return;
        }
        aVarN.i(true);
    }

    void z0(int i2) {
        if (i2 == 108) {
            androidx.appcompat.app.a aVarN = n();
            if (aVarN != null) {
                aVarN.i(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            u uVarH0 = h0(i2, true);
            if (uVarH0.o) {
                S(uVarH0, false);
            }
        }
    }

    f(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private f(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        Integer num;
        AppCompatActivity appCompatActivityL0;
        this.s = null;
        this.f913t = true;
        this.c0 = -100;
        this.k0 = new b();
        this.f912e = context;
        this.h = dVar;
        this.d = obj;
        if (this.c0 == -100 && (obj instanceof Dialog) && (appCompatActivityL0 = L0()) != null) {
            this.c0 = appCompatActivityL0.getDelegate().l();
        }
        if (this.c0 == -100 && (num = q0.get(this.d.getClass().getName())) != null) {
            this.c0 = num.intValue();
            q0.remove(this.d.getClass().getName());
        }
        if (window != null) {
            M(window);
        }
        androidx.appcompat.widget.j.h();
    }

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    class o extends androidx.appcompat.d.i {
        o(Window.Callback callback) {
            super(callback);
        }

        final ActionMode b(ActionMode.Callback callback) {
            androidx.appcompat.d.f.a aVar = new androidx.appcompat.d.f.a(f.this.f912e, callback);
            androidx.appcompat.d.b bVarI = f.this.I(aVar);
            if (bVarI != null) {
                return aVar.e(bVarI);
            }
            return null;
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return f.this.X(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || f.this.v0(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i, Menu menu) {
            if (i != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public boolean onMenuOpened(int i, Menu menu) {
            super.onMenuOpened(i, menu);
            f.this.y0(i);
            return true;
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public void onPanelClosed(int i, Menu menu) {
            super.onPanelClosed(i, menu);
            f.this.z0(i);
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public boolean onPreparePanel(int i, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.a0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i, view, menu);
            if (gVar != null) {
                gVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i) {
            androidx.appcompat.view.menu.g gVar;
            u uVarH0 = f.this.h0(0, true);
            if (uVarH0 == null || (gVar = uVarH0.j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i);
            } else {
                super.onProvideKeyboardShortcuts(list, gVar, i);
            }
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return f.this.q0() ? b(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.d.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
            if (f.this.q0() && i == 0) {
                return b(callback);
            }
            return super.onWindowStartingActionMode(callback, i);
        }
    }
}
