package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.b;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: AndroidDialogPickerManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class a<T extends View, U extends com.facebook.react.uimanager.b<T> & b<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public a(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "enabled":
                b2 = 2;
                break;
            case "prompt":
                b2 = 4;
                break;
            case "color":
                b2 = 0;
                break;
            case "items":
                b2 = 3;
                break;
            case "selected":
                b2 = 5;
                break;
            case "backgroundColor":
                b2 = 1;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            ((b) this.a).setColor(t2, obj != null ? Integer.valueOf(((Double) obj).intValue()) : null);
            return;
        }
        if (b2 == 1) {
            ((b) this.a).setBackgroundColor(t2, obj != null ? Integer.valueOf(((Double) obj).intValue()) : null);
            return;
        }
        if (b2 == 2) {
            ((b) this.a).setEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
            return;
        }
        if (b2 == 3) {
            ((b) this.a).setItems(t2, (ReadableArray) obj);
            return;
        }
        if (b2 == 4) {
            ((b) this.a).setPrompt(t2, obj == null ? "" : (String) obj);
        } else if (b2 != 5) {
            super.b(t2, str, obj);
        } else {
            ((b) this.a).setSelected(t2, obj != null ? ((Double) obj).intValue() : 0);
        }
    }
}
