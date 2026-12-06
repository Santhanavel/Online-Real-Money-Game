package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: ViewProps.java */
/* JADX INFO: loaded from: classes2.dex */
public class z0 {
    public static final int[] a = {8, 4, 5, 1, 3, 0, 2};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f3207b = {8, 7, 6, 4, 5, 1, 3, 0, 2};
    private static final HashSet<String> c = new HashSet<>(Arrays.asList("alignSelf", "alignItems", "collapsable", "flex", "flexBasis", "flexDirection", "flexGrow", "flexShrink", "flexWrap", "justifyContent", "alignContent", "display", "position", "right", "top", "bottom", "left", "start", "end", ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, "minWidth", "maxWidth", "minHeight", "maxHeight", "margin", "marginVertical", "marginHorizontal", "marginLeft", "marginRight", "marginTop", "marginBottom", "marginStart", "marginEnd", "padding", "paddingVertical", "paddingHorizontal", "paddingLeft", "paddingRight", "paddingTop", "paddingBottom", "paddingStart", "paddingEnd"));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    public static boolean a(ReadableMap readableMap, String str) {
        if (c.contains(str)) {
            return true;
        }
        if ("pointerEvents".equals(str)) {
            String string = readableMap.getString(str);
            return ReactScrollViewHelper.AUTO.equals(string) || "box-none".equals(string);
        }
        switch (str) {
            case "opacity":
                return readableMap.isNull("opacity") || readableMap.getDouble("opacity") == 1.0d;
            case "borderRadius":
                if (!readableMap.hasKey("backgroundColor") || readableMap.isNull("backgroundColor") || readableMap.getInt("backgroundColor") == 0) {
                    return !readableMap.hasKey("borderWidth") || readableMap.isNull("borderWidth") || readableMap.getDouble("borderWidth") == 0.0d;
                }
                return false;
            case "borderLeftColor":
                return !readableMap.isNull("borderLeftColor") && readableMap.getInt("borderLeftColor") == 0;
            case "borderRightColor":
                return !readableMap.isNull("borderRightColor") && readableMap.getInt("borderRightColor") == 0;
            case "borderTopColor":
                return !readableMap.isNull("borderTopColor") && readableMap.getInt("borderTopColor") == 0;
            case "borderBottomColor":
                return !readableMap.isNull("borderBottomColor") && readableMap.getInt("borderBottomColor") == 0;
            case "borderWidth":
                return readableMap.isNull("borderWidth") || readableMap.getDouble("borderWidth") == 0.0d;
            case "borderLeftWidth":
                return readableMap.isNull("borderLeftWidth") || readableMap.getDouble("borderLeftWidth") == 0.0d;
            case "borderTopWidth":
                return readableMap.isNull("borderTopWidth") || readableMap.getDouble("borderTopWidth") == 0.0d;
            case "borderRightWidth":
                return readableMap.isNull("borderRightWidth") || readableMap.getDouble("borderRightWidth") == 0.0d;
            case "borderBottomWidth":
                return readableMap.isNull("borderBottomWidth") || readableMap.getDouble("borderBottomWidth") == 0.0d;
            case "overflow":
                return readableMap.isNull("overflow") || "visible".equals(readableMap.getString("overflow"));
            default:
                return false;
        }
    }
}
