package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.j;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: AndroidSwipeRefreshLayoutManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class i<T extends View, U extends com.facebook.react.uimanager.b<T> & j<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public i(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void a(T t2, String str, ReadableArray readableArray) {
        if (((str.hashCode() == 513968928 && str.equals("setNativeRefreshing")) ? (byte) 0 : (byte) -1) != 0) {
            return;
        }
        ((j) this.a).setNativeRefreshing(t2, readableArray.getBoolean(0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "enabled":
                b2 = 0;
                break;
            case "colors":
                b2 = 1;
                break;
            case "progressBackgroundColor":
                b2 = 2;
                break;
            case "progressViewOffset":
                b2 = 4;
                break;
            case "refreshing":
                b2 = 5;
                break;
            case "size":
                b2 = 3;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            ((j) this.a).setEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
            return;
        }
        if (b2 == 1) {
            ((j) this.a).setColors(t2, (ReadableArray) obj);
            return;
        }
        if (b2 == 2) {
            ((j) this.a).setProgressBackgroundColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
            return;
        }
        if (b2 == 3) {
            ((j) this.a).setSize(t2, (String) obj);
            return;
        }
        if (b2 == 4) {
            ((j) this.a).setProgressViewOffset(t2, obj == null ? 0.0f : ((Double) obj).floatValue());
        } else if (b2 != 5) {
            super.b(t2, str, obj);
        } else {
            ((j) this.a).setRefreshing(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
        }
    }
}
