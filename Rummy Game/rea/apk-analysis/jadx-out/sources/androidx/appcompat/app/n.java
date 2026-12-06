package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.d0;
import androidx.appcompat.widget.p0;
import androidx.core.view.b0;
import androidx.core.view.c0;
import androidx.core.view.e0;
import androidx.core.view.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: WindowDecorActionBar.java */
/* JADX INFO: loaded from: classes.dex */
public class n extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator C = new AccelerateInterpolator();
    private static final Interpolator D = new DecelerateInterpolator();
    final c0 A;
    final e0 B;
    Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f932b;
    private Activity c;
    ActionBarOverlayLayout d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f933e;
    d0 f;
    ActionBarContextView g;
    View h;
    p0 i;
    private boolean j;
    d k;
    androidx.appcompat.d.b l;
    androidx.appcompat.d.b.a m;
    private boolean n;
    private ArrayList<androidx.appcompat.app.a.b> o;
    private boolean p;
    private int q;
    boolean r;
    boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f934t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f935u;
    private boolean v;
    androidx.appcompat.d.h w;
    private boolean x;
    boolean y;
    final c0 z;

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class a extends androidx.core.view.d0 {
        a() {
        }

        @Override // androidx.core.view.c0
        public void b(View view) {
            View view2;
            n nVar = n.this;
            if (nVar.r && (view2 = nVar.h) != null) {
                view2.setTranslationY(0.0f);
                n.this.f933e.setTranslationY(0.0f);
            }
            n.this.f933e.setVisibility(8);
            n.this.f933e.setTransitioning(false);
            n nVar2 = n.this;
            nVar2.w = null;
            nVar2.B();
            ActionBarOverlayLayout actionBarOverlayLayout = n.this.d;
            if (actionBarOverlayLayout != null) {
                w.m0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class b extends androidx.core.view.d0 {
        b() {
        }

        @Override // androidx.core.view.c0
        public void b(View view) {
            n nVar = n.this;
            nVar.w = null;
            nVar.f933e.requestLayout();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    class c implements e0 {
        c() {
        }

        @Override // androidx.core.view.e0
        public void a(View view) {
            ((View) n.this.f933e.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: WindowDecorActionBar.java */
    public class d extends androidx.appcompat.d.b implements androidx.appcompat.view.menu.g.a {
        private final Context c;
        private final androidx.appcompat.view.menu.g d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.appcompat.d.b.a f936e;
        private WeakReference<View> f;

        public d(Context context, androidx.appcompat.d.b.a aVar) {
            this.c = context;
            this.f936e = aVar;
            androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
            gVar.S(1);
            this.d = gVar;
            gVar.R(this);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            androidx.appcompat.d.b.a aVar = this.f936e;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (this.f936e == null) {
                return;
            }
            k();
            n.this.g.l();
        }

        @Override // androidx.appcompat.d.b
        public void c() {
            n nVar = n.this;
            if (nVar.k != this) {
                return;
            }
            if (n.A(nVar.s, nVar.f934t, false)) {
                this.f936e.a(this);
            } else {
                n nVar2 = n.this;
                nVar2.l = this;
                nVar2.m = this.f936e;
            }
            this.f936e = null;
            n.this.z(false);
            n.this.g.g();
            n.this.f.q().sendAccessibilityEvent(32);
            n nVar3 = n.this;
            nVar3.d.setHideOnContentScrollEnabled(nVar3.y);
            n.this.k = null;
        }

        @Override // androidx.appcompat.d.b
        public View d() {
            WeakReference<View> weakReference = this.f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.d.b
        public Menu e() {
            return this.d;
        }

        @Override // androidx.appcompat.d.b
        public MenuInflater f() {
            return new androidx.appcompat.d.g(this.c);
        }

        @Override // androidx.appcompat.d.b
        public CharSequence g() {
            return n.this.g.getSubtitle();
        }

        @Override // androidx.appcompat.d.b
        public CharSequence i() {
            return n.this.g.getTitle();
        }

        @Override // androidx.appcompat.d.b
        public void k() {
            if (n.this.k != this) {
                return;
            }
            this.d.d0();
            try {
                this.f936e.c(this, this.d);
            } finally {
                this.d.c0();
            }
        }

        @Override // androidx.appcompat.d.b
        public boolean l() {
            return n.this.g.j();
        }

        @Override // androidx.appcompat.d.b
        public void m(View view) {
            n.this.g.setCustomView(view);
            this.f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.d.b
        public void n(int i) {
            o(n.this.a.getResources().getString(i));
        }

        @Override // androidx.appcompat.d.b
        public void o(CharSequence charSequence) {
            n.this.g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.d.b
        public void q(int i) {
            r(n.this.a.getResources().getString(i));
        }

        @Override // androidx.appcompat.d.b
        public void r(CharSequence charSequence) {
            n.this.g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.d.b
        public void s(boolean z) {
            super.s(z);
            n.this.g.setTitleOptional(z);
        }

        public boolean t() {
            this.d.d0();
            try {
                return this.f936e.b(this, this.d);
            } finally {
                this.d.c0();
            }
        }
    }

    public n(Activity activity, boolean z) {
        new ArrayList();
        this.o = new ArrayList<>();
        this.q = 0;
        this.r = true;
        this.v = true;
        this.z = new a();
        this.A = new b();
        this.B = new c();
        this.c = activity;
        View decorView = activity.getWindow().getDecorView();
        H(decorView);
        if (z) {
            return;
        }
        this.h = decorView.findViewById(R.id.content);
    }

    static boolean A(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d0 E(View view) {
        if (view instanceof d0) {
            return (d0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    private void G() {
        if (this.f935u) {
            this.f935u = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            P(false);
        }
    }

    private void H(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f = E(view.findViewById(R$id.action_bar));
        this.g = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.f933e = actionBarContainer;
        d0 d0Var = this.f;
        if (d0Var == null || this.g == null || actionBarContainer == null) {
            throw new IllegalStateException(n.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.a = d0Var.getContext();
        boolean z = (this.f.s() & 4) != 0;
        if (z) {
            this.j = true;
        }
        androidx.appcompat.d.a aVarB = androidx.appcompat.d.a.b(this.a);
        M(aVarB.a() || z);
        K(aVarB.g());
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
            L(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            J(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void K(boolean z) {
        this.p = z;
        if (z) {
            this.f933e.setTabContainer(null);
            this.f.i(this.i);
        } else {
            this.f.i(null);
            this.f933e.setTabContainer(this.i);
        }
        boolean z2 = F() == 2;
        p0 p0Var = this.i;
        if (p0Var != null) {
            if (z2) {
                p0Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.d;
                if (actionBarOverlayLayout != null) {
                    w.m0(actionBarOverlayLayout);
                }
            } else {
                p0Var.setVisibility(8);
            }
        }
        this.f.w(!this.p && z2);
        this.d.setHasNonEmbeddedTabs(!this.p && z2);
    }

    private boolean N() {
        return w.U(this.f933e);
    }

    private void O() {
        if (this.f935u) {
            return;
        }
        this.f935u = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        P(false);
    }

    private void P(boolean z) {
        if (A(this.s, this.f934t, this.f935u)) {
            if (this.v) {
                return;
            }
            this.v = true;
            D(z);
            return;
        }
        if (this.v) {
            this.v = false;
            C(z);
        }
    }

    void B() {
        androidx.appcompat.d.b.a aVar = this.m;
        if (aVar != null) {
            aVar.a(this.l);
            this.l = null;
            this.m = null;
        }
    }

    public void C(boolean z) {
        View view;
        androidx.appcompat.d.h hVar = this.w;
        if (hVar != null) {
            hVar.a();
        }
        if (this.q != 0 || (!this.x && !z)) {
            this.z.b(null);
            return;
        }
        this.f933e.setAlpha(1.0f);
        this.f933e.setTransitioning(true);
        androidx.appcompat.d.h hVar2 = new androidx.appcompat.d.h();
        float f = -this.f933e.getHeight();
        if (z) {
            int[] iArr = {0, 0};
            this.f933e.getLocationInWindow(iArr);
            f -= iArr[1];
        }
        b0 b0VarC = w.c(this.f933e);
        b0VarC.k(f);
        b0VarC.i(this.B);
        hVar2.c(b0VarC);
        if (this.r && (view = this.h) != null) {
            b0 b0VarC2 = w.c(view);
            b0VarC2.k(f);
            hVar2.c(b0VarC2);
        }
        hVar2.f(C);
        hVar2.e(250L);
        hVar2.g(this.z);
        this.w = hVar2;
        hVar2.h();
    }

    public void D(boolean z) {
        View view;
        View view2;
        androidx.appcompat.d.h hVar = this.w;
        if (hVar != null) {
            hVar.a();
        }
        this.f933e.setVisibility(0);
        if (this.q == 0 && (this.x || z)) {
            this.f933e.setTranslationY(0.0f);
            float f = -this.f933e.getHeight();
            if (z) {
                int[] iArr = {0, 0};
                this.f933e.getLocationInWindow(iArr);
                f -= iArr[1];
            }
            this.f933e.setTranslationY(f);
            androidx.appcompat.d.h hVar2 = new androidx.appcompat.d.h();
            b0 b0VarC = w.c(this.f933e);
            b0VarC.k(0.0f);
            b0VarC.i(this.B);
            hVar2.c(b0VarC);
            if (this.r && (view2 = this.h) != null) {
                view2.setTranslationY(f);
                b0 b0VarC2 = w.c(this.h);
                b0VarC2.k(0.0f);
                hVar2.c(b0VarC2);
            }
            hVar2.f(D);
            hVar2.e(250L);
            hVar2.g(this.A);
            this.w = hVar2;
            hVar2.h();
        } else {
            this.f933e.setAlpha(1.0f);
            this.f933e.setTranslationY(0.0f);
            if (this.r && (view = this.h) != null) {
                view.setTranslationY(0.0f);
            }
            this.A.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            w.m0(actionBarOverlayLayout);
        }
    }

    public int F() {
        return this.f.n();
    }

    public void I(int i, int i2) {
        int iS = this.f.s();
        if ((i2 & 4) != 0) {
            this.j = true;
        }
        this.f.k((i & i2) | ((~i2) & iS));
    }

    public void J(float f) {
        w.w0(this.f933e, f);
    }

    public void L(boolean z) {
        if (z && !this.d.q()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.y = z;
        this.d.setHideOnContentScrollEnabled(z);
    }

    public void M(boolean z) {
        this.f.r(z);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f934t) {
            this.f934t = false;
            P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z) {
        this.r = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f934t) {
            return;
        }
        this.f934t = true;
        P(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.d.h hVar = this.w;
        if (hVar != null) {
            hVar.a();
            this.w = null;
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f(int i) {
        this.q = i;
    }

    @Override // androidx.appcompat.app.a
    public boolean h() {
        d0 d0Var = this.f;
        if (d0Var == null || !d0Var.j()) {
            return false;
        }
        this.f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void i(boolean z) {
        if (z == this.n) {
            return;
        }
        this.n = z;
        int size = this.o.size();
        for (int i = 0; i < size; i++) {
            this.o.get(i).a(z);
        }
    }

    @Override // androidx.appcompat.app.a
    public int j() {
        return this.f.s();
    }

    @Override // androidx.appcompat.app.a
    public Context k() {
        if (this.f932b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f932b = new ContextThemeWrapper(this.a, i);
            } else {
                this.f932b = this.a;
            }
        }
        return this.f932b;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        K(androidx.appcompat.d.a.b(this.a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.k;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z) {
        if (this.j) {
            return;
        }
        s(z);
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z) {
        I(z ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z) {
        I(z ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.a
    public void u(Drawable drawable) {
        this.f.v(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void v(boolean z) {
        androidx.appcompat.d.h hVar;
        this.x = z;
        if (z || (hVar = this.w) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void w(CharSequence charSequence) {
        this.f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void x(CharSequence charSequence) {
        this.f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.d.b y(androidx.appcompat.d.b.a aVar) {
        d dVar = this.k;
        if (dVar != null) {
            dVar.c();
        }
        this.d.setHideOnContentScrollEnabled(false);
        this.g.k();
        d dVar2 = new d(this.g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.k = dVar2;
        dVar2.k();
        this.g.h(dVar2);
        z(true);
        this.g.sendAccessibilityEvent(32);
        return dVar2;
    }

    public void z(boolean z) {
        b0 b0VarO;
        b0 b0VarF;
        if (z) {
            O();
        } else {
            G();
        }
        if (!N()) {
            if (z) {
                this.f.setVisibility(4);
                this.g.setVisibility(0);
                return;
            } else {
                this.f.setVisibility(0);
                this.g.setVisibility(8);
                return;
            }
        }
        if (z) {
            b0VarF = this.f.o(4, 100L);
            b0VarO = this.g.f(0, 200L);
        } else {
            b0VarO = this.f.o(0, 200L);
            b0VarF = this.g.f(8, 100L);
        }
        androidx.appcompat.d.h hVar = new androidx.appcompat.d.h();
        hVar.d(b0VarF, b0VarO);
        hVar.h();
    }

    public n(Dialog dialog) {
        new ArrayList();
        this.o = new ArrayList<>();
        this.q = 0;
        this.r = true;
        this.v = true;
        this.z = new a();
        this.A = new b();
        this.B = new c();
        H(dialog.getWindow().getDecorView());
    }
}
