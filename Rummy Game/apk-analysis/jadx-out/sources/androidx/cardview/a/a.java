package androidx.cardview.a;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: CardView.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends FrameLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f f1114e;
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1115b;
    final Rect c;
    private final e d;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            f1114e = new c();
        } else if (i >= 17) {
            f1114e = new b();
        } else {
            f1114e = new d();
        }
        f1114e.h();
    }

    public ColorStateList getCardBackgroundColor() {
        return f1114e.g(this.d);
    }

    public float getCardElevation() {
        return f1114e.b(this.d);
    }

    public int getContentPaddingBottom() {
        return this.c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.c.left;
    }

    public int getContentPaddingRight() {
        return this.c.right;
    }

    public int getContentPaddingTop() {
        return this.c.top;
    }

    public float getMaxCardElevation() {
        return f1114e.f(this.d);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1115b;
    }

    public float getRadius() {
        return f1114e.c(this.d);
    }

    public boolean getUseCompatPadding() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (f1114e instanceof c) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f1114e.j(this.d)), View.MeasureSpec.getSize(i)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(f1114e.i(this.d)), View.MeasureSpec.getSize(i2)), mode2);
        }
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        f1114e.l(this.d, ColorStateList.valueOf(i));
    }

    public void setCardElevation(float f) {
        f1114e.e(this.d, f);
    }

    public void setMaxCardElevation(float f) {
        f1114e.m(this.d, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f1115b) {
            this.f1115b = z;
            f1114e.k(this.d);
        }
    }

    public void setRadius(float f) {
        f1114e.a(this.d, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.a != z) {
            this.a = z;
            f1114e.d(this.d);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f1114e.l(this.d, colorStateList);
    }
}
