package com.facebook.react.uimanager.layoutanimation;

/* JADX INFO: loaded from: classes2.dex */
enum AnimatedPropertyType {
    OPACITY,
    SCALE_X,
    SCALE_Y,
    SCALE_XY;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    public static AnimatedPropertyType fromString(String str) {
        byte b2;
        switch (str) {
            case "opacity":
                b2 = 0;
                break;
            case "scaleX":
                b2 = 1;
                break;
            case "scaleY":
                b2 = 2;
                break;
            case "scaleXY":
                b2 = 3;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return OPACITY;
        }
        if (b2 == 1) {
            return SCALE_X;
        }
        if (b2 == 2) {
            return SCALE_Y;
        }
        if (b2 == 3) {
            return SCALE_XY;
        }
        throw new IllegalArgumentException("Unsupported animated property: " + str);
    }
}
