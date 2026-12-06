package com.facebook.react.views.text;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.d;
import com.facebook.react.uimanager.m0;
import com.facebook.react.views.view.ViewGroupClickEvent;

/* JADX INFO: loaded from: classes2.dex */
class ReactClickableSpan extends ClickableSpan implements ReactSpan {
    private final int mForegroundColor;
    private final int mReactTag;

    ReactClickableSpan(int i, int i2) {
        this.mReactTag = i;
        this.mForegroundColor = i2;
    }

    public int getReactTag() {
        return this.mReactTag;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ReactContext reactContext = (ReactContext) view.getContext();
        d dVarB = m0.b(reactContext, this.mReactTag);
        if (dVarB != null) {
            dVarB.c(new ViewGroupClickEvent(m0.d(reactContext), this.mReactTag));
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.mForegroundColor);
        textPaint.setUnderlineText(false);
    }
}
