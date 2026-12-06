package com.facebook.react.views.modal;

import android.graphics.Point;
import com.facebook.react.uimanager.i;
import com.facebook.react.uimanager.x;

/* JADX INFO: loaded from: classes2.dex */
class ModalHostShadowNode extends i {
    @Override // com.facebook.react.uimanager.x, com.facebook.react.uimanager.w
    public void addChildAt(x xVar, int i) {
        super.addChildAt(xVar, i);
        Point modalHostSize = ModalHostHelper.getModalHostSize(getThemedContext());
        xVar.setStyleWidth(modalHostSize.x);
        xVar.setStyleHeight(modalHostSize.y);
    }
}
