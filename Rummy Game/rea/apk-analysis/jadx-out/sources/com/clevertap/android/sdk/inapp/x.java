package com.clevertap.android.sdk.inapp;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.util.TypedValue;
import android.webkit.WebView;

/* JADX INFO: compiled from: CTInAppWebView.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
class x extends WebView {
    final Point a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2537b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2538e;

    @SuppressLint({"ResourceType"})
    public x(Context context, int i, int i2, int i3, int i4) {
        super(context);
        this.a = new Point();
        this.d = i;
        this.f2537b = i2;
        this.f2538e = i3;
        this.c = i4;
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setHorizontalFadingEdgeEnabled(false);
        setVerticalFadingEdgeEnabled(false);
        setOverScrollMode(2);
        setBackgroundColor(0);
        setId(188293);
    }

    void a() {
        int i = this.d;
        if (i != 0) {
            this.a.x = (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
        } else {
            this.a.x = (int) ((getResources().getDisplayMetrics().widthPixels * this.f2538e) / 100.0f);
        }
        int i2 = this.f2537b;
        if (i2 != 0) {
            this.a.y = (int) TypedValue.applyDimension(1, i2, getResources().getDisplayMetrics());
        } else {
            this.a.y = (int) ((getResources().getDisplayMetrics().heightPixels * this.c) / 100.0f);
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a();
        Point point = this.a;
        setMeasuredDimension(point.x, point.y);
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }
}
