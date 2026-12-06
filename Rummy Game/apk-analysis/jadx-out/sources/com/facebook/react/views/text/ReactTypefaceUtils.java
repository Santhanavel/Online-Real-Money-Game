package com.facebook.react.views.text;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.react.bridge.ReadableArray;
import java.util.ArrayList;
import p1.b.d.d.a;

/* JADX INFO: loaded from: classes2.dex */
public class ReactTypefaceUtils {
    private static final String TAG = "ReactTypefaceUtils";
    public static final int UNSET = -1;

    public static Typeface applyStyles(Typeface typeface, int i, int i2, String str, AssetManager assetManager) {
        int i3 = 0;
        int style = typeface == null ? 0 : typeface.getStyle();
        if (i2 == -1) {
            i2 = 0;
        }
        boolean z = i == 2;
        boolean z2 = Build.VERSION.SDK_INT < 28;
        boolean z3 = i2 >= 4 && str == null;
        int i4 = (z2 && i2 > 699 && z3) ? 1 : 0;
        boolean z4 = z2 && i2 < 700 && z3;
        if (i2 == 1) {
            style = style == 2 ? 3 : 1;
            typeface = Typeface.create(typeface, style);
        }
        if (i2 == 0) {
            typeface = Typeface.create(typeface, 0);
        } else {
            i3 = style;
        }
        if (i == 2) {
            int i5 = i3 == 1 ? 3 : 2;
            typeface = Typeface.create(typeface, i5);
            i3 = i5;
        }
        if (Build.VERSION.SDK_INT > 27 && i2 > 3) {
            typeface = Typeface.create(typeface, i2, z);
        }
        if (str != null && z2 && i2 > 3) {
            a.b(TAG, "Support for numeric font weight numeric values with custom fonts under Android API 28 Pie is not yet supported in ReactNative.");
        }
        if (str != null) {
            typeface = ReactFontManager.getInstance().getTypeface(str, i3, i2, assetManager);
        }
        if (i4 == 0 && !z4) {
            return typeface;
        }
        Typeface typefaceCreate = Typeface.create(typeface, i4);
        a.b(TAG, "Support for numeric font weight numeric values available only from Android API 28 Pie. Android device lower then API 28 will use normal or bold.");
        return typefaceCreate;
    }

    public static int parseFontStyle(String str) {
        if ("italic".equals(str)) {
            return 2;
        }
        return "normal".equals(str) ? 0 : -1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String parseFontVariant(ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readableArray.size(); i++) {
            String string = readableArray.getString(i);
            if (string != null) {
                byte b2 = -1;
                switch (string.hashCode()) {
                    case -1195362251:
                        if (string.equals("proportional-nums")) {
                            b2 = 4;
                        }
                        break;
                    case -1061392823:
                        if (string.equals("lining-nums")) {
                            b2 = 2;
                        }
                        break;
                    case -771984547:
                        if (string.equals("tabular-nums")) {
                            b2 = 3;
                        }
                        break;
                    case -659678800:
                        if (string.equals("oldstyle-nums")) {
                            b2 = 1;
                        }
                        break;
                    case 1183323111:
                        if (string.equals("small-caps")) {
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
        return TextUtils.join(", ", arrayList);
    }

    public static int parseFontWeight(String str) {
        int numericFontWeight = str != null ? parseNumericFontWeight(str) : -1;
        if (numericFontWeight == -1) {
            numericFontWeight = 0;
        }
        if ("bold".equals(str)) {
            return 1;
        }
        if ("normal".equals(str)) {
            return 0;
        }
        return numericFontWeight;
    }

    private static int parseNumericFontWeight(String str) {
        if (str.length() != 3 || !str.endsWith("00") || str.charAt(0) > '9' || str.charAt(0) < '1') {
            return -1;
        }
        return (str.charAt(0) - '0') * 100;
    }
}
