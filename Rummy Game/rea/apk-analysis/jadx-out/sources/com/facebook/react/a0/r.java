package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.s;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: RNSScreenManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class r<T extends View, U extends com.facebook.react.uimanager.b<T> & s<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public r(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "gestureEnabled":
                b2 = 2;
                break;
            case "navigationBarHidden":
                b2 = 11;
                break;
            case "statusBarTranslucent":
                b2 = 8;
                break;
            case "stackPresentation":
                b2 = 0;
                break;
            case "activityState":
                b2 = 13;
                break;
            case "statusBarColor":
                b2 = 6;
                break;
            case "statusBarStyle":
                b2 = 7;
                break;
            case "stackAnimation":
                b2 = 1;
                break;
            case "navigationBarColor":
                b2 = 10;
                break;
            case "replaceAnimation":
                b2 = 3;
                break;
            case "statusBarHidden":
                b2 = 9;
                break;
            case "screenOrientation":
                b2 = 4;
                break;
            case "statusBarAnimation":
                b2 = 5;
                break;
            case "nativeBackButtonDismissalEnabled":
                b2 = 12;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                ((s) this.a).setStackPresentation(t2, (String) obj);
                break;
            case 1:
                ((s) this.a).setStackAnimation(t2, (String) obj);
                break;
            case 2:
                ((s) this.a).setGestureEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 3:
                ((s) this.a).setReplaceAnimation(t2, (String) obj);
                break;
            case 4:
                ((s) this.a).setScreenOrientation(t2, obj != null ? (String) obj : null);
                break;
            case 5:
                ((s) this.a).setStatusBarAnimation(t2, obj != null ? (String) obj : null);
                break;
            case 6:
                ((s) this.a).setStatusBarColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 7:
                ((s) this.a).setStatusBarStyle(t2, obj != null ? (String) obj : null);
                break;
            case 8:
                ((s) this.a).setStatusBarTranslucent(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 9:
                ((s) this.a).setStatusBarHidden(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 10:
                ((s) this.a).setNavigationBarColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 11:
                ((s) this.a).setNavigationBarHidden(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 12:
                ((s) this.a).setNativeBackButtonDismissalEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 13:
                ((s) this.a).setActivityState(t2, obj != null ? ((Double) obj).intValue() : -1);
                break;
            default:
                super.b(t2, str, obj);
                break;
        }
    }
}
