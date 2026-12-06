package com.facebook.yoga;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@p1.b.i.a.a
public abstract class YogaNodeJNIBase extends i implements Cloneable {
    private YogaNodeJNIBase a;

    @p1.b.i.a.a
    private float[] arr;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<YogaNodeJNIBase> f3233b;
    private g c;
    private com.facebook.yoga.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected long f3234e;
    private Object f;
    private boolean g;

    @p1.b.i.a.a
    private int mLayoutDirection;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[YogaEdge.values().length];
            a = iArr;
            try {
                iArr[YogaEdge.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[YogaEdge.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[YogaEdge.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[YogaEdge.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[YogaEdge.START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[YogaEdge.END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.g = true;
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.f3234e = j;
    }

    @p1.b.i.a.a
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List<YogaNodeJNIBase> list = this.f3233b;
        if (list == null) {
            throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
        }
        list.remove(i);
        this.f3233b.add(i, yogaNodeJNIBase);
        yogaNodeJNIBase.a = this;
        return yogaNodeJNIBase.f3234e;
    }

    private void t0(i iVar) {
        Object objU0 = u0();
        if (objU0 instanceof i.a) {
            ((i.a) objU0).a(this, iVar);
        }
    }

    private static l w0(long j) {
        return new l(Float.intBitsToFloat((int) j), (int) (j >> 32));
    }

    @Override // com.facebook.yoga.i
    public void A(Object obj) {
        this.f = obj;
    }

    @Override // com.facebook.yoga.i
    public void B(YogaDirection yogaDirection) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.f3234e, yogaDirection.intValue());
    }

    @Override // com.facebook.yoga.i
    public void C(YogaDisplay yogaDisplay) {
        YogaNative.jni_YGNodeStyleSetDisplayJNI(this.f3234e, yogaDisplay.intValue());
    }

    @Override // com.facebook.yoga.i
    public void D(float f) {
        YogaNative.jni_YGNodeStyleSetFlexJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void E(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void I() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.f3234e);
    }

    @Override // com.facebook.yoga.i
    public void J(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisPercentJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void K(YogaFlexDirection yogaFlexDirection) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.f3234e, yogaFlexDirection.intValue());
    }

    @Override // com.facebook.yoga.i
    public void M(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void N(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void O(float f) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void P() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.f3234e);
    }

    @Override // com.facebook.yoga.i
    public void Q(float f) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void R(YogaJustify yogaJustify) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.f3234e, yogaJustify.intValue());
    }

