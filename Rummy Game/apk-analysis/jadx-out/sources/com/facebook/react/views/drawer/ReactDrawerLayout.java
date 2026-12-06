package com.facebook.react.views.drawer;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.drawerlayout.a.a;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.h;

/* JADX INFO: loaded from: classes2.dex */
class ReactDrawerLayout extends a {
    public static final int DEFAULT_DRAWER_WIDTH = -1;
    private int mDrawerPosition;
    private int mDrawerWidth;

    public ReactDrawerLayout(ReactContext reactContext) {
        super(reactContext);
        this.mDrawerPosition = 8388611;
        this.mDrawerWidth = -1;
    }

    void closeDrawer() {
        closeDrawer(this.mDrawerPosition);
    }

    @Override // androidx.drawerlayout.a.a, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            if (!super.onInterceptTouchEvent(motionEvent)) {
                return false;
            }
            h.a(this, motionEvent);
            return true;
        } catch (IllegalArgumentException e2) {
            p1.b.d.d.a.G("ReactNative", "Error intercepting touch event.", e2);
            return false;
        }
    }

    void openDrawer() {
        openDrawer(this.mDrawerPosition);
    }

    void setDrawerPosition(int i) {
        this.mDrawerPosition = i;
        setDrawerProperties();
    }

    void setDrawerProperties() {
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            a.e eVar = (a.e) childAt.getLayoutParams();
            eVar.a = this.mDrawerPosition;
            ((ViewGroup.MarginLayoutParams) eVar).width = this.mDrawerWidth;
            childAt.setLayoutParams(eVar);
            childAt.setClickable(true);
        }
    }

    void setDrawerWidth(int i) {
        this.mDrawerWidth = i;
        setDrawerProperties();
    }
}
