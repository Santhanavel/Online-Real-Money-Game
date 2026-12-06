package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.d;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: AndroidDrawerLayoutManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class c<T extends View, U extends com.facebook.react.uimanager.b<T> & d<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public c(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void a(T t2, String str, ReadableArray readableArray) {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != -258774775) {
            if (iHashCode == -83186725 && str.equals("openDrawer")) {
                b2 = 0;
            } else {
                b2 = -1;
            }
        } else if (str.equals("closeDrawer")) {
            b2 = 1;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            ((d) this.a).openDrawer(t2);
        } else {
            if (b2 != 1) {
                return;
            }
            ((d) this.a).closeDrawer(t2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "statusBarBackgroundColor":
                b2 = 5;
                break;
            case "drawerBackgroundColor":
                b2 = 1;
                break;
            case "keyboardDismissMode":
                b2 = 0;
                break;
            case "drawerWidth":
                b2 = 3;
                break;
            case "drawerPosition":
                b2 = 2;
                break;
            case "drawerLockMode":
                b2 = 4;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            ((d) this.a).setKeyboardDismissMode(t2, (String) obj);
            return;
        }
        if (b2 == 1) {
            ((d) this.a).setDrawerBackgroundColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
            return;
        }
        if (b2 == 2) {
            ((d) this.a).setDrawerPosition(t2, (String) obj);
            return;
        }
        if (b2 == 3) {
            ((d) this.a).setDrawerWidth(t2, obj == null ? null : Float.valueOf(((Double) obj).floatValue()));
            return;
        }
        if (b2 == 4) {
            ((d) this.a).setDrawerLockMode(t2, (String) obj);
        } else if (b2 != 5) {
            super.b(t2, str, obj);
        } else {
            ((d) this.a).setStatusBarBackgroundColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
        }
    }
}
