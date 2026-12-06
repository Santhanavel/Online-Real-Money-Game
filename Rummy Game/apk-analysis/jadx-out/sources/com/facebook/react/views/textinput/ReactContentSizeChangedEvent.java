package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.c;
import com.facebook.react.views.text.ReactBaseTextShadowNode;

/* JADX INFO: loaded from: classes2.dex */
public class ReactContentSizeChangedEvent extends c<ReactTextChangedEvent> {
    public static final String EVENT_NAME = "topContentSizeChange";
    private float mContentHeight;
    private float mContentWidth;

    @Deprecated
    public ReactContentSizeChangedEvent(int i, float f, float f3) {
        this(-1, i, f, f3);
    }

    @Override // com.facebook.react.uimanager.events.c
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, this.mContentWidth);
        writableMapCreateMap2.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, this.mContentHeight);
        writableMapCreateMap.putMap("contentSize", writableMapCreateMap2);
        writableMapCreateMap.putInt("target", getViewTag());
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return EVENT_NAME;
    }

    public ReactContentSizeChangedEvent(int i, int i2, float f, float f3) {
        super(i, i2);
        this.mContentWidth = f;
        this.mContentHeight = f3;
    }
}
