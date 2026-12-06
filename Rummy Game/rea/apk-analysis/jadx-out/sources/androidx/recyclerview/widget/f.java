package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: LayoutState.java */
/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1545b;
    int c;
    int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f1546e;
    boolean h;
    boolean i;
    boolean a = true;
    int f = 0;
    int g = 0;

    f() {
    }

    boolean a(RecyclerView.a0 a0Var) {
        int i = this.c;
        return i >= 0 && i < a0Var.b();
    }

    View b(RecyclerView.v vVar) {
        View viewO = vVar.o(this.c);
        this.c += this.d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f1545b + ", mCurrentPosition=" + this.c + ", mItemDirection=" + this.d + ", mLayoutDirection=" + this.f1546e + ", mStartLine=" + this.f + ", mEndLine=" + this.g + '}';
    }
}
