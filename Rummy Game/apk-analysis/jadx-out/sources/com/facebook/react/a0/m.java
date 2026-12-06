package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.n;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: ModalHostViewManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class m<T extends View, U extends com.facebook.react.uimanager.b<T> & n<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public m(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        switch (str) {
            case "animationType":
                ((n) this.a).setAnimationType(t2, (String) obj);
                break;
            case "presentationStyle":
                ((n) this.a).setPresentationStyle(t2, (String) obj);
                break;
            case "transparent":
                ((n) this.a).setTransparent(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "statusBarTranslucent":
                ((n) this.a).setStatusBarTranslucent(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "hardwareAccelerated":
                ((n) this.a).setHardwareAccelerated(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "animated":
                ((n) this.a).setAnimated(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "supportedOrientations":
                ((n) this.a).setSupportedOrientations(t2, (ReadableArray) obj);
                break;
            case "identifier":
                ((n) this.a).setIdentifier(t2, obj != null ? ((Double) obj).intValue() : 0);
                break;
            default:
                super.b(t2, str, obj);
                break;
        }
    }
}
