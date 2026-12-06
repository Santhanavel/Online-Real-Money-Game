package com.facebook.drawee.generic;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import com.facebook.drawee.R$styleable;
import com.facebook.drawee.drawable.p;

/* JADX INFO: compiled from: GenericDraweeHierarchyInflater.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static Drawable a(Context context, TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getResources().getDrawable(resourceId);
    }

    private static RoundingParams b(b bVar) {
        if (bVar.s() == null) {
            bVar.J(new RoundingParams());
        }
        return bVar.s();
    }

    private static p.b c(TypedArray typedArray, int i) {
        switch (typedArray.getInt(i, -2)) {
            case -1:
                return null;
            case 0:
                return p.b.a;
            case 1:
                return p.b.f2758b;
            case 2:
                return p.b.c;
            case 3:
                return p.b.d;
            case 4:
                return p.b.f2759e;
            case 5:
                return p.b.f;
            case 6:
                return p.b.g;
            case 7:
                return p.b.h;
            case 8:
                return p.b.i;
            default:
                throw new RuntimeException("XML attribute not specified!");
        }
    }

    public static b d(Context context, AttributeSet attributeSet) throws Throwable {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("GenericDraweeHierarchyBuilder#inflateBuilder");
        }
        b bVar = new b(context.getResources());
        e(bVar, context, attributeSet);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:133:0x01e7 A[PHI: r1 r2 r3
  0x01e7: PHI (r1v17 boolean) = (r1v13 boolean), (r1v22 boolean) binds: [B:132:0x01e5, B:117:0x01cb] A[DONT_GENERATE, DONT_INLINE]
  0x01e7: PHI (r2v14 boolean) = (r2v11 boolean), (r2v17 boolean) binds: [B:132:0x01e5, B:117:0x01cb] A[DONT_GENERATE, DONT_INLINE]
  0x01e7: PHI (r3v9 boolean) = (r3v6 boolean), (r3v11 boolean) binds: [B:132:0x01e5, B:117:0x01cb] A[DONT_GENERATE, DONT_INLINE]] */
    public static b e(b bVar, Context context, AttributeSet attributeSet) throws Throwable {
        boolean z;
        int i;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Context context2 = context;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.GenericDraweeHierarchy);
            try {
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                boolean z6 = true;
                int integer = 0;
                int i3 = 0;
                boolean z7 = true;
                boolean z8 = true;
                boolean z9 = true;
                boolean z10 = true;
                boolean z11 = true;
                boolean z12 = true;
                boolean z13 = true;
                int dimensionPixelSize = 0;
                while (i3 < indexCount) {
                    try {
                        int index = typedArrayObtainStyledAttributes.getIndex(i3);
                        if (index == R$styleable.GenericDraweeHierarchy_actualImageScaleType) {
                            bVar.v(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_placeholderImage) {
                            bVar.C(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_pressedStateOverlayImage) {
                            bVar.E(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_progressBarImage) {
                            bVar.F(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_fadeDuration) {
                            bVar.y(typedArrayObtainStyledAttributes.getInt(index, 0));
                        } else if (index == R$styleable.GenericDraweeHierarchy_viewAspectRatio) {
                            bVar.x(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                        } else if (index == R$styleable.GenericDraweeHierarchy_placeholderImageScaleType) {
                            bVar.D(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_retryImage) {
                            bVar.H(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_retryImageScaleType) {
                            bVar.I(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_failureImage) {
                            bVar.z(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_failureImageScaleType) {
                            bVar.A(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_progressBarImageScaleType) {
                            bVar.G(c(typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_progressBarAutoRotateInterval) {
                            integer = typedArrayObtainStyledAttributes.getInteger(index, integer);
                        } else if (index == R$styleable.GenericDraweeHierarchy_backgroundImage) {
                            bVar.w(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_overlayImage) {
                            bVar.B(a(context2, typedArrayObtainStyledAttributes, index));
                        } else if (index == R$styleable.GenericDraweeHierarchy_roundAsCircle) {
                            b(bVar).s(typedArrayObtainStyledAttributes.getBoolean(index, false));
                        } else if (index == R$styleable.GenericDraweeHierarchy_roundedCornerRadius) {
                            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dimensionPixelSize);
                        } else {
                            int i4 = dimensionPixelSize;
                            if (index == R$styleable.GenericDraweeHierarchy_roundTopLeft) {
                                z7 = typedArrayObtainStyledAttributes.getBoolean(index, z7);
                            } else if (index == R$styleable.GenericDraweeHierarchy_roundTopRight) {
                                z9 = typedArrayObtainStyledAttributes.getBoolean(index, z9);
                            } else if (index == R$styleable.GenericDraweeHierarchy_roundBottomLeft) {
                                z13 = typedArrayObtainStyledAttributes.getBoolean(index, z13);
                            } else if (index == R$styleable.GenericDraweeHierarchy_roundBottomRight) {
                                z11 = typedArrayObtainStyledAttributes.getBoolean(index, z11);
                            } else if (index == R$styleable.GenericDraweeHierarchy_roundTopStart) {
                                z8 = typedArrayObtainStyledAttributes.getBoolean(index, z8);
                            } else if (index == R$styleable.GenericDraweeHierarchy_roundTopEnd) {
                                z10 = typedArrayObtainStyledAttributes.getBoolean(index, z10);
                            } else if (index == R$styleable.GenericDraweeHierarchy_roundBottomStart) {
                                z6 = typedArrayObtainStyledAttributes.getBoolean(index, z6);
                            } else {
                                if (index == R$styleable.GenericDraweeHierarchy_roundBottomEnd) {
                                    z12 = typedArrayObtainStyledAttributes.getBoolean(index, z12);
                                } else if (index == R$styleable.GenericDraweeHierarchy_roundWithOverlayColor) {
                                    dimensionPixelSize = i4;
                                    b(bVar).q(typedArrayObtainStyledAttributes.getColor(index, 0));
                                } else {
                                    dimensionPixelSize = i4;
                                    if (index == R$styleable.GenericDraweeHierarchy_roundingBorderWidth) {
                                        b(bVar).n(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                                    } else if (index == R$styleable.GenericDraweeHierarchy_roundingBorderColor) {
                                        b(bVar).m(typedArrayObtainStyledAttributes.getColor(index, 0));
                                    } else if (index == R$styleable.GenericDraweeHierarchy_roundingBorderPadding) {
                                        b(bVar).r(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                                    }
                                }
                                i3++;
                                context2 = context;
                            }
                            dimensionPixelSize = i4;
                        }
                        i3++;
                        context2 = context;
                    } catch (Throwable th) {
                        th = th;
                        typedArrayObtainStyledAttributes.recycle();
                        if (Build.VERSION.SDK_INT >= 17) {
                            context.getResources().getConfiguration().getLayoutDirection();
                        }
                        throw th;
                    }
                }
                boolean z14 = false;
                typedArrayObtainStyledAttributes.recycle();
                if (Build.VERSION.SDK_INT < 17 || context.getResources().getConfiguration().getLayoutDirection() != 1) {
                    z5 = z7 && z8;
                    z = z9 && z10;
                    z2 = z11 && z12;
                    if (z13 && z6) {
                        z14 = true;
                    }
                } else {
                    z5 = z7 && z10;
                    z = z9 && z8;
                    z2 = z11 && z6;
                    if (z13 && z12) {
                        z14 = true;
                    }
                }
                z3 = z5;
                i2 = dimensionPixelSize;
                int i5 = integer;
                z4 = z14;
                i = i5;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            z = true;
            i = 0;
            i2 = 0;
            z2 = true;
            z3 = true;
            z4 = true;
        }
        if (bVar.n() != null && i > 0) {
            bVar.F(new com.facebook.drawee.drawable.b(bVar.n(), i));
        }
        if (i2 > 0) {
            b(bVar).o(z3 ? i2 : 0.0f, z ? i2 : 0.0f, z2 ? i2 : 0.0f, z4 ? i2 : 0.0f);
        }
        return bVar;
    }
}
