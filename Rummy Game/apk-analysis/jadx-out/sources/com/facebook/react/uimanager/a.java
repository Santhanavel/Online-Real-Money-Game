package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: BaseViewManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T extends View, U extends b<T>> implements u0<T> {
    protected final U a;

    public a(U u2) {
        this.a = u2;
    }

    @Override // com.facebook.react.uimanager.u0
    public void a(T t2, String str, ReadableArray readableArray) {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:83:0x0131  */
    @Override // com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "translateX":
                b2 = 23;
                break;
            case "translateY":
                b2 = 24;
                break;
            case "shadowColor":
                b2 = 13;
                break;
            case "opacity":
                b2 = 16;
                break;
            case "borderTopLeftRadius":
                b2 = 10;
                break;
            case "scaleX":
                b2 = 19;
                break;
            case "scaleY":
                b2 = 20;
                break;
            case "testID":
                b2 = 21;
                break;
            case "zIndex":
                b2 = 25;
                break;
            case "accessibilityHint":
                b2 = 1;
                break;
            case "accessibilityRole":
                b2 = 4;
                break;
            case "renderToHardwareTextureAndroid":
                b2 = 17;
                break;
            case "rotation":
                b2 = 18;
                break;
            case "elevation":
                b2 = 12;
                break;
            case "accessibilityLiveRegion":
                b2 = 3;
                break;
            case "borderTopRightRadius":
                b2 = 11;
                break;
            case "borderBottomLeftRadius":
                b2 = 8;
                break;
            case "borderBottomRightRadius":
                b2 = 9;
                break;
            case "importantForAccessibility":
                b2 = 14;
                break;
            case "transform":
                b2 = 22;
                break;
            case "accessibilityLabel":
                b2 = 2;
                break;
            case "accessibilityState":
                b2 = 5;
                break;
            case "backgroundColor":
                b2 = 6;
                break;
            case "borderRadius":
                b2 = 7;
                break;
            case "accessibilityActions":
                b2 = 0;
                break;
            case "nativeID":
                b2 = 15;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                this.a.setAccessibilityActions(t2, (ReadableArray) obj);
                break;
            case 1:
                this.a.setAccessibilityHint(t2, (String) obj);
                break;
            case 2:
                this.a.setAccessibilityLabel(t2, (String) obj);
                break;
            case 3:
                this.a.setAccessibilityLiveRegion(t2, (String) obj);
                break;
            case 4:
                this.a.setAccessibilityRole(t2, (String) obj);
                break;
            case 5:
                this.a.setViewState(t2, (ReadableMap) obj);
                break;
            case 6:
                this.a.setBackgroundColor(t2, obj != null ? ColorPropConverter.getColor(obj, t2.getContext()).intValue() : 0);
                break;
            case 7:
                this.a.setBorderRadius(t2, obj != null ? ((Double) obj).floatValue() : Float.NaN);
                break;
            case 8:
                this.a.setBorderBottomLeftRadius(t2, obj != null ? ((Double) obj).floatValue() : Float.NaN);
                break;
            case 9:
                this.a.setBorderBottomRightRadius(t2, obj != null ? ((Double) obj).floatValue() : Float.NaN);
                break;
            case 10:
                this.a.setBorderTopLeftRadius(t2, obj != null ? ((Double) obj).floatValue() : Float.NaN);
                break;
            case 11:
                this.a.setBorderTopRightRadius(t2, obj != null ? ((Double) obj).floatValue() : Float.NaN);
                break;
            case 12:
                this.a.setElevation(t2, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 13:
                this.a.setShadowColor(t2, obj != null ? ColorPropConverter.getColor(obj, t2.getContext()).intValue() : 0);
                break;
            case 14:
                this.a.setImportantForAccessibility(t2, (String) obj);
                break;
            case 15:
                this.a.setNativeId(t2, (String) obj);
                break;
            case 16:
                this.a.setOpacity(t2, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 17:
                this.a.setRenderToHardwareTexture(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 18:
                this.a.setRotation(t2, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 19:
                this.a.setScaleX(t2, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 20:
                this.a.setScaleY(t2, obj != null ? ((Double) obj).floatValue() : 1.0f);
                break;
            case 21:
                this.a.setTestId(t2, (String) obj);
                break;
            case 22:
                this.a.setTransform(t2, (ReadableArray) obj);
                break;
            case 23:
                this.a.setTranslateX(t2, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 24:
                this.a.setTranslateY(t2, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
            case 25:
                this.a.setZIndex(t2, obj != null ? ((Double) obj).floatValue() : 0.0f);
                break;
        }
    }
}
