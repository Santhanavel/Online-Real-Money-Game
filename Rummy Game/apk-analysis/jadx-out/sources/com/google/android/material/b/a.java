package com.google.android.material.b;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.w;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$plurals;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.f;
import com.google.android.material.n.c;
import com.google.android.material.n.d;
import com.google.android.material.q.g;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: BadgeDrawable.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Drawable implements f.b {
    private static final int q = R$style.Widget_MaterialComponents_Badge;
    private static final int r = R$attr.badgeStyle;
    private final WeakReference<Context> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f4099b;
    private final f c;
    private final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f4100e;
    private final float f;
    private final float g;
    private final C0229a h;
    private float i;
    private float j;
    private int k;
    private float l;
    private float m;
    private float n;
    private WeakReference<View> o;
    private WeakReference<ViewGroup> p;

    private a(Context context) {
        this.a = new WeakReference<>(context);
        com.google.android.material.internal.g.c(context);
        Resources resources = context.getResources();
        this.d = new Rect();
        this.f4099b = new g();
        this.f4100e = resources.getDimensionPixelSize(R$dimen.mtrl_badge_radius);
        this.g = resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding);
        this.f = resources.getDimensionPixelSize(R$dimen.mtrl_badge_with_text_radius);
        f fVar = new f(this);
        this.c = fVar;
        fVar.e().setTextAlign(Paint.Align.CENTER);
        this.h = new C0229a(context);
        s(R$style.TextAppearance_MaterialComponents_Badge);
    }

    private void b(Context context, Rect rect, View view) {
        int i = this.h.h;
        if (i == 8388691 || i == 8388693) {
            this.j = rect.bottom;
        } else {
            this.j = rect.top;
        }
        if (i() <= 9) {
            float f = !j() ? this.f4100e : this.f;
            this.l = f;
            this.n = f;
            this.m = f;
        } else {
            float f3 = this.f;
            this.l = f3;
            this.n = f3;
            this.m = (this.c.f(f()) / 2.0f) + this.g;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(j() ? R$dimen.mtrl_badge_text_horizontal_edge_offset : R$dimen.mtrl_badge_horizontal_edge_offset);
        int i2 = this.h.h;
        if (i2 == 8388659 || i2 == 8388691) {
            this.i = w.A(view) == 0 ? (rect.left - this.m) + dimensionPixelSize : (rect.right + this.m) - dimensionPixelSize;
        } else {
            this.i = w.A(view) == 0 ? (rect.right + this.m) - dimensionPixelSize : (rect.left - this.m) + dimensionPixelSize;
        }
    }

    public static a c(Context context) {
        return d(context, null, r, q);
    }

    private static a d(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context);
        aVar.k(context, attributeSet, i, i2);
        return aVar;
    }

    private void e(Canvas canvas) {
        Rect rect = new Rect();
        String strF = f();
        this.c.e().getTextBounds(strF, 0, strF.length(), rect);
        canvas.drawText(strF, this.i, this.j + (rect.height() / 2), this.c.e());
    }

    private String f() {
        if (i() <= this.k) {
            return Integer.toString(i());
        }
        Context context = this.a.get();
        return context == null ? "" : context.getString(R$string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.k), "+");
    }

    private void k(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayK = com.google.android.material.internal.g.k(context, attributeSet, R$styleable.Badge, i, i2, new int[0]);
        p(typedArrayK.getInt(R$styleable.Badge_maxCharacterCount, 4));
        if (typedArrayK.hasValue(R$styleable.Badge_number)) {
            q(typedArrayK.getInt(R$styleable.Badge_number, 0));
        }
        m(l(context, typedArrayK, R$styleable.Badge_backgroundColor));
        if (typedArrayK.hasValue(R$styleable.Badge_badgeTextColor)) {
            o(l(context, typedArrayK, R$styleable.Badge_badgeTextColor));
        }
        n(typedArrayK.getInt(R$styleable.Badge_badgeGravity, 8388661));
        typedArrayK.recycle();
    }

    private static int l(Context context, TypedArray typedArray, int i) {
        return c.a(context, typedArray, i).getDefaultColor();
    }

    private void r(d dVar) {
        Context context;
        if (this.c.d() == dVar || (context = this.a.get()) == null) {
            return;
        }
        this.c.h(dVar, context);
        u();
    }

    private void s(int i) {
        Context context = this.a.get();
        if (context == null) {
            return;
        }
        r(new d(context, i));
    }

    private void u() {
        Context context = this.a.get();
        WeakReference<View> weakReference = this.o;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<ViewGroup> weakReference2 = this.p;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (viewGroup != null || b.a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        b(context, rect2, view);
        b.d(this.d, this.i, this.j, this.m, this.n);
        this.f4099b.S(this.l);
        if (rect.equals(this.d)) {
            return;
        }
        this.f4099b.setBounds(this.d);
    }

    private void v() {
        this.k = ((int) Math.pow(10.0d, ((double) h()) - 1.0d)) - 1;
    }

    @Override // com.google.android.material.internal.f.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f4099b.draw(canvas);
        if (j()) {
            e(canvas);
        }
    }

    public CharSequence g() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!j()) {
            return this.h.f;
        }
        if (this.h.g <= 0 || (context = this.a.get()) == null) {
            return null;
        }
        return context.getResources().getQuantityString(this.h.g, i(), Integer.valueOf(i()));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.h.c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public int h() {
        return this.h.f4102e;
    }

    public int i() {
        if (j()) {
            return this.h.d;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public boolean j() {
        return this.h.d != -1;
    }

    public void m(int i) {
        this.h.a = i;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        if (this.f4099b.w() != colorStateListValueOf) {
            this.f4099b.U(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public void n(int i) {
        if (this.h.h != i) {
            this.h.h = i;
            WeakReference<View> weakReference = this.o;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.o.get();
            WeakReference<ViewGroup> weakReference2 = this.p;
            t(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    public void o(int i) {
        this.h.f4101b = i;
        if (this.c.e().getColor() != i) {
            this.c.e().setColor(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.f.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void p(int i) {
        if (this.h.f4102e != i) {
            this.h.f4102e = i;
            v();
            this.c.i(true);
            u();
            invalidateSelf();
        }
    }

    public void q(int i) {
        int iMax = Math.max(0, i);
        if (this.h.d != iMax) {
            this.h.d = iMax;
            this.c.i(true);
            u();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.h.c = i;
        this.c.e().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void t(View view, ViewGroup viewGroup) {
        this.o = new WeakReference<>(view);
        this.p = new WeakReference<>(viewGroup);
        u();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: com.google.android.material.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BadgeDrawable.java */
    public static final class C0229a implements Parcelable {
        public static final Parcelable.Creator<C0229a> CREATOR = new C0230a();
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4101b;
        private int c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f4102e;
        private CharSequence f;
        private int g;
        private int h;

        /* JADX INFO: renamed from: com.google.android.material.b.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BadgeDrawable.java */
        static class C0230a implements Parcelable.Creator<C0229a> {
            C0230a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0229a createFromParcel(Parcel parcel) {
                return new C0229a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0229a[] newArray(int i) {
                return new C0229a[i];
            }
        }

        public C0229a(Context context) {
            this.c = 255;
            this.d = -1;
            this.f4101b = new d(context, R$style.TextAppearance_MaterialComponents_Badge).f4199b.getDefaultColor();
            this.f = context.getString(R$string.mtrl_badge_numberless_content_description);
            this.g = R$plurals.mtrl_badge_content_description;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.f4101b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.f4102e);
            parcel.writeString(this.f.toString());
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
        }

        protected C0229a(Parcel parcel) {
            this.c = 255;
            this.d = -1;
            this.a = parcel.readInt();
            this.f4101b = parcel.readInt();
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            this.f4102e = parcel.readInt();
            this.f = parcel.readString();
            this.g = parcel.readInt();
            this.h = parcel.readInt();
        }
    }
}
