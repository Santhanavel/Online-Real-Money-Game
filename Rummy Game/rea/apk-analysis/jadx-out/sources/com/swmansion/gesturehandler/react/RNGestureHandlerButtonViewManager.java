package com.swmansion.gesturehandler.react;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Build;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.z;
import com.facebook.react.a0.o;
import com.facebook.react.a0.p;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import com.facebook.react.uimanager.u0;
import com.swmansion.gesturehandler.GestureHandler;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNGestureHandlerButtonViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = RNGestureHandlerButtonViewManager.REACT_CLASS)
public final class RNGestureHandlerButtonViewManager extends ViewGroupManager<a> implements p<a> {
    public static final b Companion = new b(null);
    public static final String REACT_CLASS = "RNGestureHandlerButton";
    private final u0<a> mDelegate = new o(this);

    /* JADX INFO: compiled from: RNGestureHandlerButtonViewManager.kt */
    public static final class a extends ViewGroup implements com.swmansion.gesturehandler.o.d {
        private static a n;
        private Integer a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f5235b;
        private boolean c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f5236e;
        private boolean f;
        private int g;
        private boolean h;
        private long i;
        private int j;
        private boolean k;
        public static final C0305a l = new C0305a(null);
        private static TypedValue m = new TypedValue();
        private static View.OnClickListener o = new View.OnClickListener() { // from class: com.swmansion.gesturehandler.react.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RNGestureHandlerButtonViewManager.a.i(view);
            }
        };

        /* JADX INFO: renamed from: com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RNGestureHandlerButtonViewManager.kt */
        public static final class C0305a {
            private C0305a() {
            }

            public /* synthetic */ C0305a(kotlin.u.d.g gVar) {
                this();
            }
        }

        public a(Context context) {
            super(context);
            this.f = true;
            this.i = -1L;
            this.j = -1;
            setOnClickListener(o);
            setClickable(true);
            setFocusable(true);
            this.h = true;
        }

        private final Drawable h() {
            ColorStateList colorStateList;
            if (Build.VERSION.SDK_INT < 21) {
                getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, m, true);
                Drawable drawable = getResources().getDrawable(m.resourceId);
                l.d(drawable, "resources.getDrawable(resolveOutValue.resourceId)");
                return drawable;
            }
            int[][] iArr = {new int[]{R.attr.state_enabled}};
            Integer num = this.f5235b;
            Integer num2 = this.a;
            if (num2 != null) {
                l.c(num2);
                colorStateList = new ColorStateList(iArr, new int[]{num2.intValue()});
            } else {
                getContext().getTheme().resolveAttribute(R.attr.colorControlHighlight, m, true);
                colorStateList = new ColorStateList(iArr, new int[]{m.data});
            }
            RippleDrawable rippleDrawable = new RippleDrawable(colorStateList, null, this.d ? null : new ShapeDrawable(new RectShape()));
            if (Build.VERSION.SDK_INT >= 23 && num != null) {
                rippleDrawable.setRadius((int) com.facebook.react.uimanager.o.c(num.intValue()));
            }
            return rippleDrawable;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i(View view) {
        }