    @Override // com.facebook.yoga.i
    public void S(YogaEdge yogaEdge, float f) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.f3234e, yogaEdge.intValue(), f);
    }

    @Override // com.facebook.yoga.i
    public void U(YogaEdge yogaEdge) {
        YogaNative.jni_YGNodeStyleSetMarginAutoJNI(this.f3234e, yogaEdge.intValue());
    }

    @Override // com.facebook.yoga.i
    public void V(YogaEdge yogaEdge, float f) {
        YogaNative.jni_YGNodeStyleSetMarginPercentJNI(this.f3234e, yogaEdge.intValue(), f);
    }

    @Override // com.facebook.yoga.i
    public void W(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void X(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightPercentJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void Y(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void Z(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthPercentJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void a(i iVar, int i) {
        if (iVar instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) iVar;
            if (yogaNodeJNIBase.a != null) {
                throw new IllegalStateException("Child already has a parent, it must be removed first.");
            }
            if (this.f3233b == null) {
                this.f3233b = new ArrayList(4);
            }
            this.f3233b.add(i, yogaNodeJNIBase);
            yogaNodeJNIBase.a = this;
            YogaNative.jni_YGNodeInsertChildJNI(this.f3234e, yogaNodeJNIBase.f3234e, i);
        }
    }

    @Override // com.facebook.yoga.i
    public void b(float f, float f3) {
        t0(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i = 0; i < arrayList.size(); i++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.f3233b;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.t0(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].f3234e;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.f3234e, f, f3, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.facebook.yoga.i
    public void b0(g gVar) {
        this.c = gVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.f3234e, gVar != null);
    }

    @p1.b.i.a.a
    public final float baseline(float f, float f3) {
        return this.d.a(this, f, f3);
    }

    @Override // com.facebook.yoga.i
    public void c() {
        YogaNative.jni_YGNodeMarkDirtyJNI(this.f3234e);
    }

    @Override // com.facebook.yoga.i
    public void c0(float f) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public float d() {
        return YogaNative.jni_YGNodeStyleGetFlexJNI(this.f3234e);
    }

    @Override // com.facebook.yoga.i
    public void d0(float f) {
        YogaNative.jni_YGNodeStyleSetMinHeightPercentJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public l e() {
        return w0(YogaNative.jni_YGNodeStyleGetHeightJNI(this.f3234e));
    }

    @Override // com.facebook.yoga.i
    public void e0(float f) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public YogaDirection f() {
        float[] fArr = this.arr;
        return YogaDirection.fromInt(fArr != null ? (int) fArr[5] : this.mLayoutDirection);
    }

    @Override // com.facebook.yoga.i
    public void f0(float f) {
        YogaNative.jni_YGNodeStyleSetMinWidthPercentJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public float g() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.i
    public void g0(YogaOverflow yogaOverflow) {
        YogaNative.jni_YGNodeStyleSetOverflowJNI(this.f3234e, yogaOverflow.intValue());
    }

    @Override // com.facebook.yoga.i
    public float h(YogaEdge yogaEdge) {
        float[] fArr = this.arr;
        if (fArr == null) {
            return 0.0f;
        }
        if ((((int) fArr[0]) & 2) != 2) {
            return 0.0f;
        }
        int i = 10 - ((((int) fArr[0]) & 1) != 1 ? 4 : 0);
        switch (a.a[yogaEdge.ordinal()]) {
            case 1:
                return this.arr[i];
            case 2:
                return this.arr[i + 1];
            case 3:
                return this.arr[i + 2];
            case 4:
                return this.arr[i + 3];
            case 5:
                return f() == YogaDirection.RTL ? this.arr[i + 2] : this.arr[i];
            case 6:
                return f() == YogaDirection.RTL ? this.arr[i] : this.arr[i + 2];
            default:
                throw new IllegalArgumentException("Cannot get layout paddings of multi-edge shorthands");
        }
    }

    @Override // com.facebook.yoga.i
    public void h0(YogaEdge yogaEdge, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.f3234e, yogaEdge.intValue(), f);
    }

    @Override // com.facebook.yoga.i
    public float i() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.i
    public float j() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.i
    public float k() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.facebook.yoga.i
    public void k0(YogaEdge yogaEdge, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingPercentJNI(this.f3234e, yogaEdge.intValue(), f);
    }

    @Override // com.facebook.yoga.i
    public l l(YogaEdge yogaEdge) {
        return w0(YogaNative.jni_YGNodeStyleGetPaddingJNI(this.f3234e, yogaEdge.intValue()));
    }

    @Override // com.facebook.yoga.i
    public void l0(YogaEdge yogaEdge, float f) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.f3234e, yogaEdge.intValue(), f);
    }

    @Override // com.facebook.yoga.i
    public l m() {
        return w0(YogaNative.jni_YGNodeStyleGetWidthJNI(this.f3234e));
    }

    @p1.b.i.a.a
    public final long measure(float f, int i, float f3, int i2) {
        if (p()) {
            return this.c.measure(this, f, YogaMeasureMode.fromInt(i), f3, YogaMeasureMode.fromInt(i2));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.facebook.yoga.i
    public boolean n() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return (((int) fArr[0]) & 16) == 16;
        }
        return this.g;
    }

    @Override // com.facebook.yoga.i
    public void n0(YogaEdge yogaEdge, float f) {
        YogaNative.jni_YGNodeStyleSetPositionPercentJNI(this.f3234e, yogaEdge.intValue(), f);
    }

    @Override // com.facebook.yoga.i
    public boolean o() {
        return YogaNative.jni_YGNodeIsDirtyJNI(this.f3234e);
    }

    @Override // com.facebook.yoga.i
    public void o0(YogaPositionType yogaPositionType) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.f3234e, yogaPositionType.intValue());
    }

    @Override // com.facebook.yoga.i
    public boolean p() {
        return this.c != null;
    }

    @Override // com.facebook.yoga.i
    public void p0(float f) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void q() {
        float[] fArr = this.arr;
        if (fArr != null) {
            fArr[0] = ((int) fArr[0]) & (-17);
        }
        this.g = false;
    }

    @Override // com.facebook.yoga.i
    public void q0() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.f3234e);
    }

    @Override // com.facebook.yoga.i
    public void r0(float f) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void s() {
        this.c = null;
        this.d = null;
        this.f = null;
        this.arr = null;
        this.g = true;
        this.mLayoutDirection = 0;
        YogaNative.jni_YGNodeResetJNI(this.f3234e);
    }

    @Override // com.facebook.yoga.i
    public void s0(YogaWrap yogaWrap) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.f3234e, yogaWrap.intValue());
    }

    @Override // com.facebook.yoga.i
    public void t(YogaAlign yogaAlign) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.f3234e, yogaAlign.intValue());
    }

    @Override // com.facebook.yoga.i
    public void u(YogaAlign yogaAlign) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.f3234e, yogaAlign.intValue());
    }

    public Object u0() {
        return this.f;
    }

    @Override // com.facebook.yoga.i
    public void v(YogaAlign yogaAlign) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.f3234e, yogaAlign.intValue());
    }

    @Override // com.facebook.yoga.i
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public YogaNodeJNIBase r(int i) {
        List<YogaNodeJNIBase> list = this.f3233b;
        if (list == null) {
            throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
        }
        YogaNodeJNIBase yogaNodeJNIBaseRemove = list.remove(i);
        yogaNodeJNIBaseRemove.a = null;
        YogaNative.jni_YGNodeRemoveChildJNI(this.f3234e, yogaNodeJNIBaseRemove.f3234e);
        return yogaNodeJNIBaseRemove;
    }

    @Override // com.facebook.yoga.i
    public void x(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.f3234e, f);
    }

    @Override // com.facebook.yoga.i
    public void y(com.facebook.yoga.a aVar) {
        this.d = aVar;
        YogaNative.jni_YGNodeSetHasBaselineFuncJNI(this.f3234e, aVar != null);
    }

    @Override // com.facebook.yoga.i
    public void z(YogaEdge yogaEdge, float f) {
        YogaNative.jni_YGNodeStyleSetBorderJNI(this.f3234e, yogaEdge.intValue(), f);
    }

    YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    YogaNodeJNIBase(b bVar) {
        this(YogaNative.jni_YGNodeNewWithConfigJNI(((d) bVar).a));
    }
}
