package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.p;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: RNGestureHandlerButtonManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class o<T extends View, U extends com.facebook.react.uimanager.b<T> & p<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public o(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        switch (str) {
            case "exclusive":
                ((p) this.a).setExclusive(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "foreground":
                ((p) this.a).setForeground(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "borderless":
                ((p) this.a).setBorderless(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "enabled":
                ((p) this.a).setEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case "rippleColor":
                ((p) this.a).setRippleColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case "rippleRadius":
                ((p) this.a).setRippleRadius(t2, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case "touchSoundDisabled":
                ((p) this.a).setTouchSoundDisabled(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.b(t2, str, obj);
                break;
        }
    }
}
