package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.u;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: RNSScreenStackHeaderConfigManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class t<T extends View, U extends com.facebook.react.uimanager.b<T> & u<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public t(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:80:0x0125  */
    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        byte b2;
        switch (str) {
            case "translucent":
                b2 = 15;
                break;
            case "titleColor":
                b2 = 20;
                break;
            case "largeTitleColor":
                b2 = 14;
                break;
            case "titleFontFamily":
                b2 = 17;
                break;
            case "disableBackButtonMenu":
                b2 = 21;
                break;
            case "titleFontWeight":
                b2 = 19;
                break;
            case "hidden":
                b2 = 6;
                break;
            case "largeTitleFontSize":
                b2 = 10;
                break;
            case "direction":
                b2 = 5;
                break;
            case "largeTitleBackgroundColor":
                b2 = 12;
                break;
            case "backButtonInCustomView":
                b2 = 24;
                break;
            case "largeTitleFontFamily":
                b2 = 9;
                break;
            case "color":
                b2 = 4;
                break;
            case "title":
                b2 = 16;
                break;
            case "backTitleFontSize":
                b2 = 3;
                break;
            case "backTitleFontFamily":
                b2 = 2;
                break;
            case "hideShadow":
                b2 = 7;
                break;
            case "largeTitleFontWeight":
                b2 = 11;
                break;
            case "hideBackButton":
                b2 = 22;
                break;
            case "backgroundColor":
                b2 = 0;
                break;
            case "backTitle":
                b2 = 1;
                break;
            case "titleFontSize":
                b2 = 18;
                break;
            case "largeTitleHideShadow":
                b2 = 13;
                break;
            case "largeTitle":
                b2 = 8;
                break;
            case "topInsetEnabled":
                b2 = 23;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                ((u) this.a).setBackgroundColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 1:
                ((u) this.a).setBackTitle(t2, obj != null ? (String) obj : null);
                break;
            case 2:
                ((u) this.a).setBackTitleFontFamily(t2, obj != null ? (String) obj : null);
                break;
            case 3:
                ((u) this.a).setBackTitleFontSize(t2, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 4:
                ((u) this.a).setColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 5:
                ((u) this.a).setDirection(t2, (String) obj);
                break;
            case 6:
                ((u) this.a).setHidden(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((u) this.a).setHideShadow(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 8:
                ((u) this.a).setLargeTitle(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 9:
                ((u) this.a).setLargeTitleFontFamily(t2, obj != null ? (String) obj : null);
                break;
            case 10:
                ((u) this.a).setLargeTitleFontSize(t2, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 11:
                ((u) this.a).setLargeTitleFontWeight(t2, obj != null ? (String) obj : null);
                break;
            case 12:
                ((u) this.a).setLargeTitleBackgroundColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 13:
                ((u) this.a).setLargeTitleHideShadow(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 14:
                ((u) this.a).setLargeTitleColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 15:
                ((u) this.a).setTranslucent(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 16:
                ((u) this.a).setTitle(t2, obj != null ? (String) obj : null);
                break;
            case 17:
                ((u) this.a).setTitleFontFamily(t2, obj != null ? (String) obj : null);
                break;
            case 18:
                ((u) this.a).setTitleFontSize(t2, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case 19:
                ((u) this.a).setTitleFontWeight(t2, obj != null ? (String) obj : null);
                break;
            case 20:
                ((u) this.a).setTitleColor(t2, ColorPropConverter.getColor(obj, t2.getContext()));
                break;
            case 21:
                ((u) this.a).setDisableBackButtonMenu(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 22:
                ((u) this.a).setHideBackButton(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 23:
                ((u) this.a).setTopInsetEnabled(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 24:
                ((u) this.a).setBackButtonInCustomView(t2, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.b(t2, str, obj);
                break;
        }
    }
}
