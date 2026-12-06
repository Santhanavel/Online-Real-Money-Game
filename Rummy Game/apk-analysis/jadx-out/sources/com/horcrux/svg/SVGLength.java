package com.horcrux.svg;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class SVGLength {
    final double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final UnitType f4975b;

    public enum UnitType {
        UNKNOWN,
        NUMBER,
        PERCENTAGE,
        EMS,
        EXS,
        PX,
        CM,
        MM,
        IN,
        PT,
        PC
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            a = iArr;
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ReadableType.Array.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private SVGLength() {
        this.a = 0.0d;
        this.f4975b = UnitType.UNKNOWN;
    }

    static ArrayList<SVGLength> a(Dynamic dynamic) {
        int i = a.a[dynamic.getType().ordinal()];
        if (i == 1) {
            ArrayList<SVGLength> arrayList = new ArrayList<>(1);
            arrayList.add(new SVGLength(dynamic.asDouble()));
            return arrayList;
        }
        if (i == 2) {
            ArrayList<SVGLength> arrayList2 = new ArrayList<>(1);
            arrayList2.add(new SVGLength(dynamic.asString()));
            return arrayList2;
        }
        if (i != 3) {
            return null;
        }
        ReadableArray readableArrayAsArray = dynamic.asArray();
        int size = readableArrayAsArray.size();
        ArrayList<SVGLength> arrayList3 = new ArrayList<>(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList3.add(b(readableArrayAsArray.getDynamic(i2)));
        }
        return arrayList3;
    }

    static SVGLength b(Dynamic dynamic) {
        int i = a.a[dynamic.getType().ordinal()];
        if (i != 1) {
            return i != 2 ? new SVGLength() : new SVGLength(dynamic.asString());
        }
        return new SVGLength(dynamic.asDouble());
    }

    static String c(Dynamic dynamic) {
        int i = a.a[dynamic.getType().ordinal()];
        if (i == 1) {
            return String.valueOf(dynamic.asDouble());
        }
        if (i != 2) {
            return null;
        }
        return dynamic.asString();
    }

    SVGLength(double d) {
        this.a = d;
        this.f4975b = UnitType.NUMBER;
    }

    private SVGLength(String str) {
        String strTrim = str.trim();
        int length = strTrim.length();
        int i = length - 1;
        if (length != 0 && !strTrim.equals("normal")) {
            if (strTrim.codePointAt(i) == 37) {
                this.f4975b = UnitType.PERCENTAGE;
                this.a = Double.valueOf(strTrim.substring(0, i)).doubleValue();
                return;
            }
            int i2 = length - 2;
            if (i2 > 0) {
                switch (strTrim.substring(i2)) {
                    case "px":
                        this.f4975b = UnitType.NUMBER;
                        length = i2;
                        break;
                    case "em":
                        this.f4975b = UnitType.EMS;
                        length = i2;
                        break;
                    case "ex":
                        this.f4975b = UnitType.EXS;
                        length = i2;
                        break;
                    case "pt":
                        this.f4975b = UnitType.PT;
                        length = i2;
                        break;
                    case "pc":
                        this.f4975b = UnitType.PC;
                        length = i2;
                        break;
                    case "mm":
                        this.f4975b = UnitType.MM;
                        length = i2;
                        break;
                    case "cm":
                        this.f4975b = UnitType.CM;
                        length = i2;
                        break;
                    case "in":
                        this.f4975b = UnitType.IN;
                        length = i2;
                        break;
                    default:
                        this.f4975b = UnitType.NUMBER;
                        break;
                }
                this.a = Double.valueOf(strTrim.substring(0, length)).doubleValue();
                return;
            }
            this.f4975b = UnitType.NUMBER;
            this.a = Double.valueOf(strTrim).doubleValue();
            return;
        }
        this.f4975b = UnitType.UNKNOWN;
        this.a = 0.0d;
    }
}
