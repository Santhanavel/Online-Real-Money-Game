package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.text.ReactTypefaceUtils;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends ViewGroup {
    private final ArrayList<ScreenStackHeaderSubview> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f5312b;
    private Integer c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5313e;
    private String f;
    private String g;
    private float h;
    private int i;
    private Integer j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private boolean q;
    private int r;
    private boolean s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f5314t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f5315u;
    private final View.OnClickListener v;

    /* JADX INFO: compiled from: ScreenStackHeaderConfig.kt */
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            j screenFragment = l.this.getScreenFragment();
            if (screenFragment != null) {
                h screenStack = l.this.getScreenStack();
                if (screenStack == null || !kotlin.u.d.l.a(screenStack.getRootScreen(), screenFragment.r())) {
                    if (screenFragment.r().getNativeBackButtonDismissalEnabled()) {
                        screenFragment.C();
                        return;
                    } else {
                        screenFragment.j();
                        return;
                    }
                }
                Fragment parentFragment = screenFragment.getParentFragment();
                if (parentFragment instanceof j) {
                    j jVar = (j) parentFragment;
                    if (jVar.r().getNativeBackButtonDismissalEnabled()) {
                        jVar.C();
                    } else {
                        jVar.j();
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context) {
        super(context);
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        this.a = new ArrayList<>(3);
        this.p = true;
        this.v = new a();
        setVisibility(8);
        b bVar = new b(context, this);
        this.f5312b = bVar;
        this.f5314t = bVar.getContentInsetStart();
        this.f5315u = this.f5312b.getContentInsetStartWithNavigation();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R$attr.colorPrimary, typedValue, true)) {
            this.f5312b.setBackgroundColor(typedValue.data);
        }
        this.f5312b.setClipChildren(false);
    }

    private final void e() {
        if (getParent() == null || this.n) {
            return;
        }
        f();
    }

    private final Screen getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof Screen) {
            return (Screen) parent;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h getScreenStack() {
        Screen screen = getScreen();
        if (screen == null) {
            return null;
        }
        f<?> container = screen.getContainer();
        if (container instanceof h) {
            return (h) container;
        }
        return null;
    }

    private final TextView getTitleTextView() {
        int childCount = this.f5312b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.f5312b.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (kotlin.u.d.l.a(textView.getText(), this.f5312b.getTitle())) {
                    return textView;
                }
            }
        }
        return null;
    }

    private final void i(String str, WritableMap writableMap) {
        Context context = getContext();
        if (context == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        }
        RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) ((ReactContext) context).getJSModule(RCTEventEmitter.class);
        if (rCTEventEmitter != null) {
            rCTEventEmitter.receiveEvent(getId(), str, writableMap);
        }
    }

    public final void b(ScreenStackHeaderSubview screenStackHeaderSubview, int i) {
        kotlin.u.d.l.e(screenStackHeaderSubview, "child");
        this.a.add(i, screenStackHeaderSubview);
        e();
    }

    public final void c() {
        this.n = true;
    }

    public final ScreenStackHeaderSubview d(int i) {
        ScreenStackHeaderSubview screenStackHeaderSubview = this.a.get(i);
        kotlin.u.d.l.d(screenStackHeaderSubview, "mConfigSubviews[index]");
        return screenStackHeaderSubview;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @SuppressLint({"ObsoleteSdkInt"})
    public final void f() {
        Drawable navigationIcon;
        j screenFragment;
        j screenFragment2;
        ReactContext reactContextY;
        String str;
        h screenStack = getScreenStack();
        boolean z = screenStack == null || kotlin.u.d.l.a(screenStack.getTopScreen(), getParent());
        if (this.s && z && !this.n) {
            j screenFragment3 = getScreenFragment();
            AppCompatActivity appCompatActivity = (AppCompatActivity) (screenFragment3 != null ? screenFragment3.getActivity() : null);
            if (appCompatActivity != null) {
                if (Build.VERSION.SDK_INT >= 17 && (str = this.g) != null) {
                    if (kotlin.u.d.l.a(str, "rtl")) {
                        this.f5312b.setLayoutDirection(1);
                    } else if (kotlin.u.d.l.a(this.g, "ltr")) {
                        this.f5312b.setLayoutDirection(0);
                    }
                }
                Screen screen = getScreen();
                if (screen != null) {
                    if (getContext() instanceof ReactContext) {
                        Context context = getContext();
                        if (context == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                        }
                        reactContextY = (ReactContext) context;
                    } else {
                        ScreenFragment fragment = screen.getFragment();
                        reactContextY = fragment != null ? fragment.y() : null;
                    }
                    n.f5317e.q(screen, appCompatActivity, reactContextY);
                }
                if (this.k) {
                    if (this.f5312b.getParent() == null || (screenFragment2 = getScreenFragment()) == null) {
                        return;
                    }
                    screenFragment2.F();
                    return;
                }
                if (this.f5312b.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                    screenFragment.H(this.f5312b);
                }
                if (this.p) {
                    Integer num = this.c;
                    this.f5312b.setPadding(0, num != null ? num.intValue() : 0, 0, 0);
                } else if (this.f5312b.getPaddingTop() > 0) {
                    this.f5312b.setPadding(0, 0, 0, 0);
                }
                appCompatActivity.setSupportActionBar(this.f5312b);
                androidx.appcompat.app.a supportActionBar = appCompatActivity.getSupportActionBar();
                if (supportActionBar == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                this.f5312b.setContentInsetStartWithNavigation(this.f5315u);
                b bVar = this.f5312b;
                int i = this.f5314t;
                bVar.H(i, i);
                j screenFragment4 = getScreenFragment();
                supportActionBar.s((screenFragment4 == null || !screenFragment4.B() || this.l) ? false : true);
                this.f5312b.setNavigationOnClickListener(this.v);
                j screenFragment5 = getScreenFragment();
                if (screenFragment5 != null) {
                    screenFragment5.I(this.m);
                }
                j screenFragment6 = getScreenFragment();
                if (screenFragment6 != null) {
                    screenFragment6.J(this.q);
                }
                supportActionBar.w(this.d);
                if (TextUtils.isEmpty(this.d)) {
                    this.f5312b.setContentInsetStartWithNavigation(0);
                }
                TextView titleTextView = getTitleTextView();
                int i2 = this.f5313e;
                if (i2 != 0) {
                    this.f5312b.setTitleTextColor(i2);
                }
                if (titleTextView != null) {
                    if (this.f != null || this.i > 0) {
                        int i3 = this.i;
                        String str2 = this.f;
                        Context context2 = getContext();
                        kotlin.u.d.l.d(context2, PaymentConstants.LogCategory.CONTEXT);
                        titleTextView.setTypeface(ReactTypefaceUtils.applyStyles(null, 0, i3, str2, context2.getAssets()));
                    }
                    float f = this.h;
                    if (f > 0) {
                        titleTextView.setTextSize(f);
                    }
                }
                Integer num2 = this.j;
                if (num2 != null) {
                    this.f5312b.setBackgroundColor(num2.intValue());
                }
                if (this.r != 0 && (navigationIcon = this.f5312b.getNavigationIcon()) != null) {
                    navigationIcon.setColorFilter(this.r, PorterDuff.Mode.SRC_ATOP);
                }
                for (int childCount = this.f5312b.getChildCount() - 1; childCount >= 0; childCount--) {
                    if (this.f5312b.getChildAt(childCount) instanceof ScreenStackHeaderSubview) {
                        this.f5312b.removeViewAt(childCount);
                    }
                }
                int size = this.a.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ScreenStackHeaderSubview screenStackHeaderSubview = this.a.get(i4);
                    kotlin.u.d.l.d(screenStackHeaderSubview, "mConfigSubviews[i]");
                    ScreenStackHeaderSubview screenStackHeaderSubview2 = screenStackHeaderSubview;
                    ScreenStackHeaderSubview.Type type = screenStackHeaderSubview2.getType();
                    if (type == ScreenStackHeaderSubview.Type.BACK) {
                        View childAt = screenStackHeaderSubview2.getChildAt(0);
                        if (!(childAt instanceof ImageView)) {
                            childAt = null;
                        }
                        ImageView imageView = (ImageView) childAt;
                        if (imageView == null) {
                            throw new JSApplicationIllegalArgumentException("Back button header config view should have Image as first child");
                        }
                        supportActionBar.u(imageView.getDrawable());
                    } else {
                        Toolbar.e eVar = new Toolbar.e(-2, -1);
                        int i5 = k.a[type.ordinal()];
                        if (i5 == 1) {
                            if (!this.o) {
                                this.f5312b.setNavigationIcon((Drawable) null);
                            }
                            this.f5312b.setTitle((CharSequence) null);
                            eVar.a = 8388611;
                        } else if (i5 == 2) {
                            eVar.a = 8388613;
                        } else if (i5 == 3) {
                            ((ViewGroup.MarginLayoutParams) eVar).width = -1;
                            eVar.a = 1;
                            this.f5312b.setTitle((CharSequence) null);
                        }
                        screenStackHeaderSubview2.setLayoutParams(eVar);
                        this.f5312b.addView(screenStackHeaderSubview2);
                    }
                }
            }
        }
    }

    public final void g() {
        this.a.clear();
        e();
    }

    public final int getConfigSubviewsCount() {
        return this.a.size();
    }

    public final j getScreenFragment() {
        ViewParent parent = getParent();
        if (!(parent instanceof Screen)) {
            return null;
        }
        ScreenFragment fragment = ((Screen) parent).getFragment();
        if (fragment instanceof j) {
            return (j) fragment;
        }
        return null;
    }

    public final b getToolbar() {
        return this.f5312b;
    }

    public final void h(int i) {
        this.a.remove(i);
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Integer numValueOf;
        super.onAttachedToWindow();
        this.s = true;
        i("onAttached", null);
        if (this.c == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                WindowInsets rootWindowInsets = getRootWindowInsets();
                kotlin.u.d.l.d(rootWindowInsets, "rootWindowInsets");
                numValueOf = Integer.valueOf(rootWindowInsets.getSystemWindowInsetTop());
            } else {
                Resources resources = getResources();
                kotlin.u.d.l.d(resources, "resources");
                numValueOf = Integer.valueOf((int) (25 * resources.getDisplayMetrics().density));
            }
            this.c = numValueOf;
        }
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = false;
        i("onDetached", null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setBackButtonInCustomView(boolean z) {
        this.o = z;
    }

    public final void setBackgroundColor(Integer num) {
        this.j = num;
    }

    public final void setDirection(String str) {
        this.g = str;
    }

    public final void setHidden(boolean z) {
        this.k = z;
    }

    public final void setHideBackButton(boolean z) {
        this.l = z;
    }

    public final void setHideShadow(boolean z) {
        this.m = z;
    }

    public final void setTintColor(int i) {
        this.r = i;
    }

    public final void setTitle(String str) {
        this.d = str;
    }

    public final void setTitleColor(int i) {
        this.f5313e = i;
    }

    public final void setTitleFontFamily(String str) {
        this.f = str;
    }

    public final void setTitleFontSize(float f) {
        this.h = f;
    }

    public final void setTitleFontWeight(String str) {
        this.i = ReactTypefaceUtils.parseFontWeight(str);
    }

    public final void setTopInsetEnabled(boolean z) {
        this.p = z;
    }

    public final void setTranslucent(boolean z) {
        this.q = z;
    }
}
