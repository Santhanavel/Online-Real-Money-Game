package com.facebook.react;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftException;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.b0;
import com.facebook.react.uimanager.c0;
import com.facebook.react.uimanager.m0;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.facebook.systrace.Systrace;
import in.juspay.hypersdk.core.Labels;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ReactRootView.java */
/* JADX INFO: loaded from: classes2.dex */
public class s extends FrameLayout implements b0, com.facebook.react.uimanager.u {
    private k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3116b;
    private Bundle c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f3117e;
    private b f;
    private int g;
    private boolean h;
    private boolean i;
    private com.facebook.react.uimanager.h j;
    private final h k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AtomicInteger f3118t;

    /* JADX INFO: compiled from: ReactRootView.java */
    private class a implements ViewTreeObserver.OnGlobalLayoutListener {
        private final Rect a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3119b;
        private int c = 0;
        private int d = 0;

        a() {
            com.facebook.react.uimanager.c.h(s.this.getContext().getApplicationContext());
            this.a = new Rect();
            this.f3119b = (int) com.facebook.react.uimanager.o.c(60.0f);
        }

        private void a() {
            f();
        }

        private void b() {
            int rotation = ((WindowManager) s.this.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            if (this.d == rotation) {
                return;
            }
            this.d = rotation;
            com.facebook.react.uimanager.c.g(s.this.getContext().getApplicationContext());
            e(rotation);
        }

        private void c() {
            s.this.getRootView().getWindowVisibleDisplayFrame(this.a);
            int i = com.facebook.react.uimanager.c.f().heightPixels - this.a.bottom;
            if (this.c != i && i > this.f3119b) {
                this.c = i;
                s.this.l("keyboardDidShow", d(com.facebook.react.uimanager.o.a(this.a.bottom), com.facebook.react.uimanager.o.a(this.a.left), com.facebook.react.uimanager.o.a(this.a.width()), com.facebook.react.uimanager.o.a(this.c)));
                return;
            }
            if (this.c != 0 && i <= this.f3119b) {
                this.c = 0;
                s sVar = s.this;
                sVar.l("keyboardDidHide", d(com.facebook.react.uimanager.o.a(sVar.p), 0.0d, com.facebook.react.uimanager.o.a(this.a.width()), 0.0d));
            }
        }

        private WritableMap d(double d, double d3, double d4, double d5) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, d5);
            writableMapCreateMap2.putDouble("screenX", d3);
            writableMapCreateMap2.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, d4);
            writableMapCreateMap2.putDouble("screenY", d);
            writableMapCreateMap.putMap("endCoordinates", writableMapCreateMap2);
            writableMapCreateMap.putString("easing", Labels.System.KEYBOARD);
            writableMapCreateMap.putDouble("duration", 0.0d);
            return writableMapCreateMap;
        }

        private void e(int i) {
            double d;
            String str;
            double d3;
            boolean z = true;
            if (i != 0) {
                if (i == 1) {
                    d3 = -90.0d;
                    str = "landscape-primary";
                } else if (i == 2) {
                    d = 180.0d;
                    str = "portrait-secondary";
                } else {
                    if (i != 3) {
                        return;
                    }
                    d3 = 90.0d;
                    str = "landscape-secondary";
                }
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("name", str);
                writableMapCreateMap.putDouble("rotationDegrees", d3);
                writableMapCreateMap.putBoolean("isLandscape", z);
                s.this.l("namedOrientationDidChange", writableMapCreateMap);
            }
            d = 0.0d;
            str = "portrait-primary";
            d3 = d;
            z = false;
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putString("name", str);
            writableMapCreateMap2.putDouble("rotationDegrees", d3);
            writableMapCreateMap2.putBoolean("isLandscape", z);
            s.this.l("namedOrientationDidChange", writableMapCreateMap2);
        }

        private void f() {
            DeviceInfoModule deviceInfoModule = (DeviceInfoModule) s.this.a.y().getNativeModule(DeviceInfoModule.class);
            if (deviceInfoModule != null) {
                deviceInfoModule.emitUpdateDimensionsEvent();
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (s.this.a == null || !s.this.h || s.this.a.y() == null) {
                return;
            }
            c();
            b();
            a();
        }
    }

    /* JADX INFO: compiled from: ReactRootView.java */
    public interface b {
        void a(s sVar);
    }

    public s(Context context) {
        super(context);
        this.g = 0;
        this.k = new h(this);
        this.l = false;
        this.m = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.n = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.o = 0;
        this.p = 0;
        this.q = RecyclerView.UNDEFINED_DURATION;
        this.r = RecyclerView.UNDEFINED_DURATION;
        this.s = 1;
        this.f3118t = new AtomicInteger(0);
        h();
    }

    private void f() {
        Systrace.c(0L, "attachToReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            throw new IllegalViewOperationException("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID.");
        }
        try {
            if (this.h) {
                return;
            }
            this.h = true;
            k kVar = this.a;
            com.facebook.infer.annotation.a.c(kVar);
            kVar.n(this);
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            Systrace.g(0L);
        }
    }

    private void g(MotionEvent motionEvent) {
        k kVar = this.a;
        if (kVar == null || !this.h || kVar.y() == null) {
            p1.b.d.d.a.F("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.j == null) {
            p1.b.d.d.a.F("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return;
        }
        UIManager uIManagerF = m0.f(this.a.y(), getUIManagerType());
        if (uIManagerF != null) {
            this.j.d(motionEvent, (com.facebook.react.uimanager.events.d) uIManagerF.getEventDispatcher());
        }
    }

    private a getCustomGlobalLayoutListener() {
        if (this.f3117e == null) {
            this.f3117e = new a();
        }
        return this.f3117e;
    }

    private void h() {
        setClipChildren(false);
    }

    private boolean i() {
        int i = this.g;
        return (i == 0 || i == -1) ? false : true;
    }

    private void k() {
        getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
    }

    private void p(boolean z, int i, int i2) {
        UIManager uIManagerF;
        int i3;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (this.a == null) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            p1.b.d.d.a.F("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        if (getUIManagerType() == 2 && !i()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            p1.b.d.d.a.i("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext reactContextY = this.a.y();
        if (reactContextY != null && (uIManagerF = m0.f(reactContextY, getUIManagerType())) != null) {
            int i4 = 0;
            if (getUIManagerType() == 2) {
                Point pointB = c0.b(this);
                i4 = pointB.x;
                i3 = pointB.y;
            } else {
                i3 = 0;
            }
            if (z || i4 != this.q || i3 != this.r) {
                uIManagerF.updateRootLayoutSpecs(getRootViewTag(), i, i2, i4, i3);
            }
            this.q = i4;
            this.r = i3;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    @Override // com.facebook.react.uimanager.u
    public void a(int i) {
        if (i != 101) {
            return;
        }
        j();
    }

    @Override // com.facebook.react.uimanager.u
    public void b() {
        Systrace.c(0L, "ReactRootView.runApplication");
        try {
            if (this.a != null && this.h) {
                ReactContext reactContextY = this.a.y();
                if (reactContextY == null) {
                    return;
                }
                CatalystInstance catalystInstance = reactContextY.getCatalystInstance();
                String jSModuleName = getJSModuleName();
                if (this.l) {
                    p(true, this.m, this.n);
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.i = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
            }
        } finally {
            Systrace.g(0L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e2) {
            handleException(e2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        k kVar = this.a;
        if (kVar == null || !this.h || kVar.y() == null) {
            p1.b.d.d.a.F("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
            return super.dispatchKeyEvent(keyEvent);
        }
        this.k.d(keyEvent);
        return super.dispatchKeyEvent(keyEvent);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        com.facebook.infer.annotation.a.b(!this.h, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    @Override // com.facebook.react.uimanager.u
    public Bundle getAppProperties() {
        return this.c;
    }

    @Override // com.facebook.react.uimanager.u
    public int getHeightMeasureSpec() {
        return this.n;
    }

    @Override // com.facebook.react.uimanager.u
    public String getInitialUITemplate() {
        return this.d;
    }

    @Override // com.facebook.react.uimanager.u
    public String getJSModuleName() {
        String str = this.f3116b;
        com.facebook.infer.annotation.a.c(str);
        return str;
    }

    public k getReactInstanceManager() {
        return this.a;
    }

    @Override // com.facebook.react.uimanager.u
    public ViewGroup getRootViewGroup() {
        return this;
    }

    @Override // com.facebook.react.uimanager.u
    public int getRootViewTag() {
        return this.g;
    }

    @Override // com.facebook.react.uimanager.u
    public AtomicInteger getState() {
        return this.f3118t;
    }

    @Override // com.facebook.react.uimanager.u
    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.u
    public int getUIManagerType() {
        return this.s;
    }

    @Override // com.facebook.react.uimanager.u
    public int getWidthMeasureSpec() {
        return this.m;
    }

    @Override // com.facebook.react.uimanager.b0
    public void handleException(Throwable th) {
        k kVar = this.a;
        if (kVar == null || kVar.y() == null) {
            throw new RuntimeException(th);
        }
        this.a.y().handleException(new IllegalViewOperationException(th.getMessage(), this, th));
    }

    public void j() {
        this.j = new com.facebook.react.uimanager.h(this);
        b bVar = this.f;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    void l(String str, WritableMap writableMap) {
        k kVar = this.a;
        if (kVar != null) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) kVar.y().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
        }
    }

    public void m(k kVar, String str, Bundle bundle) {
        n(kVar, str, bundle, null);
    }

    public void n(k kVar, String str, Bundle bundle, String str2) {
        Systrace.c(0L, "startReactApplication");
        try {
            UiThreadUtil.assertOnUiThread();
            com.facebook.infer.annotation.a.b(this.a == null, "This root view has already been attached to a catalyst instance manager");
            this.a = kVar;
            this.f3116b = str;
            this.c = bundle;
            this.d = str2;
            kVar.t();
        } finally {
            Systrace.g(0L);
        }
    }

    public void o() {
        ReactContext reactContextY;
        UIManager uIManagerF;
        UiThreadUtil.assertOnUiThread();
        k kVar = this.a;
        if (kVar != null && (reactContextY = kVar.y()) != null && getUIManagerType() == 2 && (uIManagerF = m0.f(reactContextY, getUIManagerType())) != null) {
            int id = getId();
            setId(-1);
            removeAllViews();
            if (id == -1) {
                ReactSoftException.logSoftException("ReactRootView", new RuntimeException("unmountReactApplication called on ReactRootView with invalid id"));
            } else {
                uIManagerF.stopSurface(id);
            }
        }
        k kVar2 = this.a;
        if (kVar2 != null && this.h) {
            kVar2.w(this);
            this.h = false;
        }
        this.a = null;
        this.i = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h) {
            k();
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // com.facebook.react.uimanager.b0
    public void onChildStartedNativeGesture(MotionEvent motionEvent) {
        k kVar = this.a;
        if (kVar == null || !this.h || kVar.y() == null) {
            p1.b.d.d.a.F("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.j == null) {
            p1.b.d.d.a.F("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return;
        }
        UIManager uIManagerF = m0.f(this.a.y(), getUIManagerType());
        if (uIManagerF != null) {
            this.j.e(motionEvent, (com.facebook.react.uimanager.events.d) uIManagerF.getEventDispatcher());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.h) {
            k();
        }
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        k kVar = this.a;
        if (kVar == null || !this.h || kVar.y() == null) {
            p1.b.d.d.a.F("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z, i, rect);
        } else {
            this.k.a();
            super.onFocusChanged(z, i, rect);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        g(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.l && getUIManagerType() == 2) {
            p(false, this.m, this.n);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int iMax;
        int iMax2;
        Systrace.c(0L, "ReactRootView.onMeasure");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START);
        try {
            boolean z = (i == this.m && i2 == this.n) ? false : true;
            this.m = i;
            this.n = i2;
            int mode = View.MeasureSpec.getMode(i);
            if (mode == Integer.MIN_VALUE || mode == 0) {
                iMax = 0;
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
                }
            } else {
                iMax = View.MeasureSpec.getSize(i);
            }
            int mode2 = View.MeasureSpec.getMode(i2);
            if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
                iMax2 = 0;
                for (int i4 = 0; i4 < getChildCount(); i4++) {
                    View childAt2 = getChildAt(i4);
                    iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
                }
            } else {
                iMax2 = View.MeasureSpec.getSize(i2);
            }
            setMeasuredDimension(iMax, iMax2);
            this.l = true;
            if (this.a != null && !this.h) {
                f();
            } else if (z || this.o != iMax || this.p != iMax2) {
                p(true, this.m, this.n);
            }
            this.o = iMax;
            this.p = iMax2;
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END);
            Systrace.g(0L);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        g(motionEvent);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.i) {
            this.i = false;
            String str = this.f3116b;
            if (str != null) {
                ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, str, this.g);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        k kVar = this.a;
        if (kVar == null || !this.h || kVar.y() == null) {
            p1.b.d.d.a.F("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
        } else {
            this.k.e(view2);
            super.requestChildFocus(view, view2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAppProperties(Bundle bundle) {
        UiThreadUtil.assertOnUiThread();
        this.c = bundle;
        if (i()) {
            b();
        }
    }

    public void setEventListener(b bVar) {
        this.f = bVar;
    }

    public void setIsFabric(boolean z) {
        this.s = z ? 2 : 1;
    }

    @Override // com.facebook.react.uimanager.u
    public void setRootViewTag(int i) {
        this.g = i;
    }

    @Override // com.facebook.react.uimanager.u
    public void setShouldLogContentAppeared(boolean z) {
        this.i = z;
    }
}
