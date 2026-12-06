package com.facebook.react.uimanager;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: TransformHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class i0 {
    private static ThreadLocal<double[]> a = new a();

    /* JADX INFO: compiled from: TransformHelper.java */
    static class a extends ThreadLocal<double[]> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public double[] initialValue() {
            return new double[16];
        }
    }

    private static double a(ReadableMap readableMap, String str) {
        double d;
        boolean z = true;
        if (readableMap.getType(str) == ReadableType.String) {
            String string = readableMap.getString(str);
            if (string.endsWith("rad")) {
                string = string.substring(0, string.length() - 3);
            } else if (string.endsWith("deg")) {
                string = string.substring(0, string.length() - 3);
                z = false;
            }
            d = Float.parseFloat(string);
        } else {
            d = readableMap.getDouble(str);
        }
        return z ? d : j.l(d);
    }

    public static void b(ReadableArray readableArray, double[] dArr) {
        double[] dArr2 = a.get();
        j.r(dArr);
        if (readableArray.size() == 16 && readableArray.getType(0) == ReadableType.Number) {
            for (int i = 0; i < readableArray.size(); i++) {
                dArr[i] = readableArray.getDouble(i);
            }
            return;
        }
        int size = readableArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ReadableMap map = readableArray.getMap(i2);
            String strNextKey = map.keySetIterator().nextKey();
            j.r(dArr2);
            if ("matrix".equals(strNextKey)) {
                ReadableArray array = map.getArray(strNextKey);
                for (int i3 = 0; i3 < 16; i3++) {
                    dArr2[i3] = array.getDouble(i3);
                }
            } else if ("perspective".equals(strNextKey)) {
                j.a(dArr2, map.getDouble(strNextKey));
            } else if ("rotateX".equals(strNextKey)) {
                j.b(dArr2, a(map, strNextKey));
            } else if ("rotateY".equals(strNextKey)) {
                j.c(dArr2, a(map, strNextKey));
            } else if ("rotate".equals(strNextKey) || "rotateZ".equals(strNextKey)) {
                j.d(dArr2, a(map, strNextKey));
            } else if ("scale".equals(strNextKey)) {
                double d = map.getDouble(strNextKey);
                j.e(dArr2, d);
                j.f(dArr2, d);
            } else if ("scaleX".equals(strNextKey)) {
                j.e(dArr2, map.getDouble(strNextKey));
            } else if ("scaleY".equals(strNextKey)) {
                j.f(dArr2, map.getDouble(strNextKey));
            } else if ("translate".equals(strNextKey)) {
                ReadableArray array2 = map.getArray(strNextKey);
                j.j(dArr2, array2.getDouble(0), array2.getDouble(1), array2.size() > 2 ? array2.getDouble(2) : 0.0d);
            } else if ("translateX".equals(strNextKey)) {
                j.i(dArr2, map.getDouble(strNextKey), 0.0d);
            } else if ("translateY".equals(strNextKey)) {
                j.i(dArr2, 0.0d, map.getDouble(strNextKey));
            } else if ("skewX".equals(strNextKey)) {
                j.g(dArr2, a(map, strNextKey));
            } else {
                if (!"skewY".equals(strNextKey)) {
                    throw new JSApplicationIllegalArgumentException("Unsupported transform type: " + strNextKey);
                }
                j.h(dArr2, a(map, strNextKey));
            }
            j.p(dArr, dArr, dArr2);
        }
    }
}
