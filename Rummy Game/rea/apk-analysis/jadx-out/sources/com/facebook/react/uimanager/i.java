package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaUnit;
import com.facebook.yoga.YogaWrap;

/* JADX INFO: compiled from: LayoutShadowNode.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends x {
    boolean mCollapsable;
    private final b mTempYogaValue = new b(null);

    /* JADX INFO: compiled from: LayoutShadowNode.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[YogaUnit.values().length];
            a = iArr;
            try {
                iArr[YogaUnit.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[YogaUnit.UNDEFINED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[YogaUnit.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[YogaUnit.PERCENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: LayoutShadowNode.java */
    private static class b {
        float a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        YogaUnit f3144b;

        /* synthetic */ b(a aVar) {
            this();
        }

        void a(Dynamic dynamic) {
            if (dynamic.isNull()) {
                this.f3144b = YogaUnit.UNDEFINED;
                this.a = Float.NaN;
                return;
            }
            if (dynamic.getType() != ReadableType.String) {
                this.f3144b = YogaUnit.POINT;
                this.a = o.b(dynamic.asDouble());
                return;
            }
            String strAsString = dynamic.asString();
            if (strAsString.equals(ReactScrollViewHelper.AUTO)) {
                this.f3144b = YogaUnit.AUTO;
                this.a = Float.NaN;
            } else if (strAsString.endsWith("%")) {
                this.f3144b = YogaUnit.PERCENT;
                this.a = Float.parseFloat(strAsString.substring(0, strAsString.length() - 1));
            } else {
                throw new IllegalArgumentException("Unknown value: " + strAsString);
            }
        }

        private b() {
        }
    }

    private int maybeTransformLeftRightToStartEnd(int i) {
        if (!com.facebook.react.modules.i18nmanager.a.d().b(getThemedContext())) {
            return i;
        }
        if (i == 0) {
            return 4;
        }
        if (i != 2) {
            return i;
        }
        return 5;
    }

    @com.facebook.react.uimanager.b1.a(name = "alignContent")
    public void setAlignContent(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setAlignContent(YogaAlign.FLEX_START);
            return;
        }
        switch (str) {
            case "auto":
                setAlignContent(YogaAlign.AUTO);
                return;
            case "flex-start":
                setAlignContent(YogaAlign.FLEX_START);
                return;
            case "center":
                setAlignContent(YogaAlign.CENTER);
                return;
            case "flex-end":
                setAlignContent(YogaAlign.FLEX_END);
                return;
            case "stretch":
                setAlignContent(YogaAlign.STRETCH);
                return;
            case "baseline":
                setAlignContent(YogaAlign.BASELINE);
                return;
            case "space-between":
                setAlignContent(YogaAlign.SPACE_BETWEEN);
                return;
            case "space-around":
                setAlignContent(YogaAlign.SPACE_AROUND);
                return;
            default:
                throw new JSApplicationIllegalArgumentException("invalid value for alignContent: " + str);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "alignItems")
    public void setAlignItems(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setAlignItems(YogaAlign.STRETCH);
            return;
        }
        switch (str) {
            case "auto":
                setAlignItems(YogaAlign.AUTO);
                return;
            case "flex-start":
                setAlignItems(YogaAlign.FLEX_START);
                return;
            case "center":
                setAlignItems(YogaAlign.CENTER);
                return;
            case "flex-end":
                setAlignItems(YogaAlign.FLEX_END);
                return;
            case "stretch":
                setAlignItems(YogaAlign.STRETCH);
                return;
            case "baseline":
                setAlignItems(YogaAlign.BASELINE);
                return;
            case "space-between":
                setAlignItems(YogaAlign.SPACE_BETWEEN);
                return;
            case "space-around":
                setAlignItems(YogaAlign.SPACE_AROUND);
                return;
            default:
                throw new JSApplicationIllegalArgumentException("invalid value for alignItems: " + str);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "alignSelf")
    public void setAlignSelf(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setAlignSelf(YogaAlign.AUTO);
            return;
        }
        switch (str) {
            case "auto":
                setAlignSelf(YogaAlign.AUTO);
                return;
            case "flex-start":
                setAlignSelf(YogaAlign.FLEX_START);
                return;
            case "center":
                setAlignSelf(YogaAlign.CENTER);
                return;
            case "flex-end":
                setAlignSelf(YogaAlign.FLEX_END);
                return;
            case "stretch":
                setAlignSelf(YogaAlign.STRETCH);
                return;
            case "baseline":
                setAlignSelf(YogaAlign.BASELINE);
                return;
            case "space-between":
                setAlignSelf(YogaAlign.SPACE_BETWEEN);
                return;
            case "space-around":
                setAlignSelf(YogaAlign.SPACE_AROUND);
                return;
            default:
                throw new JSApplicationIllegalArgumentException("invalid value for alignSelf: " + str);
        }
    }

    @com.facebook.react.uimanager.b1.a(defaultFloat = Float.NaN, name = "aspectRatio")
    public void setAspectRatio(float f) {
        setStyleAspectRatio(f);
    }

    @com.facebook.react.uimanager.b1.b(defaultFloat = Float.NaN, names = {"borderWidth", "borderStartWidth", "borderEndWidth", "borderTopWidth", "borderBottomWidth", "borderLeftWidth", "borderRightWidth"})
    public void setBorderWidths(int i, float f) {
        if (isVirtual()) {
            return;
        }
        setBorder(maybeTransformLeftRightToStartEnd(z0.a[i]), o.c(f));
    }

    @com.facebook.react.uimanager.b1.a(name = "collapsable")
    public void setCollapsable(boolean z) {
        this.mCollapsable = z;
    }

    @com.facebook.react.uimanager.b1.a(name = "display")
    public void setDisplay(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setDisplay(YogaDisplay.FLEX);
            return;
        }
        byte b2 = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != 3145721) {
            if (iHashCode == 3387192 && str.equals("none")) {
                b2 = 1;
            }
        } else if (str.equals("flex")) {
            b2 = 0;
        }
        if (b2 == 0) {
            setDisplay(YogaDisplay.FLEX);
        } else {
            if (b2 == 1) {
                setDisplay(YogaDisplay.NONE);
                return;
            }
            throw new JSApplicationIllegalArgumentException("invalid value for display: " + str);
        }
    }

    @Override // com.facebook.react.uimanager.x
    @com.facebook.react.uimanager.b1.a(defaultFloat = 0.0f, name = "flex")
    public void setFlex(float f) {
        if (isVirtual()) {
            return;
        }
        super.setFlex(f);
    }

    @com.facebook.react.uimanager.b1.a(name = "flexBasis")
    public void setFlexBasis(Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        this.mTempYogaValue.a(dynamic);
        int i = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i == 1 || i == 2) {
            setFlexBasis(this.mTempYogaValue.a);
        } else if (i == 3) {
            setFlexBasisAuto();
        } else if (i == 4) {
            setFlexBasisPercent(this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @com.facebook.react.uimanager.b1.a(name = "flexDirection")
    public void setFlexDirection(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setFlexDirection(YogaFlexDirection.COLUMN);
            return;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1448970769:
                if (str.equals("row-reverse")) {
                    b2 = 3;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    b2 = 0;
                }
                break;
            case 113114:
                if (str.equals("row")) {
                    b2 = 2;
                }
                break;
            case 1272730475:
                if (str.equals("column-reverse")) {
                    b2 = 1;
                }
                break;
        }
        if (b2 == 0) {
            setFlexDirection(YogaFlexDirection.COLUMN);
            return;
        }
        if (b2 == 1) {
            setFlexDirection(YogaFlexDirection.COLUMN_REVERSE);
            return;
        }
        if (b2 != 2) {
            if (b2 == 3) {
                setFlexDirection(YogaFlexDirection.ROW_REVERSE);
                return;
            }
            throw new JSApplicationIllegalArgumentException("invalid value for flexDirection: " + str);
        }
        setFlexDirection(YogaFlexDirection.ROW);
    }

    @Override // com.facebook.react.uimanager.x
    @com.facebook.react.uimanager.b1.a(defaultFloat = 0.0f, name = "flexGrow")
    public void setFlexGrow(float f) {
        if (isVirtual()) {
            return;
        }
        super.setFlexGrow(f);
    }

    @Override // com.facebook.react.uimanager.x
    @com.facebook.react.uimanager.b1.a(defaultFloat = 0.0f, name = "flexShrink")
    public void setFlexShrink(float f) {
        if (isVirtual()) {
            return;
        }
        super.setFlexShrink(f);
    }

    @com.facebook.react.uimanager.b1.a(name = "flexWrap")
    public void setFlexWrap(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setFlexWrap(YogaWrap.NO_WRAP);
            return;
        }
        byte b2 = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != -1039592053) {
            if (iHashCode != -749527969) {
                if (iHashCode == 3657802 && str.equals("wrap")) {
                    b2 = 1;
                }
            } else if (str.equals("wrap-reverse")) {
                b2 = 2;
            }
        } else if (str.equals("nowrap")) {
            b2 = 0;
        }
        if (b2 == 0) {
            setFlexWrap(YogaWrap.NO_WRAP);
            return;
        }
        if (b2 == 1) {
            setFlexWrap(YogaWrap.WRAP);
        } else {
            if (b2 == 2) {
                setFlexWrap(YogaWrap.WRAP_REVERSE);
                return;
            }
            throw new JSApplicationIllegalArgumentException("invalid value for flexWrap: " + str);
        }
    }

    @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT)
    public void setHeight(Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        this.mTempYogaValue.a(dynamic);
        int i = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i == 1 || i == 2) {
            setStyleHeight(this.mTempYogaValue.a);
        } else if (i == 3) {
            setStyleHeightAuto();
        } else if (i == 4) {
            setStyleHeightPercent(this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @com.facebook.react.uimanager.b1.a(name = "justifyContent")
    public void setJustifyContent(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setJustifyContent(YogaJustify.FLEX_START);
            return;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    b2 = 1;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    b2 = 0;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    b2 = 3;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    b2 = 2;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    b2 = 4;
                }
                break;
            case 2055030478:
                if (str.equals("space-evenly")) {
                    b2 = 5;
                }
                break;
        }
        if (b2 == 0) {
            setJustifyContent(YogaJustify.FLEX_START);
            return;
        }
        if (b2 == 1) {
            setJustifyContent(YogaJustify.CENTER);
            return;
        }
        if (b2 == 2) {
            setJustifyContent(YogaJustify.FLEX_END);
            return;
        }
        if (b2 == 3) {
            setJustifyContent(YogaJustify.SPACE_BETWEEN);
            return;
        }
        if (b2 != 4) {
            if (b2 == 5) {
                setJustifyContent(YogaJustify.SPACE_EVENLY);
                return;
            }
            throw new JSApplicationIllegalArgumentException("invalid value for justifyContent: " + str);
        }
        setJustifyContent(YogaJustify.SPACE_AROUND);
    }

    @com.facebook.react.uimanager.b1.b(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i, Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        int iMaybeTransformLeftRightToStartEnd = maybeTransformLeftRightToStartEnd(z0.f3207b[i]);
        this.mTempYogaValue.a(dynamic);
        int i2 = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            setMargin(iMaybeTransformLeftRightToStartEnd, this.mTempYogaValue.a);
        } else if (i2 == 3) {
            setMarginAuto(iMaybeTransformLeftRightToStartEnd);
        } else if (i2 == 4) {
            setMarginPercent(iMaybeTransformLeftRightToStartEnd, this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    @com.facebook.react.uimanager.b1.a(name = "maxHeight")
    public void setMaxHeight(Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        this.mTempYogaValue.a(dynamic);
        int i = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i == 1 || i == 2) {
            setStyleMaxHeight(this.mTempYogaValue.a);
        } else if (i == 4) {
            setStyleMaxHeightPercent(this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    @com.facebook.react.uimanager.b1.a(name = "maxWidth")
    public void setMaxWidth(Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        this.mTempYogaValue.a(dynamic);
        int i = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i == 1 || i == 2) {
            setStyleMaxWidth(this.mTempYogaValue.a);
        } else if (i == 4) {
            setStyleMaxWidthPercent(this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    @com.facebook.react.uimanager.b1.a(name = "minHeight")
    public void setMinHeight(Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        this.mTempYogaValue.a(dynamic);
        int i = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i == 1 || i == 2) {
            setStyleMinHeight(this.mTempYogaValue.a);
        } else if (i == 4) {
            setStyleMinHeightPercent(this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    @com.facebook.react.uimanager.b1.a(name = "minWidth")
    public void setMinWidth(Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        this.mTempYogaValue.a(dynamic);
        int i = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i == 1 || i == 2) {
            setStyleMinWidth(this.mTempYogaValue.a);
        } else if (i == 4) {
            setStyleMinWidthPercent(this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    @com.facebook.react.uimanager.b1.a(name = "overflow")
    public void setOverflow(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setOverflow(YogaOverflow.VISIBLE);
            return;
        }
        byte b2 = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != -1217487446) {
            if (iHashCode != -907680051) {
                if (iHashCode == 466743410 && str.equals("visible")) {
                    b2 = 0;
                }
            } else if (str.equals("scroll")) {
                b2 = 2;
            }
        } else if (str.equals("hidden")) {
            b2 = 1;
        }
        if (b2 == 0) {
            setOverflow(YogaOverflow.VISIBLE);
            return;
        }
        if (b2 == 1) {
            setOverflow(YogaOverflow.HIDDEN);
        } else {
            if (b2 == 2) {
                setOverflow(YogaOverflow.SCROLL);
                return;
            }
            throw new JSApplicationIllegalArgumentException("invalid value for overflow: " + str);
        }
    }

    @com.facebook.react.uimanager.b1.b(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i, Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        int iMaybeTransformLeftRightToStartEnd = maybeTransformLeftRightToStartEnd(z0.f3207b[i]);
        this.mTempYogaValue.a(dynamic);
        int i2 = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            setPadding(iMaybeTransformLeftRightToStartEnd, this.mTempYogaValue.a);
        } else if (i2 == 4) {
            setPaddingPercent(iMaybeTransformLeftRightToStartEnd, this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    @com.facebook.react.uimanager.b1.a(name = "position")
    public void setPosition(String str) {
        if (isVirtual()) {
            return;
        }
        if (str == null) {
            setPositionType(YogaPositionType.RELATIVE);
            return;
        }
        byte b2 = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != -892481938) {
            if (iHashCode != -554435892) {
                if (iHashCode == 1728122231 && str.equals("absolute")) {
                    b2 = 2;
                }
            } else if (str.equals("relative")) {
                b2 = 1;
            }
        } else if (str.equals("static")) {
            b2 = 0;
        }
        if (b2 == 0) {
            setPositionType(YogaPositionType.STATIC);
            return;
        }
        if (b2 == 1) {
            setPositionType(YogaPositionType.RELATIVE);
        } else {
            if (b2 == 2) {
                setPositionType(YogaPositionType.ABSOLUTE);
                return;
            }
            throw new JSApplicationIllegalArgumentException("invalid value for position: " + str);
        }
    }

    @com.facebook.react.uimanager.b1.b(names = {"start", "end", "left", "right", "top", "bottom"})
    public void setPositionValues(int i, Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        int iMaybeTransformLeftRightToStartEnd = maybeTransformLeftRightToStartEnd(new int[]{4, 5, 0, 2, 1, 3}[i]);
        this.mTempYogaValue.a(dynamic);
        int i2 = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i2 == 1 || i2 == 2) {
            setPosition(iMaybeTransformLeftRightToStartEnd, this.mTempYogaValue.a);
        } else if (i2 == 4) {
            setPositionPercent(iMaybeTransformLeftRightToStartEnd, this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }

    @Override // com.facebook.react.uimanager.x
    @com.facebook.react.uimanager.b1.a(name = "onLayout")
    public void setShouldNotifyOnLayout(boolean z) {
        super.setShouldNotifyOnLayout(z);
    }

    @com.facebook.react.uimanager.b1.a(name = ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH)
    public void setWidth(Dynamic dynamic) {
        if (isVirtual()) {
            return;
        }
        this.mTempYogaValue.a(dynamic);
        int i = a.a[this.mTempYogaValue.f3144b.ordinal()];
        if (i == 1 || i == 2) {
            setStyleWidth(this.mTempYogaValue.a);
        } else if (i == 3) {
            setStyleWidthAuto();
        } else if (i == 4) {
            setStyleWidthPercent(this.mTempYogaValue.a);
        }
        dynamic.recycle();
    }
}
