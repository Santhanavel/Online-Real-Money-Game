package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.l;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: AndroidSwitchManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class k<T extends View, U extends com.facebook.react.uimanager.b<T> & l<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public k(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void a(T t2, String str, ReadableArray readableArray) {
        if (((str.hashCode() == -669744680 && str.equals("setNativeValue")) ? (byte) 0 : (byte) -1) != 0) {
            return;
        }
        ((l) this.a).setNativeValue(t2, readableArray.getBoolean(0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        switch (str) {
            case "disabled":
                ((l) this.a).setDisabled(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "enabled":
                ((l) this.a).setEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "thumbColor":
                ((l) this.a).setThumbColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case "trackColorForFalse":
                ((l) this.a).setTrackColorForFalse(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case "trackColorForTrue":
                ((l) this.a).setTrackColorForTrue(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case "value":
                ((l) this.a).setValue(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "on":
                ((l) this.a).setOn(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "thumbTintColor":
                ((l) this.a).setThumbTintColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case "trackTintColor":
                ((l) this.a).setTrackTintColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            default:
                super.b(t2, str, obj);
                break;
        }
    }
}
