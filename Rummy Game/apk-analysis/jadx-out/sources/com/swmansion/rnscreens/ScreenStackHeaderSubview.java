package com.swmansion.rnscreens;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: compiled from: ScreenStackHeaderSubview.kt */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public final class ScreenStackHeaderSubview extends ReactViewGroup {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5302b;
    private Type c;

    /* JADX INFO: compiled from: ScreenStackHeaderSubview.kt */
    public enum Type {
        LEFT,
        CENTER,
        RIGHT,
        BACK,
        SEARCH_BAR
    }

    public ScreenStackHeaderSubview(ReactContext reactContext) {
        super(reactContext);
        this.c = Type.RIGHT;
    }

    public final l getConfig() {
        ViewParent parent = getParent();
        if (!(parent instanceof b)) {
            parent = null;
        }
        b bVar = (b) parent;
        if (bVar != null) {
            return bVar.getConfig();
        }
        return null;
    }

    public final Type getType() {
        return this.c;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            this.a = View.MeasureSpec.getSize(i);
            this.f5302b = View.MeasureSpec.getSize(i2);
            Object parent = getParent();
            if (parent != null) {
                forceLayout();
                ((View) parent).requestLayout();
            }
        }
        setMeasuredDimension(this.a, this.f5302b);
    }

    public final void setType(Type type) {
        kotlin.u.d.l.e(type, "<set-?>");
        this.c = type;
    }
}
