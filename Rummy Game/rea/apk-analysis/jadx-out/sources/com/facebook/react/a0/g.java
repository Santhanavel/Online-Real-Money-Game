package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.h;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: AndroidProgressBarManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class g<T extends View, U extends com.facebook.react.uimanager.b<T> & h<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public g(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "progress":
                b2 = 3;
                break;
            case "testID":
                b2 = 6;
                break;
            case "typeAttr":
                b2 = 1;
                break;
            case "color":
                b2 = 5;
                break;
            case "indeterminate":
                b2 = 2;
                break;
            case "animating":
                b2 = 4;
                break;
            case "styleAttr":
                b2 = 0;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                ((h) this.a).setStyleAttr(t2, obj != null ? (String) obj : null);
                break;
            case 1:
                ((h) this.a).setTypeAttr(t2, obj != null ? (String) obj : null);
                break;
            case 2:
                ((h) this.a).setIndeterminate(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((h) this.a).setProgress(t2, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case 4:
                ((h) this.a).setAnimating(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 5:
                ((h) this.a).setColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 6:
                ((h) this.a).setTestID(t2, obj == null ? "" : (String) obj);
                break;
            default:
                super.b(t2, str, obj);
                break;
        }
    }
}
