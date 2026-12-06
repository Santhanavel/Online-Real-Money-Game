package com.facebook.react.a0;

import android.view.View;
import com.facebook.react.a0.w;
import com.facebook.react.uimanager.b;

/* JADX INFO: compiled from: RNSScreenStackHeaderSubviewManagerDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public class v<T extends View, U extends com.facebook.react.uimanager.b<T> & w<T>> extends com.facebook.react.uimanager.a<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public v(com.facebook.react.uimanager.b bVar) {
        super(bVar);
    }

    @Override // com.facebook.react.uimanager.a, com.facebook.react.uimanager.u0
    public void b(T t2, String str, Object obj) {
        if (((str.hashCode() == 3575610 && str.equals("type")) ? (byte) 0 : (byte) -1) != 0) {
            super.b(t2, str, obj);
        } else {
            ((w) this.a).setType(t2, (String) obj);
        }
    }
}
