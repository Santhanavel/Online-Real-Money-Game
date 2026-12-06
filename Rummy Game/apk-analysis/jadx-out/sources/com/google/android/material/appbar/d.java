package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.w;

/* JADX INFO: compiled from: ViewOffsetHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class d {
    private final View a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4097b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4098e;
    private boolean f = true;
    private boolean g = true;

    public d(View view) {
        this.a = view;
    }

    void a() {
        View view = this.a;
        w.a0(view, this.d - (view.getTop() - this.f4097b));
        View view2 = this.a;
        w.Z(view2, this.f4098e - (view2.getLeft() - this.c));
    }

    public int b() {
        return this.d;
    }

    void c() {
        this.f4097b = this.a.getTop();
        this.c = this.a.getLeft();
    }

    public boolean d(int i) {
        if (!this.g || this.f4098e == i) {
            return false;
        }
        this.f4098e = i;
        a();
        return true;
    }

    public boolean e(int i) {
        if (!this.f || this.d == i) {
            return false;
        }
        this.d = i;
        a();
        return true;
    }
}
