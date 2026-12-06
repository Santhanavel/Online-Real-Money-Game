package com.facebook.react.views.text;

import android.os.Build;
import android.text.TextUtils;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.o;
import com.facebook.react.uimanager.y;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class TextAttributeProps {
    private static final int DEFAULT_BREAK_STRATEGY;
    private static final int DEFAULT_JUSTIFICATION_MODE;
    private static final int DEFAULT_TEXT_SHADOW_COLOR = 1426063360;
    private static final String PROP_SHADOW_COLOR = "textShadowColor";
    private static final String PROP_SHADOW_OFFSET = "textShadowOffset";
    private static final String PROP_SHADOW_OFFSET_HEIGHT = "height";
    private static final String PROP_SHADOW_OFFSET_WIDTH = "width";
    private static final String PROP_SHADOW_RADIUS = "textShadowRadius";
    private static final String PROP_TEXT_TRANSFORM = "textTransform";
    public static final short TA_KEY_ACCESSIBILITY_ROLE = 22;
    public static final short TA_KEY_ALIGNMENT = 12;
    public static final short TA_KEY_ALLOW_FONT_SCALING = 9;
    public static final short TA_KEY_BACKGROUND_COLOR = 1;
    public static final short TA_KEY_BEST_WRITING_DIRECTION = 13;
    public static final short TA_KEY_FONT_FAMILY = 3;
    public static final short TA_KEY_FONT_SIZE = 4;
    public static final short TA_KEY_FONT_SIZE_MULTIPLIER = 5;
    public static final short TA_KEY_FONT_STYLE = 7;
    public static final short TA_KEY_FONT_VARIANT = 8;
    public static final short TA_KEY_FONT_WEIGHT = 6;
    public static final short TA_KEY_FOREGROUND_COLOR = 0;
    public static final short TA_KEY_IS_HIGHLIGHTED = 20;
    public static final short TA_KEY_LAYOUT_DIRECTION = 21;
    public static final short TA_KEY_LETTER_SPACING = 10;
    public static final short TA_KEY_LINE_HEIGHT = 11;
    public static final short TA_KEY_OPACITY = 2;
    public static final short TA_KEY_TEXT_DECORATION_COLOR = 14;
    public static final short TA_KEY_TEXT_DECORATION_LINE = 15;
    public static final short TA_KEY_TEXT_DECORATION_LINE_PATTERN = 17;
    public static final short TA_KEY_TEXT_DECORATION_LINE_STYLE = 16;
    public static final short TA_KEY_TEXT_SHADOW_COLOR = 19;
    public static final short TA_KEY_TEXT_SHADOW_RAIDUS = 18;
    public static final int UNSET = -1;
    protected int mBackgroundColor;
    protected int mColor;
    protected float mLineHeight = Float.NaN;
    protected boolean mIsColorSet = false;
    protected boolean mAllowFontScaling = true;
    protected boolean mIsBackgroundColorSet = false;
    protected int mNumberOfLines = -1;
    protected int mFontSize = -1;
    protected float mFontSizeInput = -1.0f;
    protected float mLineHeightInput = -1.0f;
    protected float mLetterSpacingInput = Float.NaN;
    protected int mTextAlign = 0;
    protected int mLayoutDirection = -1;
    protected TextTransform mTextTransform = TextTransform.NONE;
    protected float mTextShadowOffsetDx = 0.0f;
    protected float mTextShadowOffsetDy = 0.0f;
    protected float mTextShadowRadius = 1.0f;
    protected int mTextShadowColor = 1426063360;
    protected boolean mIsUnderlineTextDecorationSet = false;
    protected boolean mIsLineThroughTextDecorationSet = false;
    protected boolean mIncludeFontPadding = true;
    protected ReactAccessibilityDelegate.AccessibilityRole mAccessibilityRole = null;
    protected boolean mIsAccessibilityRoleSet = false;
    protected int mFontStyle = -1;
    protected int mFontWeight = -1;
    protected String mFontFamily = null;
    protected String mFontFeatureSettings = null;
    protected boolean mContainsImages = false;
    protected float mHeightOfTallestInlineImage = Float.NaN;

    static {
        int i = Build.VERSION.SDK_INT;
        DEFAULT_JUSTIFICATION_MODE = 0;
        DEFAULT_BREAK_STRATEGY = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private TextAttributeProps() {
    }

    public static TextAttributeProps fromReadableMap(y yVar) {
        TextAttributeProps textAttributeProps = new TextAttributeProps();
        textAttributeProps.setNumberOfLines(getIntProp(yVar, "numberOfLines", -1));
        textAttributeProps.setLineHeight(getFloatProp(yVar, "lineHeight", -1.0f));
        textAttributeProps.setLetterSpacing(getFloatProp(yVar, "letterSpacing", Float.NaN));
        textAttributeProps.setAllowFontScaling(getBooleanProp(yVar, "allowFontScaling", true));
        textAttributeProps.setFontSize(getFloatProp(yVar, "fontSize", -1.0f));
        textAttributeProps.setColor(yVar.g("color") ? Integer.valueOf(yVar.d("color", 0)) : null);
        textAttributeProps.setColor(yVar.g("foregroundColor") ? Integer.valueOf(yVar.d("foregroundColor", 0)) : null);
        textAttributeProps.setBackgroundColor(yVar.g("backgroundColor") ? Integer.valueOf(yVar.d("backgroundColor", 0)) : null);
        textAttributeProps.setFontFamily(getStringProp(yVar, "fontFamily"));
        textAttributeProps.setFontWeight(getStringProp(yVar, "fontWeight"));
        textAttributeProps.setFontStyle(getStringProp(yVar, "fontStyle"));
        textAttributeProps.setFontVariant(getArrayProp(yVar, "fontVariant"));
        textAttributeProps.setIncludeFontPadding(getBooleanProp(yVar, "includeFontPadding", true));
        textAttributeProps.setTextDecorationLine(getStringProp(yVar, "textDecorationLine"));
        textAttributeProps.setTextShadowOffset(yVar.g("textShadowOffset") ? yVar.e("textShadowOffset") : null);
        textAttributeProps.setTextShadowRadius(getIntProp(yVar, "textShadowRadius", 1));
        textAttributeProps.setTextShadowColor(getIntProp(yVar, "textShadowColor", 1426063360));
        textAttributeProps.setTextTransform(getStringProp(yVar, "textTransform"));
        textAttributeProps.setLayoutDirection(getStringProp(yVar, "layoutDirection"));
        textAttributeProps.setAccessibilityRole(getStringProp(yVar, "accessibilityRole"));
        return textAttributeProps;
    }

    public static TextAttributeProps fromReadableMapBuffer(ReadableMapBuffer readableMapBuffer) {
        TextAttributeProps textAttributeProps = new TextAttributeProps();
        for (ReadableMapBuffer.b bVar : readableMapBuffer) {
            short sD = bVar.d();
            if (sD == 0) {
                textAttributeProps.setColor(Integer.valueOf(bVar.c(0)));
            } else if (sD == 1) {
                textAttributeProps.setBackgroundColor(Integer.valueOf(bVar.c(0)));
            } else if (sD == 3) {
                textAttributeProps.setFontFamily(bVar.f());
            } else if (sD == 4) {
                textAttributeProps.setFontSize((float) bVar.b(-1.0d));
            } else if (sD == 15) {
                textAttributeProps.setTextDecorationLine(bVar.f());
            } else if (sD == 18) {
                textAttributeProps.setTextShadowRadius(bVar.c(1));
            } else if (sD == 19) {
                textAttributeProps.setTextShadowColor(bVar.c(1426063360));
            } else if (sD == 21) {
                textAttributeProps.setLayoutDirection(bVar.f());
            } else if (sD != 22) {
                switch (sD) {
                    case 6:
                        textAttributeProps.setFontWeight(bVar.f());
                        break;
                    case 7:
                        textAttributeProps.setFontStyle(bVar.f());
                        break;
                    case 8:
                        textAttributeProps.setFontVariant(bVar.e());
                        break;
                    case 9:
                        textAttributeProps.setAllowFontScaling(bVar.a(true));
                        break;
                    case 10:
                        textAttributeProps.setLetterSpacing((float) bVar.b(Double.NaN));
                        break;
                    case 11:
                        textAttributeProps.setLineHeight((float) bVar.b(-1.0d));
                        break;
                }
            } else {
                textAttributeProps.setAccessibilityRole(bVar.f());
            }
        }
        return textAttributeProps;
    }

    private static ReadableArray getArrayProp(y yVar, String str) {
        if (yVar.g(str)) {
            return yVar.a(str);
        }
        return null;
    }

    private static boolean getBooleanProp(y yVar, String str, boolean z) {
        return yVar.g(str) ? yVar.b(str, z) : z;
    }

    private static float getFloatProp(y yVar, String str, float f) {
        return yVar.g(str) ? yVar.c(str, f) : f;
    }

    private static int getIntProp(y yVar, String str, int i) {
        return yVar.g(str) ? yVar.d(str, i) : i;
    }

    public static int getJustificationMode(y yVar) {
        if (!"justify".equals(yVar.g("textAlign") ? yVar.f("textAlign") : null) || Build.VERSION.SDK_INT < 26) {
            return DEFAULT_JUSTIFICATION_MODE;
        }
        return 1;
    }

    public static int getLayoutDirection(String str) {
        if (str == null || "undefined".equals(str)) {
            return -1;
        }
        if ("rtl".equals(str)) {
            return 1;
        }
        if ("ltr".equals(str)) {
            return 0;
        }
        throw new JSApplicationIllegalArgumentException("Invalid layoutDirection: " + str);
    }

    private static String getStringProp(y yVar, String str) {
        if (yVar.g(str)) {
            return yVar.f(str);
        }
        return null;
    }

    public static int getTextAlignment(y yVar, boolean z) {
        String strF = yVar.g("textAlign") ? yVar.f("textAlign") : null;
        if ("justify".equals(strF)) {
            return 3;
        }
        if (strF == null || ReactScrollViewHelper.AUTO.equals(strF)) {
            return 0;
        }
        if ("left".equals(strF)) {
            if (!z) {
                return 3;
            }
        } else {
            if (!"right".equals(strF)) {
                if ("center".equals(strF)) {
                    return 1;
                }
                throw new JSApplicationIllegalArgumentException("Invalid textAlign: " + strF);
            }
            if (z) {
                return 3;
            }
        }
        return 5;
    }

    public static int getTextBreakStrategy(String str) {
        int i = DEFAULT_BREAK_STRATEGY;
        if (str == null) {
            return i;
        }
        byte b2 = -1;
        int iHashCode = str.hashCode();
        if (iHashCode != -1924829944) {
            if (iHashCode == -902286926 && str.equals("simple")) {
                b2 = 0;
            }
        } else if (str.equals("balanced")) {
            b2 = 1;
        }
        if (b2 != 0) {
            return b2 != 1 ? 1 : 2;
        }
        return 0;
    }

    private static int parseNumericFontWeight(String str) {
        if (str.length() != 3 || !str.endsWith("00") || str.charAt(0) > '9' || str.charAt(0) < '1') {
            return -1;
        }
        return (str.charAt(0) - '0') * 100;
    }

    private void setAccessibilityRole(String str) {
        if (str != null) {
            this.mIsAccessibilityRoleSet = str != null;
            this.mAccessibilityRole = ReactAccessibilityDelegate.AccessibilityRole.fromValue(str);
        }
    }

    private void setAllowFontScaling(boolean z) {
        if (z != this.mAllowFontScaling) {
            this.mAllowFontScaling = z;
            setFontSize(this.mFontSizeInput);
            setLineHeight(this.mLineHeightInput);
            setLetterSpacing(this.mLetterSpacingInput);
        }
    }

    private void setBackgroundColor(Integer num) {
        boolean z = num != null;
        this.mIsBackgroundColorSet = z;
        if (z) {
            this.mBackgroundColor = num.intValue();
        }
    }

    private void setColor(Integer num) {
        boolean z = num != null;
        this.mIsColorSet = z;
        if (z) {
            this.mColor = num.intValue();
        }
    }

    private void setFontFamily(String str) {
        this.mFontFamily = str;
    }

    private void setFontSize(float f) {
        this.mFontSizeInput = f;
        if (f != -1.0f) {
            f = (float) (this.mAllowFontScaling ? Math.ceil(o.e(f)) : Math.ceil(o.c(f)));
        }
        this.mFontSize = (int) f;
    }

    private void setFontStyle(String str) {
        int i;
        if ("italic".equals(str)) {
            i = 2;
        } else {
            i = "normal".equals(str) ? 0 : -1;
        }
        if (i != this.mFontStyle) {
            this.mFontStyle = i;
        }
    }

    private void setFontVariant(ReadableArray readableArray) {
        this.mFontFeatureSettings = ReactTypefaceUtils.parseFontVariant(readableArray);
    }

    private void setFontWeight(String str) {
        int i = -1;
        int numericFontWeight = str != null ? parseNumericFontWeight(str) : -1;
        if (numericFontWeight >= 500 || "bold".equals(str)) {
            i = 1;
        } else if ("normal".equals(str) || (numericFontWeight != -1 && numericFontWeight < 500)) {
            i = 0;
        }
        if (i != this.mFontWeight) {
            this.mFontWeight = i;
        }
    }

    private void setIncludeFontPadding(boolean z) {
        this.mIncludeFontPadding = z;
    }

    private void setLayoutDirection(String str) {
        this.mLayoutDirection = getLayoutDirection(str);
    }

    private void setLetterSpacing(float f) {
        this.mLetterSpacingInput = f;
    }

    private void setLineHeight(float f) {
        this.mLineHeightInput = f;
        if (f == -1.0f) {
            this.mLineHeight = Float.NaN;
        } else {
            this.mLineHeight = this.mAllowFontScaling ? o.e(f) : o.c(f);
        }
    }

    private void setNumberOfLines(int i) {
        if (i == 0) {
            i = -1;
        }
        this.mNumberOfLines = i;
    }

    private void setTextDecorationLine(String str) {
        this.mIsUnderlineTextDecorationSet = false;
        this.mIsLineThroughTextDecorationSet = false;
        if (str != null) {
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                if ("underline".equals(str2)) {
                    this.mIsUnderlineTextDecorationSet = true;
                } else if ("strikethrough".equals(str2)) {
                    this.mIsLineThroughTextDecorationSet = true;
                }
            }
        }
    }

    private void setTextShadowColor(int i) {
        if (i != this.mTextShadowColor) {
            this.mTextShadowColor = i;
        }
    }

    private void setTextShadowOffset(ReadableMap readableMap) {
        this.mTextShadowOffsetDx = 0.0f;
        this.mTextShadowOffsetDy = 0.0f;
        if (readableMap != null) {
            if (readableMap.hasKey("width") && !readableMap.isNull("width")) {
                this.mTextShadowOffsetDx = o.b(readableMap.getDouble("width"));
            }
            if (!readableMap.hasKey("height") || readableMap.isNull("height")) {
                return;
            }
            this.mTextShadowOffsetDy = o.b(readableMap.getDouble("height"));
        }
    }

    private void setTextShadowRadius(float f) {
        if (f != this.mTextShadowRadius) {
            this.mTextShadowRadius = f;
        }
    }

    private void setTextTransform(String str) {
        if (str == null || "none".equals(str)) {
            this.mTextTransform = TextTransform.NONE;
            return;
        }
        if ("uppercase".equals(str)) {
            this.mTextTransform = TextTransform.UPPERCASE;
            return;
        }
        if ("lowercase".equals(str)) {
            this.mTextTransform = TextTransform.LOWERCASE;
        } else {
            if ("capitalize".equals(str)) {
                this.mTextTransform = TextTransform.CAPITALIZE;
                return;
            }
            throw new JSApplicationIllegalArgumentException("Invalid textTransform: " + str);
        }
    }

    public float getEffectiveLineHeight() {
        return !Float.isNaN(this.mLineHeight) && !Float.isNaN(this.mHeightOfTallestInlineImage) && (this.mHeightOfTallestInlineImage > this.mLineHeight ? 1 : (this.mHeightOfTallestInlineImage == this.mLineHeight ? 0 : -1)) > 0 ? this.mHeightOfTallestInlineImage : this.mLineHeight;
    }

    public float getLetterSpacing() {
        float fE = this.mAllowFontScaling ? o.e(this.mLetterSpacingInput) : o.c(this.mLetterSpacingInput);
        int i = this.mFontSize;
        if (i > 0) {
            return fE / i;
        }
        throw new IllegalArgumentException("FontSize should be a positive value. Current value: " + this.mFontSize);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void setFontVariant(ReadableMapBuffer readableMapBuffer) {
        if (readableMapBuffer == null || readableMapBuffer.q() == 0) {
            this.mFontFeatureSettings = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ReadableMapBuffer.b> it = readableMapBuffer.iterator();
        while (it.hasNext()) {
            String strF = it.next().f();
            if (strF != null) {
                byte b2 = -1;
                switch (strF.hashCode()) {
                    case -1195362251:
                        if (strF.equals("proportional-nums")) {
                            b2 = 4;
                        }
                        break;
                    case -1061392823:
                        if (strF.equals("lining-nums")) {
                            b2 = 2;
                        }
                        break;
                    case -771984547:
                        if (strF.equals("tabular-nums")) {
                            b2 = 3;
                        }
                        break;
                    case -659678800:
                        if (strF.equals("oldstyle-nums")) {
                            b2 = 1;
                        }
                        break;
                    case 1183323111:
                        if (strF.equals("small-caps")) {
                            b2 = 0;
                        }
                        break;
                }
                if (b2 == 0) {
                    arrayList.add("'smcp'");
                } else if (b2 == 1) {
                    arrayList.add("'onum'");
                } else if (b2 == 2) {
                    arrayList.add("'lnum'");
                } else if (b2 == 3) {
                    arrayList.add("'tnum'");
                } else if (b2 == 4) {
                    arrayList.add("'pnum'");
                }
            }
        }
        this.mFontFeatureSettings = TextUtils.join(", ", arrayList);
    }
}
