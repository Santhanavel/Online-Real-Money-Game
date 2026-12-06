package com.horcrux.svg;

import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: PropHelper.java */
/* JADX INFO: loaded from: classes2.dex */
class v {

    /* JADX INFO: compiled from: PropHelper.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SVGLength.UnitType.values().length];
            a = iArr;
            try {
                iArr[SVGLength.UnitType.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SVGLength.UnitType.PX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SVGLength.UnitType.PERCENTAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SVGLength.UnitType.EMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SVGLength.UnitType.EXS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SVGLength.UnitType.CM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SVGLength.UnitType.MM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SVGLength.UnitType.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[SVGLength.UnitType.PT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[SVGLength.UnitType.PC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[SVGLength.UnitType.UNKNOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static double a(SVGLength sVGLength, double d, double d3, double d4, double d5) {
        double d6;
        if (sVGLength == null) {
            return d3;
        }
        SVGLength.UnitType unitType = sVGLength.f4975b;
        double d7 = sVGLength.a;
        switch (a.a[unitType.ordinal()]) {
            case 1:
            case 2:
                d5 = 1.0d;
                d7 *= d5;
                d6 = d7 * d4;
                break;
            case 3:
                d6 = (d7 / 100.0d) * d;
                break;
            case 4:
                d7 *= d5;
                d6 = d7 * d4;
                break;
            case 5:
                d5 /= 2.0d;
                d7 *= d5;
                d6 = d7 * d4;
                break;
            case 6:
                d5 = 35.43307d;
                d7 *= d5;
                d6 = d7 * d4;
                break;
            case 7:
                d5 = 3.543307d;
                d7 *= d5;
                d6 = d7 * d4;
                break;
            case 8:
                d5 = 90.0d;
                d7 *= d5;
                d6 = d7 * d4;
                break;
            case 9:
                d5 = 1.25d;
                d7 *= d5;
                d6 = d7 * d4;
                break;
            case 10:
                d5 = 15.0d;
                d7 *= d5;
                d6 = d7 * d4;
                break;
            default:
                d6 = d7 * d4;
                break;
        }
        return d6 + d3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static double b(String str, double d, double d3, double d4) {
        double dDoubleValue;
        String strTrim = str.trim();
        int length = strTrim.length();
        int i = length - 1;
        if (length == 0 || strTrim.equals("normal")) {
            return 0.0d;
        }
        if (strTrim.codePointAt(i) == 37) {
            return (Double.valueOf(strTrim.substring(0, i)).doubleValue() / 100.0d) * d;
        }
        int i2 = length - 2;
        if (i2 > 0) {
            switch (strTrim.substring(i2)) {
                case "px":
                    length = i2;
                    d4 = 1.0d;
                    break;
                case "em":
                    length = i2;
                    break;
                case "pt":
                    d4 = 1.25d;
                    length = i2;
                    break;
                case "pc":
                    d4 = 15.0d;
                    length = i2;
                    break;
                case "mm":
                    d4 = 3.543307d;
                    length = i2;
                    break;
                case "cm":
                    d4 = 35.43307d;
                    length = i2;
                    break;
                case "in":
                    d4 = 90.0d;
                    length = i2;
                    break;
                default:
                    d4 = 1.0d;
                    break;
            }
            dDoubleValue = Double.valueOf(strTrim.substring(0, length)).doubleValue() * d4;
        } else {
            dDoubleValue = Double.valueOf(strTrim).doubleValue();
        }
        return dDoubleValue * d3;
    }

    static int c(ReadableArray readableArray, float[] fArr, float f) {
        int size = readableArray.size();
        if (size != 6) {
            return size;
        }
        fArr[0] = (float) readableArray.getDouble(0);
        fArr[1] = (float) readableArray.getDouble(2);
        fArr[2] = ((float) readableArray.getDouble(4)) * f;
        fArr[3] = (float) readableArray.getDouble(1);
        fArr[4] = (float) readableArray.getDouble(3);
        fArr[5] = ((float) readableArray.getDouble(5)) * f;
        return 6;
    }
}
