package com.facebook.react.uimanager.layoutanimation;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
enum InterpolatorType {
    LINEAR,
    EASE_IN,
    EASE_OUT,
    EASE_IN_EASE_OUT,
    SPRING;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    public static InterpolatorType fromString(String str) {
        byte b2;
        switch (str.toLowerCase(Locale.US)) {
            case "easeout":
                b2 = 2;
                break;
            case "easein":
                b2 = 1;
                break;
            case "linear":
                b2 = 0;
                break;
            case "spring":
                b2 = 4;
                break;
            case "easeineaseout":
                b2 = 3;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return LINEAR;
        }
        if (b2 == 1) {
            return EASE_IN;
        }
        if (b2 == 2) {
            return EASE_OUT;
        }
        if (b2 == 3) {
            return EASE_IN_EASE_OUT;
        }
        if (b2 == 4) {
            return SPRING;
        }
        throw new IllegalArgumentException("Unsupported interpolation type : " + str);
    }
}
