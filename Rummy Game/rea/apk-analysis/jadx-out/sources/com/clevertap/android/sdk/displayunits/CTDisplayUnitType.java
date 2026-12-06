package com.clevertap.android.sdk.displayunits;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public enum CTDisplayUnitType {
    SIMPLE("simple"),
    SIMPLE_WITH_IMAGE("simple-image"),
    CAROUSEL("carousel"),
    CAROUSEL_WITH_IMAGE("carousel-image"),
    MESSAGE_WITH_ICON("message-icon"),
    CUSTOM_KEY_VALUE("custom-key-value");

    public final String type;

    CTDisplayUnitType(String str) {
        this.type = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static CTDisplayUnitType type(String str) {
        if (!TextUtils.isEmpty(str)) {
            byte b2 = -1;
            switch (str.hashCode()) {
                case -1799711058:
                    if (str.equals("carousel-image")) {
                        b2 = 3;
                    }
                    break;
                case -1332589953:
                    if (str.equals("message-icon")) {
                        b2 = 4;
                    }
                    break;
                case -902286926:
                    if (str.equals("simple")) {
                        b2 = 0;
                    }
                    break;
                case -876980953:
                    if (str.equals("custom-key-value")) {
                        b2 = 5;
                    }
                    break;
                case 2908512:
                    if (str.equals("carousel")) {
                        b2 = 2;
                    }
                    break;
                case 1818845568:
                    if (str.equals("simple-image")) {
                        b2 = 1;
                    }
                    break;
            }
            if (b2 == 0) {
                return SIMPLE;
            }
            if (b2 == 1) {
                return SIMPLE_WITH_IMAGE;
            }
            if (b2 == 2) {
                return CAROUSEL;
            }
            if (b2 == 3) {
                return CAROUSEL_WITH_IMAGE;
            }
            if (b2 == 4) {
                return MESSAGE_WITH_ICON;
            }
            if (b2 == 5) {
                return CUSTOM_KEY_VALUE;
            }
        }
        Log.d("DisplayUnit : ", "Unsupported Display Unit Type");
        return null;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }
}
