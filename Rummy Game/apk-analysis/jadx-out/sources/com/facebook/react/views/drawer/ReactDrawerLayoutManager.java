package com.facebook.react.views.drawer;

import android.view.View;
import com.facebook.react.a0.c;
import com.facebook.react.a0.d;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.g0;
import com.facebook.react.uimanager.m0;
import com.facebook.react.uimanager.o;
import com.facebook.react.uimanager.u0;
import com.facebook.react.views.drawer.events.DrawerClosedEvent;
import com.facebook.react.views.drawer.events.DrawerOpenedEvent;
import com.facebook.react.views.drawer.events.DrawerSlideEvent;
import com.facebook.react.views.drawer.events.DrawerStateChangedEvent;
import com.facebook.react.x.a.a;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@a(name = ReactDrawerLayoutManager.REACT_CLASS)
public class ReactDrawerLayoutManager extends ViewGroupManager<ReactDrawerLayout> implements d<ReactDrawerLayout> {
    public static final int CLOSE_DRAWER = 2;
    public static final int OPEN_DRAWER = 1;
    public static final String REACT_CLASS = "AndroidDrawerLayout";
    private final u0<ReactDrawerLayout> mDelegate = new c(this);

    public static class DrawerEventEmitter implements androidx.drawerlayout.a.a.d {
        private final androidx.drawerlayout.a.a mDrawerLayout;
        private final com.facebook.react.uimanager.events.d mEventDispatcher;

        public DrawerEventEmitter(androidx.drawerlayout.a.a aVar, com.facebook.react.uimanager.events.d dVar) {
            this.mDrawerLayout = aVar;
            this.mEventDispatcher = dVar;
        }

        @Override // androidx.drawerlayout.a.a.d
        public void onDrawerClosed(View view) {
            this.mEventDispatcher.c(new DrawerClosedEvent(m0.e(this.mDrawerLayout), this.mDrawerLayout.getId()));
        }

        @Override // androidx.drawerlayout.a.a.d
        public void onDrawerOpened(View view) {
            this.mEventDispatcher.c(new DrawerOpenedEvent(m0.e(this.mDrawerLayout), this.mDrawerLayout.getId()));
        }

        @Override // androidx.drawerlayout.a.a.d
        public void onDrawerSlide(View view, float f) {
            this.mEventDispatcher.c(new DrawerSlideEvent(m0.e(this.mDrawerLayout), this.mDrawerLayout.getId(), f));
        }

        @Override // androidx.drawerlayout.a.a.d
        public void onDrawerStateChanged(int i) {
            this.mEventDispatcher.c(new DrawerStateChangedEvent(m0.e(this.mDrawerLayout), this.mDrawerLayout.getId(), i));
        }
    }

