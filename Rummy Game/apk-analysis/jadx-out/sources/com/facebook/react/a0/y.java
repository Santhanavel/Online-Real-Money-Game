package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.z;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: SliderManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class y<T extends View, U extends com.facebook.react.uimanager.b<T> & z<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public y(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "maximumTrackTintColor":
                b2 = 3;
                break;
            case "thumbImage":
                b2 = 10;
                break;
            case "enabled":
                b2 = 1;
                break;
            case "minimumTrackTintColor":
                b2 = 6;
                break;
            case "maximumTrackImage":
                b2 = 2;
                break;
            case "testID":
                b2 = 9;
                break;
            case "step":
                b2 = 8;
                break;
            case "value":
                b2 = 13;
                break;
            case "disabled":
                b2 = 0;
                break;
            case "maximumValue":
                b2 = 4;
                break;
            case "trackImage":
                b2 = 12;
                break;
            case "minimumValue":
                b2 = 7;
                break;
            case "minimumTrackImage":
                b2 = 5;
                break;
            case "thumbTintColor":
                b2 = 11;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                ((z) this.a).setDisabled(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((z) this.a).setEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 2:
                ((z) this.a).setMaximumTrackImage(t2, (ReadableMap) obj);
                break;
            case 3:
                ((z) this.a).setMaximumTrackTintColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 4:
                ((z) this.a).setMaximumValue(t2, obj == null ? 1.0d : ((Double) obj).doubleValue());
                break;
            case 5:
                ((z) this.a).setMinimumTrackImage(t2, (ReadableMap) obj);
                break;
            case 6:
                ((z) this.a).setMinimumTrackTintColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 7:
                ((z) this.a).setMinimumValue(t2, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case 8:
                ((z) this.a).setStep(t2, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            case 9:
                ((z) this.a).setTestID(t2, obj == null ? "" : (String) obj);
                break;
            case 10:
                ((z) this.a).setThumbImage(t2, (ReadableMap) obj);
                break;
            case 11:
                ((z) this.a).setThumbTintColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 12:
                ((z) this.a).setTrackImage(t2, (ReadableMap) obj);
                break;
            case 13:
                ((z) this.a).setValue(t2, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                break;
            default:
                super.b(t2, str, obj);
                break;
        }
    }
}
