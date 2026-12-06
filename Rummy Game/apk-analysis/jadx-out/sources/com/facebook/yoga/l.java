package com.facebook.yoga;

import com.facebook.react.views.scroll.ReactScrollViewHelper;

/* JADX INFO: compiled from: YogaValue.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    public final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final YogaUnit f3235b;

    /* JADX INFO: compiled from: YogaValue.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[YogaUnit.values().length];
            a = iArr;
            try {
                iArr[YogaUnit.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[YogaUnit.POINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[YogaUnit.PERCENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[YogaUnit.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        YogaUnit yogaUnit = YogaUnit.UNDEFINED;
        YogaUnit yogaUnit2 = YogaUnit.POINT;
        YogaUnit yogaUnit3 = YogaUnit.AUTO;
    }

    public l(float f, YogaUnit yogaUnit) {
        this.a = f;
        this.f3235b = yogaUnit;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        YogaUnit yogaUnit = this.f3235b;
        if (yogaUnit == lVar.f3235b) {
            return yogaUnit == YogaUnit.UNDEFINED || yogaUnit == YogaUnit.AUTO || Float.compare(this.a, lVar.a) == 0;
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.a) + this.f3235b.intValue();
    }

    public String toString() {
        int i = a.a[this.f3235b.ordinal()];
        if (i == 1) {
            return "undefined";
        }
        if (i == 2) {
            return Float.toString(this.a);
        }
        if (i != 3) {
            if (i == 4) {
                return ReactScrollViewHelper.AUTO;
            }
            throw new IllegalStateException();
        }
        return this.a + "%";
    }

    l(float f, int i) {
        this(f, YogaUnit.fromInt(i));
    }
}
