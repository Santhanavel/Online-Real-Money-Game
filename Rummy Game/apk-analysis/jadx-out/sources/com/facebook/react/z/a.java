package com.facebook.react.z;

import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: compiled from: JSResponderHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements b {
    private volatile int a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewParent f3216b;

    private void c() {
        ViewParent viewParent = this.f3216b;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(false);
            this.f3216b = null;
        }
    }

    @Override // com.facebook.react.z.b
    public boolean a(ViewGroup viewGroup, MotionEvent motionEvent) {
        int i = this.a;
        return (i == -1 || motionEvent.getAction() == 1 || viewGroup.getId() != i) ? false : true;
    }

    public void b() {
        this.a = -1;
        c();
    }

    public void d(int i, ViewParent viewParent) {
        this.a = i;
        c();
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(true);
            this.f3216b = viewParent;
        }
    }
}
