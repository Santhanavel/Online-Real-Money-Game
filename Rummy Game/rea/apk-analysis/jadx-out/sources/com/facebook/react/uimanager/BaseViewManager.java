package com.facebook.react.uimanager;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.R$id;
import com.facebook.react.R$string;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.i;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseViewManager<T extends View, C extends i> extends ViewManager<T, C> implements b<T> {
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    public static final Map<String, Integer> sStateDescription;
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static j.a sMatrixDecompositionContext = new j.a();
    private static double[] sTransformDecompositionArray = new double[16];

    static {
        HashMap map = new HashMap();
        sStateDescription = map;
        map.put(STATE_BUSY, Integer.valueOf(R$string.state_busy_description));
        sStateDescription.put(STATE_EXPANDED, Integer.valueOf(R$string.state_expanded_description));
        sStateDescription.put("collapsed", Integer.valueOf(R$string.state_collapsed_description));
    }

    private void logUnsupportedPropertyWarning(String str) {
        p1.b.d.d.a.H("ReactNative", "%s doesn't support property '%s'", getName(), str);
    }

    private static void resetTransformProperty(View view) {
        view.setTranslationX(o.c(0.0f));
        view.setTranslationY(o.c(0.0f));
        view.setRotation(0.0f);
        view.setRotationX(0.0f);
        view.setRotationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setCameraDistance(0.0f);
    }

    private static float sanitizeFloatPropertyValue(float f) {
        if (f >= -3.4028235E38f && f <= Float.MAX_VALUE) {
            return f;
        }
        if (f < -3.4028235E38f || f == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f > Float.MAX_VALUE || f == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f);
    }

    private static void setTransformProperty(View view, ReadableArray readableArray) {
        sMatrixDecompositionContext.a();
        i0.b(readableArray, sTransformDecompositionArray);
        j.k(sTransformDecompositionArray, sMatrixDecompositionContext);
        view.setTranslationX(o.c(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.d[0])));
        view.setTranslationY(o.c(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.d[1])));
        view.setRotation(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.f3146e[2]));
        view.setRotationX(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.f3146e[0]));
        view.setRotationY(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.f3146e[1]));
        view.setScaleX(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.f3145b[0]));
        view.setScaleY(sanitizeFloatPropertyValue((float) sMatrixDecompositionContext.f3145b[1]));
        double[] dArr = sMatrixDecompositionContext.a;
        if (dArr.length > 2) {
            float f = (float) dArr[2];
            if (f == 0.0f) {
                f = 7.8125E-4f;
            }
            float f3 = (-1.0f) / f;
            float f4 = c.e().density;
            view.setCameraDistance(sanitizeFloatPropertyValue(f4 * f4 * f3 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER));
        }
    }

    private void updateViewAccessibility(T t2) {
        ReactAccessibilityDelegate.b(t2);
    }

    private void updateViewContentDescription(T t2) {
        Dynamic dynamic;
        String str = (String) t2.getTag(R$id.accessibility_label);
        ReadableMap readableMap = (ReadableMap) t2.getTag(R$id.accessibility_state);
        String str2 = (String) t2.getTag(R$id.accessibility_hint);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t2.getTag(R$id.accessibility_value);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(strNextKey);
                if (strNextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t2.getContext().getString(R$string.state_mixed_description));
                } else if (strNextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t2.getContext().getString(R$string.state_busy_description));
                } else if (strNextKey.equals(STATE_EXPANDED) && dynamic2.getType() == ReadableType.Boolean) {
                    arrayList.add(t2.getContext().getString(dynamic2.asBoolean() ? R$string.state_expanded_description : R$string.state_collapsed_description));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey("text") && (dynamic = readableMap2.getDynamic("text")) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (arrayList.size() > 0) {
            t2.setContentDescription(TextUtils.join(", ", arrayList));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b("topAccessibilityAction", com.facebook.react.common.c.d("registrationName", "onAccessibilityAction"));
        return bVarA.a();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void onAfterUpdateTransaction(T t2) {
        super.onAfterUpdateTransaction(t2);
        updateViewAccessibility(t2);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "accessibilityActions")
    public void setAccessibilityActions(T t2, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t2.setTag(R$id.accessibility_actions, readableArray);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "accessibilityHint")
    public void setAccessibilityHint(T t2, String str) {
        t2.setTag(R$id.accessibility_hint, str);
        updateViewContentDescription(t2);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "accessibilityLabel")
    public void setAccessibilityLabel(T t2, String str) {
        t2.setTag(R$id.accessibility_label, str);
        updateViewContentDescription(t2);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "accessibilityLiveRegion")
    public void setAccessibilityLiveRegion(T t2, String str) {
        if (str == null || str.equals("none")) {
            androidx.core.view.w.r0(t2, 0);
        } else if (str.equals("polite")) {
            androidx.core.view.w.r0(t2, 1);
        } else if (str.equals("assertive")) {
            androidx.core.view.w.r0(t2, 2);
        }
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "accessibilityRole")
    public void setAccessibilityRole(T t2, String str) {
        if (str == null) {
            return;
        }
        t2.setTag(R$id.accessibility_role, ReactAccessibilityDelegate.AccessibilityRole.fromValue(str));
    }

    @com.facebook.react.uimanager.b1.a(name = "accessibilityValue")
    public void setAccessibilityValue(T t2, ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        t2.setTag(R$id.accessibility_value, readableMap);
        if (readableMap.hasKey("text")) {
            updateViewContentDescription(t2);
        }
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(customType = "Color", defaultInt = 0, name = "backgroundColor")
    public void setBackgroundColor(T t2, int i) {
        t2.setBackgroundColor(i);
    }

    @Override // com.facebook.react.uimanager.b
    public void setBorderBottomLeftRadius(T t2, float f) {
        logUnsupportedPropertyWarning("borderBottomLeftRadius");
    }

    @Override // com.facebook.react.uimanager.b
    public void setBorderBottomRightRadius(T t2, float f) {
        logUnsupportedPropertyWarning("borderBottomRightRadius");
    }

    @Override // com.facebook.react.uimanager.b
    public void setBorderRadius(T t2, float f) {
        logUnsupportedPropertyWarning("borderRadius");
    }

    @Override // com.facebook.react.uimanager.b
    public void setBorderTopLeftRadius(T t2, float f) {
        logUnsupportedPropertyWarning("borderTopLeftRadius");
    }

    @Override // com.facebook.react.uimanager.b
    public void setBorderTopRightRadius(T t2, float f) {
        logUnsupportedPropertyWarning("borderTopRightRadius");
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "elevation")
    public void setElevation(T t2, float f) {
        androidx.core.view.w.w0(t2, o.c(f));
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "importantForAccessibility")
    public void setImportantForAccessibility(T t2, String str) {
        if (str == null || str.equals(ReactScrollViewHelper.AUTO)) {
            androidx.core.view.w.y0(t2, 0);
            return;
        }
        if (str.equals("yes")) {
            androidx.core.view.w.y0(t2, 1);
        } else if (str.equals("no")) {
            androidx.core.view.w.y0(t2, 2);
        } else if (str.equals("no-hide-descendants")) {
            androidx.core.view.w.y0(t2, 4);
        }
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "nativeID")
    public void setNativeId(T t2, String str) {
        t2.setTag(R$id.view_tag_native_id, str);
        com.facebook.react.uimanager.e1.a.b(t2);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(T t2, float f) {
        t2.setAlpha(f);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "renderToHardwareTextureAndroid")
    public void setRenderToHardwareTexture(T t2, boolean z) {
        t2.setLayerType(z ? 2 : 0, null);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "rotation")
    @Deprecated
    public void setRotation(T t2, float f) {
        t2.setRotation(f);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "scaleX")
    @Deprecated
    public void setScaleX(T t2, float f) {
        t2.setScaleX(f);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(defaultFloat = 1.0f, name = "scaleY")
    @Deprecated
    public void setScaleY(T t2, float f) {
        t2.setScaleY(f);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(T t2, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            t2.setOutlineAmbientShadowColor(i);
            t2.setOutlineSpotShadowColor(i);
        }
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "testID")
    public void setTestId(T t2, String str) {
        t2.setTag(R$id.react_test_id, str);
        t2.setTag(str);
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "transform")
    public void setTransform(T t2, ReadableArray readableArray) {
        if (readableArray == null) {
            resetTransformProperty(t2);
        } else {
            setTransformProperty(t2, readableArray);
        }
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(defaultFloat = 0.0f, name = "translateX")
    @Deprecated
    public void setTranslateX(T t2, float f) {
        t2.setTranslationX(o.c(f));
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(defaultFloat = 0.0f, name = "translateY")
    @Deprecated
    public void setTranslateY(T t2, float f) {
        t2.setTranslationY(o.c(f));
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "accessibilityState")
    public void setViewState(T t2, ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey("selected")) {
            boolean zIsSelected = t2.isSelected();
            boolean z = readableMap.getBoolean("selected");
            t2.setSelected(z);
            if (t2.isAccessibilityFocused() && zIsSelected && !z) {
                t2.announceForAccessibility(t2.getContext().getString(R$string.state_unselected_description));
            }
        } else {
            t2.setSelected(false);
        }
        t2.setTag(R$id.accessibility_state, readableMap);
        t2.setEnabled(true);
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (strNextKey.equals(STATE_BUSY) || strNextKey.equals(STATE_EXPANDED) || (strNextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t2);
                return;
            } else if (t2.isAccessibilityFocused()) {
                t2.sendAccessibilityEvent(1);
            }
        }
    }

    @Override // com.facebook.react.uimanager.b
    @com.facebook.react.uimanager.b1.a(name = "zIndex")
    public void setZIndex(T t2, float f) {
        ViewGroupManager.setViewZIndex(t2, Math.round(f));
        ViewParent parent = t2.getParent();
        if (parent instanceof a0) {
            ((a0) parent).updateDrawingOrder();
        }
    }
}
