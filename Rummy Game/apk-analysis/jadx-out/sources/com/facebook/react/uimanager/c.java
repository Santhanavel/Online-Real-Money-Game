package com.facebook.react.uimanager;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DisplayMetricsHolder.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static DisplayMetrics a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DisplayMetrics f3128b;

    public static Map<String, Map<String, Object>> a(double d) {
        com.facebook.infer.annotation.a.b((a == null || f3128b == null) ? false : true, "DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        HashMap map = new HashMap();
        map.put("windowPhysicalPixels", c(a, d));
        map.put("screenPhysicalPixels", c(f3128b, d));
        return map;
    }

    public static WritableNativeMap b(double d) {
        com.facebook.infer.annotation.a.b((a == null || f3128b == null) ? false : true, "DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("windowPhysicalPixels", d(a, d));
        writableNativeMap.putMap("screenPhysicalPixels", d(f3128b, d));
        return writableNativeMap;
    }

    private static Map<String, Object> c(DisplayMetrics displayMetrics, double d) {
        HashMap map = new HashMap();
        map.put(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, Integer.valueOf(displayMetrics.widthPixels));
        map.put(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, Integer.valueOf(displayMetrics.heightPixels));
        map.put("scale", Float.valueOf(displayMetrics.density));
        map.put("fontScale", Double.valueOf(d));
        map.put("densityDpi", Integer.valueOf(displayMetrics.densityDpi));
        return map;
    }

    private static WritableNativeMap d(DisplayMetrics displayMetrics, double d) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, displayMetrics.widthPixels);
        writableNativeMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, displayMetrics.heightPixels);
        writableNativeMap.putDouble("scale", displayMetrics.density);
        writableNativeMap.putDouble("fontScale", d);
        writableNativeMap.putDouble("densityDpi", displayMetrics.densityDpi);
        return writableNativeMap;
    }

    public static DisplayMetrics e() {
        return f3128b;
    }

    @Deprecated
    public static DisplayMetrics f() {
        return a;
    }

    public static void g(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        j(displayMetrics);
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        com.facebook.infer.annotation.a.d(windowManager, "WindowManager is null!");
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics2);
        i(displayMetrics2);
    }

    public static void h(Context context) {
        if (e() != null) {
            return;
        }
        g(context);
    }

    public static void i(DisplayMetrics displayMetrics) {
        f3128b = displayMetrics;
    }

    public static void j(DisplayMetrics displayMetrics) {
        a = displayMetrics;
    }
}
