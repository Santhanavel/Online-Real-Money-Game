package androidx.appcompat.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: classes.dex */
class o0 {
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1074b = 0;
    private int c = RecyclerView.UNDEFINED_DURATION;
    private int d = RecyclerView.UNDEFINED_DURATION;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1075e = 0;
    private int f = 0;
    private boolean g = false;
    private boolean h = false;

    o0() {
    }

    public int a() {
        return this.g ? this.a : this.f1074b;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.f1074b;
    }

    public int d() {
        return this.g ? this.f1074b : this.a;
    }

    public void e(int i, int i2) {
        this.h = false;
        if (i != Integer.MIN_VALUE) {
            this.f1075e = i;
            this.a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f = i2;
            this.f1074b = i2;
        }
    }

    public void f(boolean z) {
        if (z == this.g) {
            return;
        }
        this.g = z;
        if (!this.h) {
            this.a = this.f1075e;
            this.f1074b = this.f;
            return;
        }
        if (z) {
            int i = this.d;
            if (i == Integer.MIN_VALUE) {
                i = this.f1075e;
            }
            this.a = i;
            int i2 = this.c;
            if (i2 == Integer.MIN_VALUE) {
                i2 = this.f;
            }
            this.f1074b = i2;
            return;
        }
        int i3 = this.c;
        if (i3 == Integer.MIN_VALUE) {
            i3 = this.f1075e;
        }
        this.a = i3;
        int i4 = this.d;
        if (i4 == Integer.MIN_VALUE) {
            i4 = this.f;
        }
        this.f1074b = i4;
    }

    public void g(int i, int i2) {
        this.c = i;
        this.d = i2;
        this.h = true;
        if (this.g) {
            if (i2 != Integer.MIN_VALUE) {
                this.a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f1074b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f1074b = i2;
        }
    }
}
