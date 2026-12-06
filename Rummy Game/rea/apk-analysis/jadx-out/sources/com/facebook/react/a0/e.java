package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.f;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: AndroidDropdownPickerManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class e<T extends View, U extends com.facebook.react.uimanager.b<T> & f<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public e(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "enabled":
                b2 = 1;
                break;
            case "prompt":
                b2 = 3;
                break;
            case "color":
                b2 = 0;
                break;
            case "items":
                b2 = 2;
                break;
            case "selected":
                b2 = 4;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            ((f) this.a).setColor(t2, obj == null ? null : Integer.valueOf(((Double) obj).intValue()));
            return;
        }
        if (b2 == 1) {
            ((f) this.a).setEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
            return;
        }
        if (b2 == 2) {
            ((f) this.a).setItems(t2, (ReadableArray) obj);
            return;
        }
        if (b2 == 3) {
            ((f) this.a).setPrompt(t2, obj == null ? "" : (String) obj);
        } else if (b2 != 4) {
            super.b(t2, str, obj);
        } else {
            ((f) this.a).setSelected(t2, obj != null ? ((Double) obj).intValue() : 0);
        }
    }
}
