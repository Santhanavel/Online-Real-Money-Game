package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: TintTypedArray.java */
/* JADX INFO: loaded from: classes.dex */
public class x0 {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TypedArray f1099b;
    private TypedValue c;

    private x0(Context context, TypedArray typedArray) {
        this.a = context;
        this.f1099b = typedArray;
    }

    public static x0 t(Context context, int i, int[] iArr) {
        return new x0(context, context.obtainStyledAttributes(i, iArr));
    }

    public static x0 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new x0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static x0 v(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new x0(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean a(int i, boolean z) {
        return this.f1099b.getBoolean(i, z);
    }

    public int b(int i, int i2) {
        return this.f1099b.getColor(i, i2);
    }

    public ColorStateList c(int i) {
        int resourceId;
        ColorStateList colorStateListC;
        return (!this.f1099b.hasValue(i) || (resourceId = this.f1099b.getResourceId(i, 0)) == 0 || (colorStateListC = androidx.appcompat.a.a.a.c(this.a, resourceId)) == null) ? this.f1099b.getColorStateList(i) : colorStateListC;
    }

    public float d(int i, float f) {
        return this.f1099b.getDimension(i, f);
    }

    public int e(int i, int i2) {
        return this.f1099b.getDimensionPixelOffset(i, i2);
    }

    public int f(int i, int i2) {
        return this.f1099b.getDimensionPixelSize(i, i2);
    }

    public Drawable g(int i) {
        int resourceId;
        return (!this.f1099b.hasValue(i) || (resourceId = this.f1099b.getResourceId(i, 0)) == 0) ? this.f1099b.getDrawable(i) : androidx.appcompat.a.a.a.d(this.a, resourceId);
    }

    public Drawable h(int i) {
        int resourceId;
        if (!this.f1099b.hasValue(i) || (resourceId = this.f1099b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return j.b().d(this.a, resourceId, true);
    }

    public float i(int i, float f) {
        return this.f1099b.getFloat(i, f);
    }

    public Typeface j(int i, int i2, androidx.core.content.f.f.c cVar) {
        int resourceId = this.f1099b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.c == null) {
            this.c = new TypedValue();
        }
        return androidx.core.content.f.f.g(this.a, resourceId, this.c, i2, cVar);
    }

    public int k(int i, int i2) {
        return this.f1099b.getInt(i, i2);
    }

    public int l(int i, int i2) {
        return this.f1099b.getInteger(i, i2);
    }

    public int m(int i, int i2) {
        return this.f1099b.getLayoutDimension(i, i2);
    }

    public int n(int i, int i2) {
        return this.f1099b.getResourceId(i, i2);
    }

    public String o(int i) {
        return this.f1099b.getString(i);
    }

    public CharSequence p(int i) {
        return this.f1099b.getText(i);
    }

    public CharSequence[] q(int i) {
        return this.f1099b.getTextArray(i);
    }

    public TypedArray r() {
        return this.f1099b;
    }

    public boolean s(int i) {
        return this.f1099b.hasValue(i);
    }

    public void w() {
        this.f1099b.recycle();
    }
}