        private final boolean j(kotlin.y.d<? extends View> dVar) {
            for (View view : dVar) {
                if (view instanceof a) {
                    a aVar = (a) view;
                    if (aVar.k || aVar.isPressed()) {
                        return true;
                    }
                }
                if ((view instanceof ViewGroup) && j(z.a((ViewGroup) view))) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ boolean k(a aVar, kotlin.y.d dVar, int i, Object obj) {
            if ((i & 1) != 0) {
                dVar = z.a(aVar);
            }
            return aVar.j(dVar);
        }

        private final boolean m() {
            if (k(this, null, 1, null)) {
                return false;
            }
            a aVar = n;
            if (aVar == null) {
                n = this;
                return true;
            }
            if (!this.f) {
                if (!(aVar == null ? false : aVar.f)) {
                    return true;
                }
            } else if (aVar == this) {
                return true;
            }
            return false;
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean a() {
            return com.swmansion.gesturehandler.o.d.a.d(this);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean b(GestureHandler<?> gestureHandler) {
            return com.swmansion.gesturehandler.o.d.a.e(this, gestureHandler);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean c() {
            boolean zM = m();
            if (zM) {
                this.k = true;
            }
            return zM;
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean d() {
            return com.swmansion.gesturehandler.o.d.a.f(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDrawableHotspotChanged(float f, float f3) {
        }

        @Override // android.view.View
        public void drawableHotspotChanged(float f, float f3) {
            a aVar = n;
            if (aVar == null || aVar == this) {
                super.drawableHotspotChanged(f, f3);
            }
        }

        @Override // com.swmansion.gesturehandler.o.d
        public void e(MotionEvent motionEvent) {
            com.swmansion.gesturehandler.o.d.a.c(this, motionEvent);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public void f(MotionEvent motionEvent) {
            com.swmansion.gesturehandler.o.d.a.a(this, motionEvent);
        }

        public final float getBorderRadius() {
            return this.f5236e;
        }

        public final boolean getExclusive() {
            return this.f;
        }

        public final Integer getRippleColor() {
            return this.a;
        }

        public final Integer getRippleRadius() {
            return this.f5235b;
        }

        public final boolean getUseBorderlessDrawable() {
            return this.d;
        }

        public final boolean getUseDrawableOnForeground() {
            return this.c;
        }

        public final void n() {
            if (this.h) {
                this.h = false;
                if (this.g == 0) {
                    setBackground(null);
                }
                if (Build.VERSION.SDK_INT >= 23) {
                    setForeground(null);
                }
                Drawable drawableH = h();
                if (!(this.f5236e == 0.0f) && Build.VERSION.SDK_INT >= 21 && (drawableH instanceof RippleDrawable)) {
                    PaintDrawable paintDrawable = new PaintDrawable(-1);
                    paintDrawable.setCornerRadius(this.f5236e);
                    ((RippleDrawable) drawableH).setDrawableByLayerId(R.id.mask, paintDrawable);
                }
                if (this.c && Build.VERSION.SDK_INT >= 23) {
                    setForeground(drawableH);
                    int i = this.g;
                    if (i != 0) {
                        setBackgroundColor(i);
                        return;
                    }
                    return;
                }
                if (this.g == 0 && this.a == null) {
                    setBackground(drawableH);
                    return;
                }
                PaintDrawable paintDrawable2 = new PaintDrawable(this.g);
                if (!(this.f5236e == 0.0f)) {
                    paintDrawable2.setCornerRadius(this.f5236e);
                }
                setBackground(new LayerDrawable(new Drawable[]{paintDrawable2, drawableH}));
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            l.e(motionEvent, "ev");
            if (super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            onTouchEvent(motionEvent);
            return isPressed();
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        @Override // android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            l.e(motionEvent, "event");
            long eventTime = motionEvent.getEventTime();
            int action = motionEvent.getAction();
            if (this.i == eventTime && this.j == action) {
                return false;
            }
            this.i = eventTime;
            this.j = action;
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean performClick() {
            if (k(this, null, 1, null)) {
                return false;
            }
            return super.performClick();
        }

        @Override // android.view.View
        public void setBackgroundColor(int i) {
            this.g = i;
            this.h = true;
        }

        public final void setBorderRadius(float f) {
            this.f5236e = f * getResources().getDisplayMetrics().density;
            this.h = true;
        }

        public final void setExclusive(boolean z) {
            this.f = z;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0020  */
        @Override // android.view.View
        public void setPressed(boolean z) {
            boolean z2;
            if (z) {
                m();
            }
            if (!this.f) {
                a aVar = n;
                z2 = ((aVar != null && aVar.f) || k(this, null, 1, null)) ? false : true;
            }
            if (!z || n == this || z2) {
                this.k = z;
                super.setPressed(z);
            }
            if (z || n != this) {
                return;
            }
            n = null;
            this.k = false;
        }

        public final void setRippleColor(Integer num) {
            this.a = num;
            this.h = true;
        }

        public final void setRippleRadius(Integer num) {
            this.f5235b = num;
            this.h = true;
        }

        public final void setTouched(boolean z) {
            this.k = z;
        }

        public final void setUseBorderlessDrawable(boolean z) {
            this.d = z;
        }

        public final void setUseDrawableOnForeground(boolean z) {
            this.c = z;
            this.h = true;
        }
    }

    /* JADX INFO: compiled from: RNGestureHandlerButtonViewManager.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected u0<a> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public a createViewInstance(g0 g0Var) {
        l.e(g0Var, PaymentConstants.LogCategory.CONTEXT);
        return new a(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(a aVar) {
        l.e(aVar, "view");
        aVar.n();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "borderRadius")
    public void setBorderRadius(a aVar, float f) {
        l.e(aVar, "view");
        aVar.setBorderRadius(f);
    }

    @Override // com.facebook.react.a0.p
    @com.facebook.react.uimanager.b1.a(name = "borderless")
    public void setBorderless(a aVar, boolean z) {
        l.e(aVar, "view");
        aVar.setUseBorderlessDrawable(z);
    }

    @Override // com.facebook.react.a0.p
    @com.facebook.react.uimanager.b1.a(name = "enabled")
    public void setEnabled(a aVar, boolean z) {
        l.e(aVar, "view");
        aVar.setEnabled(z);
    }

    @Override // com.facebook.react.a0.p
    @com.facebook.react.uimanager.b1.a(name = "exclusive")
    public void setExclusive(a aVar, boolean z) {
        l.e(aVar, "view");
        aVar.setExclusive(z);
    }

    @Override // com.facebook.react.a0.p
    @com.facebook.react.uimanager.b1.a(name = "foreground")
    @TargetApi(23)
    public void setForeground(a aVar, boolean z) {
        l.e(aVar, "view");
        aVar.setUseDrawableOnForeground(z);
    }

    @Override // com.facebook.react.a0.p
    @com.facebook.react.uimanager.b1.a(name = "rippleColor")
    public void setRippleColor(a aVar, Integer num) {
        l.e(aVar, "view");
        aVar.setRippleColor(num);
    }

    @Override // com.facebook.react.a0.p
    @com.facebook.react.uimanager.b1.a(name = "rippleRadius")
    public void setRippleRadius(a aVar, int i) {
        l.e(aVar, "view");
        aVar.setRippleRadius(Integer.valueOf(i));
    }

    @Override // com.facebook.react.a0.p
    @com.facebook.react.uimanager.b1.a(name = "touchSoundDisabled")
    public void setTouchSoundDisabled(a aVar, boolean z) {
        l.e(aVar, "view");
        aVar.setSoundEffectsEnabled(!z);
    }
}
