package com.reactnativepagerview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: NestedScrollableHost.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends FrameLayout {
    private Integer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5159b;
    private int c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f5160e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context) {
        super(context);
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        this.c = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private final boolean a(int i, float f) {
        int i2 = -((int) Math.signum(f));
        if (i == 0) {
            View child = getChild();
            if (child == null) {
                return false;
            }
            return child.canScrollHorizontally(i2);
        }
        if (i != 1) {
            throw new IllegalArgumentException();
        }
        View child2 = getChild();
        if (child2 == null) {
            return false;
        }
        return child2.canScrollVertically(i2);
    }

    private final void b(MotionEvent motionEvent) {
        androidx.viewpager2.a.f parentViewPager = getParentViewPager();
        Integer numValueOf = parentViewPager == null ? null : Integer.valueOf(parentViewPager.getOrientation());
        if (numValueOf == null) {
            return;
        }
        int iIntValue = numValueOf.intValue();
        if (a(iIntValue, -1.0f) || a(iIntValue, 1.0f)) {
            if (motionEvent.getAction() == 0) {
                this.d = motionEvent.getX();
                this.f5160e = motionEvent.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
                return;
            }
            if (motionEvent.getAction() == 2) {
                float x = motionEvent.getX() - this.d;
                float y = motionEvent.getY() - this.f5160e;
                boolean z = iIntValue == 0;
                float fAbs = Math.abs(x) * (z ? 0.5f : 1.0f);
                float fAbs2 = Math.abs(y) * (z ? 1.0f : 0.5f);
                int i = this.c;
                if (fAbs > i || fAbs2 > i) {
                    if (z == (fAbs2 > fAbs)) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        return;
                    }
                    if (!z) {
                        x = y;
                    }
                    if (a(iIntValue, x)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    } else {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            }
        }
    }

    private final View getChild() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x000d, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final androidx.viewpager2.a.f getParentViewPager() {
        /*
            r3 = this;
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof android.view.View
            r2 = 0
            if (r1 == 0) goto Lc
            android.view.View r0 = (android.view.View) r0
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 == 0) goto L1e
            boolean r1 = r0 instanceof androidx.viewpager2.a.f
            if (r1 != 0) goto L1e
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto Lc
            android.view.View r0 = (android.view.View) r0
            goto Ld
        L1e:
            boolean r1 = r0 instanceof androidx.viewpager2.a.f
            if (r1 == 0) goto L25
            r2 = r0
            androidx.viewpager2.a.f r2 = (androidx.viewpager2.a.f) r2
        L25:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.reactnativepagerview.e.getParentViewPager():androidx.viewpager2.a.f");
    }

    public final boolean getDidSetInitialIndex() {
        return this.f5159b;
    }

    public final Integer getInitialIndex() {
        return this.a;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        l.e(motionEvent, "e");
        b(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setDidSetInitialIndex(boolean z) {
        this.f5159b = z;
    }

    public final void setInitialIndex(Integer num) {
        this.a = num;
    }
}
