package com.facebook.react.uimanager;

import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaDirection;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaWrap;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: ReactShadowNodeImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class x implements w<x> {
    private static final com.facebook.yoga.b sYogaConfig = z.a();
    private ArrayList<x> mChildren;
    private Integer mHeightMeasureSpec;
    private boolean mIsLayoutOnly;
    private x mLayoutParent;
    private ArrayList<x> mNativeChildren;
    private x mNativeParent;
    private x mParent;
    private int mReactTag;
    private int mRootTag;
    private int mScreenHeight;
    private int mScreenWidth;
    private int mScreenX;
    private int mScreenY;
    private boolean mShouldNotifyOnLayout;
    private g0 mThemedContext;
    private String mViewClassName;
    private Integer mWidthMeasureSpec;
    private com.facebook.yoga.i mYogaNode;
    private boolean mNodeUpdated = true;
    private int mTotalNativeChildren = 0;
    private final float[] mPadding = new float[9];
    private final boolean[] mPaddingIsPercent = new boolean[9];
    private final e0 mDefaultPadding = new e0(0.0f);

    public x() {
        if (isVirtual()) {
            this.mYogaNode = null;
            return;
        }
        com.facebook.yoga.i iVarB = a1.a().b();
        iVarB = iVarB == null ? com.facebook.yoga.j.a(sYogaConfig) : iVarB;
        this.mYogaNode = iVarB;
        iVarB.A(this);
        Arrays.fill(this.mPadding, Float.NaN);
    }

    private void getHierarchyInfoWithIndentation(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" view='");
        sb.append(getViewClass());
        sb.append("' tag=");
        sb.append(getReactTag());
        if (this.mYogaNode != null) {
            sb.append(" layout='x:");
            sb.append(getScreenX());
            sb.append(" y:");
            sb.append(getScreenY());
            sb.append(" w:");
            sb.append(getLayoutWidth());
            sb.append(" h:");
            sb.append(getLayoutHeight());
            sb.append("'");
        } else {
            sb.append("(virtual node)");
        }
        sb.append(">\n");
        if (getChildCount() == 0) {
            return;
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            getChildAt(i3).getHierarchyInfoWithIndentation(sb, i + 1);
        }
    }

    private int getTotalNativeNodeContributionToParent() {
        NativeKind nativeKind = getNativeKind();
        if (nativeKind == NativeKind.NONE) {
            return this.mTotalNativeChildren;
        }
        if (nativeKind == NativeKind.LEAF) {
            return 1 + this.mTotalNativeChildren;
        }
        return 1;
    }

    private void updateNativeChildrenCountInParent(int i) {
        if (getNativeKind() != NativeKind.PARENT) {
            for (x parent = getParent(); parent != null; parent = parent.getParent()) {
                parent.mTotalNativeChildren += i;
                if (parent.getNativeKind() == NativeKind.PARENT) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    private void updatePadding() {
        for (int i = 0; i <= 8; i++) {
            if (i == 0 || i == 2 || i == 4 || i == 5) {
                if (com.facebook.yoga.f.a(this.mPadding[i]) && com.facebook.yoga.f.a(this.mPadding[6]) && com.facebook.yoga.f.a(this.mPadding[8])) {
                    this.mYogaNode.h0(YogaEdge.fromInt(i), this.mDefaultPadding.b(i));
                } else if (this.mPaddingIsPercent[i]) {
                    this.mYogaNode.k0(YogaEdge.fromInt(i), this.mPadding[i]);
                } else {
                    this.mYogaNode.h0(YogaEdge.fromInt(i), this.mPadding[i]);
                }
            } else if (i == 1 || i == 3) {
                if (com.facebook.yoga.f.a(this.mPadding[i]) && com.facebook.yoga.f.a(this.mPadding[7]) && com.facebook.yoga.f.a(this.mPadding[8])) {
                    this.mYogaNode.h0(YogaEdge.fromInt(i), this.mDefaultPadding.b(i));
                } else if (this.mPaddingIsPercent[i]) {
                    this.mYogaNode.k0(YogaEdge.fromInt(i), this.mPadding[i]);
                } else {
                    this.mYogaNode.h0(YogaEdge.fromInt(i), this.mPadding[i]);
                }
            } else if (com.facebook.yoga.f.a(this.mPadding[i])) {
                this.mYogaNode.h0(YogaEdge.fromInt(i), this.mDefaultPadding.b(i));
            } else if (this.mPaddingIsPercent[i]) {
                this.mYogaNode.k0(YogaEdge.fromInt(i), this.mPadding[i]);
            } else {
                this.mYogaNode.h0(YogaEdge.fromInt(i), this.mPadding[i]);
            }
        }
    }

    @Override // com.facebook.react.uimanager.w
    public void calculateLayout() {
        calculateLayout(Float.NaN, Float.NaN);
    }

    @Override // com.facebook.react.uimanager.w
    public Iterable<? extends w> calculateLayoutOnChildren() {
        if (isVirtualAnchor()) {
            return null;
        }
        return this.mChildren;
    }

    @Override // com.facebook.react.uimanager.w
    public void dirty() {
        if (!isVirtual()) {
            this.mYogaNode.c();
        } else if (getParent() != null) {
            getParent().dirty();
        }
    }

    @Override // com.facebook.react.uimanager.w
    public boolean dispatchUpdates(float f, float f3, r0 r0Var, m mVar) {
        if (this.mNodeUpdated) {
            onCollectExtraUpdates(r0Var);
        }
        boolean z = false;
        if (hasNewLayout()) {
            float layoutX = getLayoutX();
            float layoutY = getLayoutY();
            float f4 = f + layoutX;
            int iRound = Math.round(f4);
            float f5 = f3 + layoutY;
            int iRound2 = Math.round(f5);
            int iRound3 = Math.round(f4 + getLayoutWidth());
            int iRound4 = Math.round(f5 + getLayoutHeight());
            int iRound5 = Math.round(layoutX);
            int iRound6 = Math.round(layoutY);
            int i = iRound3 - iRound;
            int i2 = iRound4 - iRound2;
            z = (iRound5 == this.mScreenX && iRound6 == this.mScreenY && i == this.mScreenWidth && i2 == this.mScreenHeight) ? false : true;
            this.mScreenX = iRound5;
            this.mScreenY = iRound6;
            this.mScreenWidth = i;
            this.mScreenHeight = i2;
            if (z) {
                if (mVar != null) {
                    mVar.l(this);
                } else {
                    r0Var.S(getParent().getReactTag(), getReactTag(), getScreenX(), getScreenY(), getScreenWidth(), getScreenHeight());
                }
            }
        }
        return z;
    }

    @Override // com.facebook.react.uimanager.w
    public void dispose() {
        com.facebook.yoga.i iVar = this.mYogaNode;
        if (iVar != null) {
            iVar.s();
            a1.a().a(this.mYogaNode);
        }
    }

    @Override // com.facebook.react.uimanager.w
    public final int getChildCount() {
        ArrayList<x> arrayList = this.mChildren;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public float getFlex() {
        return this.mYogaNode.d();
    }

    @Override // com.facebook.react.uimanager.w
    public Integer getHeightMeasureSpec() {
        return this.mHeightMeasureSpec;
    }

    public String getHierarchyInfo() {
        StringBuilder sb = new StringBuilder();
        getHierarchyInfoWithIndentation(sb, 0);
        return sb.toString();
    }

    public final YogaDirection getLayoutDirection() {
        return this.mYogaNode.f();
    }

    @Override // com.facebook.react.uimanager.w
    public final float getLayoutHeight() {
        return this.mYogaNode.g();
    }

    @Override // com.facebook.react.uimanager.w
    public final float getLayoutWidth() {
        return this.mYogaNode.i();
    }

    @Override // com.facebook.react.uimanager.w
    public final float getLayoutX() {
        return this.mYogaNode.j();
    }

    @Override // com.facebook.react.uimanager.w
    public final float getLayoutY() {
        return this.mYogaNode.k();
    }

    @Override // com.facebook.react.uimanager.w
    public final int getNativeChildCount() {
        ArrayList<x> arrayList = this.mNativeChildren;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // com.facebook.react.uimanager.w
    public NativeKind getNativeKind() {
        if (isVirtual() || isLayoutOnly()) {
            return NativeKind.NONE;
        }
        return hoistNativeChildren() ? NativeKind.LEAF : NativeKind.PARENT;
    }

    public final float getPadding(int i) {
        return this.mYogaNode.h(YogaEdge.fromInt(i));
    }

    @Override // com.facebook.react.uimanager.w
    public final int getReactTag() {
        return this.mReactTag;
    }

    @Override // com.facebook.react.uimanager.w
    public final int getRootTag() {
        com.facebook.infer.annotation.a.a(this.mRootTag != 0);
        return this.mRootTag;
    }

    @Override // com.facebook.react.uimanager.w
    public int getScreenHeight() {
        return this.mScreenHeight;
    }

    @Override // com.facebook.react.uimanager.w
    public int getScreenWidth() {
        return this.mScreenWidth;
    }

    @Override // com.facebook.react.uimanager.w
    public int getScreenX() {
        return this.mScreenX;
    }

    @Override // com.facebook.react.uimanager.w
    public int getScreenY() {
        return this.mScreenY;
    }

    @Override // com.facebook.react.uimanager.w
    public final com.facebook.yoga.l getStyleHeight() {
        return this.mYogaNode.e();
    }

    public final com.facebook.yoga.l getStylePadding(int i) {
        return this.mYogaNode.l(YogaEdge.fromInt(i));
    }

    @Override // com.facebook.react.uimanager.w
    public final com.facebook.yoga.l getStyleWidth() {
        return this.mYogaNode.m();
    }

    @Override // com.facebook.react.uimanager.w
    public final g0 getThemedContext() {
        g0 g0Var = this.mThemedContext;
        com.facebook.infer.annotation.a.c(g0Var);
        return g0Var;
    }

    public final int getTotalNativeChildren() {
        return this.mTotalNativeChildren;
    }

    @Override // com.facebook.react.uimanager.w
    public final String getViewClass() {
        String str = this.mViewClassName;
        com.facebook.infer.annotation.a.c(str);
        return str;
    }

    @Override // com.facebook.react.uimanager.w
    public Integer getWidthMeasureSpec() {
        return this.mWidthMeasureSpec;
    }

    public final boolean hasNewLayout() {
        com.facebook.yoga.i iVar = this.mYogaNode;
        return iVar != null && iVar.n();
    }

    public final boolean hasUnseenUpdates() {
        return this.mNodeUpdated;
    }

    @Override // com.facebook.react.uimanager.w
    public final boolean hasUpdates() {
        return this.mNodeUpdated || hasNewLayout() || isDirty();
    }

    public boolean hoistNativeChildren() {
        return false;
    }

    public final boolean isDirty() {
        com.facebook.yoga.i iVar = this.mYogaNode;
        return iVar != null && iVar.o();
    }

    @Override // com.facebook.react.uimanager.w
    public final boolean isLayoutOnly() {
        return this.mIsLayoutOnly;
    }

    public boolean isMeasureDefined() {
        return this.mYogaNode.p();
    }

    @Override // com.facebook.react.uimanager.w
    public boolean isVirtual() {
        return false;
    }

    public boolean isVirtualAnchor() {
        return false;
    }

    public boolean isYogaLeafNode() {
        return isMeasureDefined();
    }

    public final void markLayoutSeen() {
        com.facebook.yoga.i iVar = this.mYogaNode;
        if (iVar != null) {
            iVar.q();
        }
    }

    @Override // com.facebook.react.uimanager.w
    public final void markUpdateSeen() {
        this.mNodeUpdated = false;
        if (hasNewLayout()) {
            markLayoutSeen();
        }
    }

    public void markUpdated() {
        if (this.mNodeUpdated) {
            return;
        }
        this.mNodeUpdated = true;
        x parent = getParent();
        if (parent != null) {
            parent.markUpdated();
        }
    }

    public void onAfterUpdateTransaction() {
    }

    @Override // com.facebook.react.uimanager.w
    public void onBeforeLayout(m mVar) {
    }

    public void onCollectExtraUpdates(r0 r0Var) {
    }

    @Override // com.facebook.react.uimanager.w
    public final void removeAllNativeChildren() {
        ArrayList<x> arrayList = this.mNativeChildren;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                this.mNativeChildren.get(size).mNativeParent = null;
            }
            this.mNativeChildren.clear();
        }
    }

    @Override // com.facebook.react.uimanager.w
    public void removeAndDisposeAllChildren() {
        if (getChildCount() == 0) {
            return;
        }
        int totalNativeNodeContributionToParent = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (this.mYogaNode != null && !isYogaLeafNode()) {
                this.mYogaNode.r(childCount);
            }
            x childAt = getChildAt(childCount);
            childAt.mParent = null;
            totalNativeNodeContributionToParent += childAt.getTotalNativeNodeContributionToParent();
            childAt.dispose();
        }
        ArrayList<x> arrayList = this.mChildren;
        com.facebook.infer.annotation.a.c(arrayList);
        arrayList.clear();
        markUpdated();
        this.mTotalNativeChildren -= totalNativeNodeContributionToParent;
        updateNativeChildrenCountInParent(-totalNativeNodeContributionToParent);
    }

    public void setAlignContent(YogaAlign yogaAlign) {
        this.mYogaNode.t(yogaAlign);
    }

    public void setAlignItems(YogaAlign yogaAlign) {
        this.mYogaNode.u(yogaAlign);
    }

    public void setAlignSelf(YogaAlign yogaAlign) {
        this.mYogaNode.v(yogaAlign);
    }

    public void setBaselineFunction(com.facebook.yoga.a aVar) {
        this.mYogaNode.y(aVar);
    }

    public void setBorder(int i, float f) {
        this.mYogaNode.z(YogaEdge.fromInt(i), f);
    }

    public void setDefaultPadding(int i, float f) {
        this.mDefaultPadding.d(i, f);
        updatePadding();
    }

    public void setDisplay(YogaDisplay yogaDisplay) {
        this.mYogaNode.C(yogaDisplay);
    }

    public void setFlex(float f) {
        this.mYogaNode.D(f);
    }

    public void setFlexBasis(float f) {
        this.mYogaNode.E(f);
    }

    public void setFlexBasisAuto() {
        this.mYogaNode.I();
    }

    public void setFlexBasisPercent(float f) {
        this.mYogaNode.J(f);
    }

    public void setFlexDirection(YogaFlexDirection yogaFlexDirection) {
        this.mYogaNode.K(yogaFlexDirection);
    }

    public void setFlexGrow(float f) {
        this.mYogaNode.M(f);
    }

    public void setFlexShrink(float f) {
        this.mYogaNode.N(f);
    }

    public void setFlexWrap(YogaWrap yogaWrap) {
        this.mYogaNode.s0(yogaWrap);
    }

    @Override // com.facebook.react.uimanager.w
    public final void setIsLayoutOnly(boolean z) {
        com.facebook.infer.annotation.a.b(getParent() == null, "Must remove from no opt parent first");
        com.facebook.infer.annotation.a.b(this.mNativeParent == null, "Must remove from native parent first");
        com.facebook.infer.annotation.a.b(getNativeChildCount() == 0, "Must remove all native children first");
        this.mIsLayoutOnly = z;
    }

    public void setJustifyContent(YogaJustify yogaJustify) {
        this.mYogaNode.R(yogaJustify);
    }

    @Override // com.facebook.react.uimanager.w
    public void setLayoutDirection(YogaDirection yogaDirection) {
        this.mYogaNode.B(yogaDirection);
    }

    @Override // com.facebook.react.uimanager.w
    public void setLocalData(Object obj) {
    }

    public void setMargin(int i, float f) {
        this.mYogaNode.S(YogaEdge.fromInt(i), f);
    }

    public void setMarginAuto(int i) {
        this.mYogaNode.U(YogaEdge.fromInt(i));
    }

    public void setMarginPercent(int i, float f) {
        this.mYogaNode.V(YogaEdge.fromInt(i), f);
    }

    public void setMeasureFunction(com.facebook.yoga.g gVar) {
        this.mYogaNode.b0(gVar);
    }

    @Override // com.facebook.react.uimanager.w
    public void setMeasureSpecs(int i, int i2) {
        this.mWidthMeasureSpec = Integer.valueOf(i);
        this.mHeightMeasureSpec = Integer.valueOf(i2);
    }

    public void setOverflow(YogaOverflow yogaOverflow) {
        this.mYogaNode.g0(yogaOverflow);
    }

    public void setPadding(int i, float f) {
        this.mPadding[i] = f;
        this.mPaddingIsPercent[i] = false;
        updatePadding();
    }

    public void setPaddingPercent(int i, float f) {
        this.mPadding[i] = f;
        this.mPaddingIsPercent[i] = !com.facebook.yoga.f.a(f);
        updatePadding();
    }

    public void setPosition(int i, float f) {
        this.mYogaNode.l0(YogaEdge.fromInt(i), f);
    }

    public void setPositionPercent(int i, float f) {
        this.mYogaNode.n0(YogaEdge.fromInt(i), f);
    }

    public void setPositionType(YogaPositionType yogaPositionType) {
        this.mYogaNode.o0(yogaPositionType);
    }

    @Override // com.facebook.react.uimanager.w
    public void setReactTag(int i) {
        this.mReactTag = i;
    }

    @Override // com.facebook.react.uimanager.w
    public final void setRootTag(int i) {
        this.mRootTag = i;
    }

    public void setShouldNotifyOnLayout(boolean z) {
        this.mShouldNotifyOnLayout = z;
    }

    public void setStyleAspectRatio(float f) {
        this.mYogaNode.x(f);
    }

    @Override // com.facebook.react.uimanager.w
    public void setStyleHeight(float f) {
        this.mYogaNode.O(f);
    }

    public void setStyleHeightAuto() {
        this.mYogaNode.P();
    }

    public void setStyleHeightPercent(float f) {
        this.mYogaNode.Q(f);
    }

    public void setStyleMaxHeight(float f) {
        this.mYogaNode.W(f);
    }

    public void setStyleMaxHeightPercent(float f) {
        this.mYogaNode.X(f);
    }

    public void setStyleMaxWidth(float f) {
        this.mYogaNode.Y(f);
    }

    public void setStyleMaxWidthPercent(float f) {
        this.mYogaNode.Z(f);
    }

    public void setStyleMinHeight(float f) {
        this.mYogaNode.c0(f);
    }

    public void setStyleMinHeightPercent(float f) {
        this.mYogaNode.d0(f);
    }

    public void setStyleMinWidth(float f) {
        this.mYogaNode.e0(f);
    }

    public void setStyleMinWidthPercent(float f) {
        this.mYogaNode.f0(f);
    }

    @Override // com.facebook.react.uimanager.w
    public void setStyleWidth(float f) {
        this.mYogaNode.p0(f);
    }

    public void setStyleWidthAuto() {
        this.mYogaNode.q0();
    }

    public void setStyleWidthPercent(float f) {
        this.mYogaNode.r0(f);
    }

    @Override // com.facebook.react.uimanager.w
    public void setThemedContext(g0 g0Var) {
        this.mThemedContext = g0Var;
    }

    @Override // com.facebook.react.uimanager.w
    public final void setViewClassName(String str) {
        this.mViewClassName = str;
    }

    @Override // com.facebook.react.uimanager.w
    public final boolean shouldNotifyOnLayout() {
        return this.mShouldNotifyOnLayout;
    }

    public String toString() {
        return "[" + this.mViewClassName + " " + getReactTag() + "]";
    }

    @Override // com.facebook.react.uimanager.w
    public final void updateProperties(y yVar) {
        v0.f(this, yVar);
        onAfterUpdateTransaction();
    }

    @Override // com.facebook.react.uimanager.w
    public void addChildAt(x xVar, int i) {
        if (this.mChildren == null) {
            this.mChildren = new ArrayList<>(4);
        }
        this.mChildren.add(i, xVar);
        xVar.mParent = this;
        if (this.mYogaNode != null && !isYogaLeafNode()) {
            com.facebook.yoga.i iVar = xVar.mYogaNode;
            if (iVar == null) {
                throw new RuntimeException("Cannot add a child that doesn't have a YogaNode to a parent without a measure function! (Trying to add a '" + xVar.toString() + "' to a '" + toString() + "')");
            }
            this.mYogaNode.a(iVar, i);
        }
        markUpdated();
        int totalNativeNodeContributionToParent = xVar.getTotalNativeNodeContributionToParent();
        this.mTotalNativeChildren += totalNativeNodeContributionToParent;
        updateNativeChildrenCountInParent(totalNativeNodeContributionToParent);
    }

    @Override // com.facebook.react.uimanager.w
    public final void addNativeChildAt(x xVar, int i) {
        com.facebook.infer.annotation.a.a(getNativeKind() == NativeKind.PARENT);
        com.facebook.infer.annotation.a.a(xVar.getNativeKind() != NativeKind.NONE);
        if (this.mNativeChildren == null) {
            this.mNativeChildren = new ArrayList<>(4);
        }
        this.mNativeChildren.add(i, xVar);
        xVar.mNativeParent = this;
    }

    @Override // com.facebook.react.uimanager.w
    public void calculateLayout(float f, float f3) {
        this.mYogaNode.b(f, f3);
    }

    @Override // com.facebook.react.uimanager.w
    public final x getChildAt(int i) {
        ArrayList<x> arrayList = this.mChildren;
        if (arrayList != null) {
            return arrayList.get(i);
        }
        throw new ArrayIndexOutOfBoundsException("Index " + i + " out of bounds: node has no children");
    }

    @Override // com.facebook.react.uimanager.w
    public final x getLayoutParent() {
        x xVar = this.mLayoutParent;
        return xVar != null ? xVar : getNativeParent();
    }

    @Override // com.facebook.react.uimanager.w
    public final int getNativeOffsetForChild(x xVar) {
        boolean z = false;
        int totalNativeNodeContributionToParent = 0;
        for (int i = 0; i < getChildCount(); i++) {
            x childAt = getChildAt(i);
            if (xVar == childAt) {
                z = true;
                break;
            }
            totalNativeNodeContributionToParent += childAt.getTotalNativeNodeContributionToParent();
        }
        if (z) {
            return totalNativeNodeContributionToParent;
        }
        throw new RuntimeException("Child " + xVar.getReactTag() + " was not a child of " + this.mReactTag);
    }

    @Override // com.facebook.react.uimanager.w
    public final x getNativeParent() {
        return this.mNativeParent;
    }

    @Override // com.facebook.react.uimanager.w
    public final x getParent() {
        return this.mParent;
    }

    @Override // com.facebook.react.uimanager.w
    public final int indexOf(x xVar) {
        ArrayList<x> arrayList = this.mChildren;
        if (arrayList == null) {
            return -1;
        }
        return arrayList.indexOf(xVar);
    }

    @Override // com.facebook.react.uimanager.w
    public final int indexOfNativeChild(x xVar) {
        com.facebook.infer.annotation.a.c(this.mNativeChildren);
        return this.mNativeChildren.indexOf(xVar);
    }

    @Override // com.facebook.react.uimanager.w
    public boolean isDescendantOf(x xVar) {
        for (x parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent == xVar) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.uimanager.w
    public x removeChildAt(int i) {
        ArrayList<x> arrayList = this.mChildren;
        if (arrayList == null) {
            throw new ArrayIndexOutOfBoundsException("Index " + i + " out of bounds: node has no children");
        }
        x xVarRemove = arrayList.remove(i);
        xVarRemove.mParent = null;
        if (this.mYogaNode != null && !isYogaLeafNode()) {
            this.mYogaNode.r(i);
        }
        markUpdated();
        int totalNativeNodeContributionToParent = xVarRemove.getTotalNativeNodeContributionToParent();
        this.mTotalNativeChildren -= totalNativeNodeContributionToParent;
        updateNativeChildrenCountInParent(-totalNativeNodeContributionToParent);
        return xVarRemove;
    }

    @Override // com.facebook.react.uimanager.w
    public final x removeNativeChildAt(int i) {
        com.facebook.infer.annotation.a.c(this.mNativeChildren);
        x xVarRemove = this.mNativeChildren.remove(i);
        xVarRemove.mNativeParent = null;
        return xVarRemove;
    }

    @Override // com.facebook.react.uimanager.w
    public final void setLayoutParent(x xVar) {
        this.mLayoutParent = xVar;
    }
}
