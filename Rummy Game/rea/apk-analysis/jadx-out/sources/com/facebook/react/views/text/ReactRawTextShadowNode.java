package com.facebook.react.views.text;

import com.facebook.react.uimanager.b1.a;
import com.facebook.react.uimanager.x;

/* JADX INFO: loaded from: classes2.dex */
public class ReactRawTextShadowNode extends x {
    public static final String PROP_TEXT = "text";
    private String mText = null;

    public String getText() {
        return this.mText;
    }

    @Override // com.facebook.react.uimanager.x, com.facebook.react.uimanager.w
    public boolean isVirtual() {
        return true;
    }

    @a(name = "text")
    public void setText(String str) {
        this.mText = str;
        markUpdated();
    }

    @Override // com.facebook.react.uimanager.x
    public String toString() {
        return getViewClass() + " [text: " + this.mText + "]";
    }
}