    private void setDrawerPositionInternal(ReactDrawerLayout reactDrawerLayout, String str) {
        if (str.equals("left")) {
            reactDrawerLayout.setDrawerPosition(8388611);
        } else {
            if (str.equals("right")) {
                reactDrawerLayout.setDrawerPosition(8388613);
                return;
            }
            throw new JSApplicationIllegalArgumentException("drawerPosition must be 'left' or 'right', received" + str);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return com.facebook.react.common.c.e("openDrawer", 1, "closeDrawer", 2);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public u0<ReactDrawerLayout> getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map getExportedCustomDirectEventTypeConstants() {
        return com.facebook.react.common.c.g(DrawerSlideEvent.EVENT_NAME, com.facebook.react.common.c.d("registrationName", "onDrawerSlide"), DrawerOpenedEvent.EVENT_NAME, com.facebook.react.common.c.d("registrationName", "onDrawerOpen"), DrawerClosedEvent.EVENT_NAME, com.facebook.react.common.c.d("registrationName", "onDrawerClose"), DrawerStateChangedEvent.EVENT_NAME, com.facebook.react.common.c.d("registrationName", "onDrawerStateChanged"));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map getExportedViewConstants() {
        return com.facebook.react.common.c.d("DrawerPosition", com.facebook.react.common.c.e("Left", 8388611, "Right", 8388613));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.g
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.a0.d
    public void setDrawerBackgroundColor(ReactDrawerLayout reactDrawerLayout, Integer num) {
    }

    @Override // com.facebook.react.a0.d
    public void setKeyboardDismissMode(ReactDrawerLayout reactDrawerLayout, String str) {
    }

    @Override // com.facebook.react.a0.d
    public void setStatusBarBackgroundColor(ReactDrawerLayout reactDrawerLayout, Integer num) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(g0 g0Var, ReactDrawerLayout reactDrawerLayout) {
        com.facebook.react.uimanager.events.d dVarB = m0.b(g0Var, reactDrawerLayout.getId());
        if (dVarB == null) {
            return;
        }
        reactDrawerLayout.addDrawerListener(new DrawerEventEmitter(reactDrawerLayout, dVarB));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(ReactDrawerLayout reactDrawerLayout, View view, int i) {
        if (getChildCount(reactDrawerLayout) >= 2) {
            throw new JSApplicationIllegalArgumentException("The Drawer cannot have more than two children");
        }
        if (i == 0 || i == 1) {
            reactDrawerLayout.addView(view, i);
            reactDrawerLayout.setDrawerProperties();
        } else {
            throw new JSApplicationIllegalArgumentException("The only valid indices for drawer's child are 0 or 1. Got " + i + " instead.");
        }
    }

    @Override // com.facebook.react.a0.d
    public void closeDrawer(ReactDrawerLayout reactDrawerLayout) {
        reactDrawerLayout.closeDrawer();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public ReactDrawerLayout createViewInstance(g0 g0Var) {
        return new ReactDrawerLayout(g0Var);
    }

    @Override // com.facebook.react.a0.d
    public void openDrawer(ReactDrawerLayout reactDrawerLayout) {
        reactDrawerLayout.openDrawer();
    }

    @Override // com.facebook.react.a0.d
    @com.facebook.react.uimanager.b1.a(name = "drawerLockMode")
    public void setDrawerLockMode(ReactDrawerLayout reactDrawerLayout, String str) {
        if (str == null || "unlocked".equals(str)) {
            reactDrawerLayout.setDrawerLockMode(0);
            return;
        }
        if ("locked-closed".equals(str)) {
            reactDrawerLayout.setDrawerLockMode(1);
        } else {
            if ("locked-open".equals(str)) {
                reactDrawerLayout.setDrawerLockMode(2);
                return;
            }
            throw new JSApplicationIllegalArgumentException("Unknown drawerLockMode " + str);
        }
    }

    @Override // com.facebook.react.a0.d
    public void setDrawerPosition(ReactDrawerLayout reactDrawerLayout, String str) {
        if (str == null) {
            reactDrawerLayout.setDrawerPosition(8388611);
        } else {
            setDrawerPositionInternal(reactDrawerLayout, str);
        }
    }

    @com.facebook.react.uimanager.b1.a(defaultFloat = Float.NaN, name = "drawerWidth")
    public void setDrawerWidth(ReactDrawerLayout reactDrawerLayout, float f) {
        reactDrawerLayout.setDrawerWidth(Float.isNaN(f) ? -1 : Math.round(o.c(f)));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.b
    public void setElevation(ReactDrawerLayout reactDrawerLayout, float f) {
        reactDrawerLayout.setDrawerElevation(o.c(f));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactDrawerLayout reactDrawerLayout, int i, ReadableArray readableArray) {
        if (i == 1) {
            reactDrawerLayout.openDrawer();
        } else {
            if (i != 2) {
                return;
            }
            reactDrawerLayout.closeDrawer();
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "drawerPosition")
    public void setDrawerPosition(ReactDrawerLayout reactDrawerLayout, Dynamic dynamic) {
        if (dynamic.isNull()) {
            reactDrawerLayout.setDrawerPosition(8388611);
            return;
        }
        if (dynamic.getType() == ReadableType.Number) {
            int iAsInt = dynamic.asInt();
            if (8388611 != iAsInt && 8388613 != iAsInt) {
                throw new JSApplicationIllegalArgumentException("Unknown drawerPosition " + iAsInt);
            }
            reactDrawerLayout.setDrawerPosition(iAsInt);
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            setDrawerPositionInternal(reactDrawerLayout, dynamic.asString());
            return;
        }
        throw new JSApplicationIllegalArgumentException("drawerPosition must be a string or int");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactDrawerLayout reactDrawerLayout, String str, ReadableArray readableArray) {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != -258774775) {
            if (iHashCode == -83186725 && str.equals("openDrawer")) {
                b2 = 0;
            } else {
                b2 = -1;
            }
        } else if (str.equals("closeDrawer")) {
            b2 = 1;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            reactDrawerLayout.openDrawer();
        } else {
            if (b2 != 1) {
                return;
            }
            reactDrawerLayout.closeDrawer();
        }
    }

    @Override // com.facebook.react.a0.d
    public void setDrawerWidth(ReactDrawerLayout reactDrawerLayout, Float f) {
        reactDrawerLayout.setDrawerWidth(f == null ? -1 : Math.round(o.c(f.floatValue())));
    }
}
