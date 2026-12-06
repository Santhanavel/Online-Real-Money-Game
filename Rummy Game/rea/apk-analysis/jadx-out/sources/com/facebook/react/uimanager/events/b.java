package com.facebook.react.uimanager.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.o;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.facebook.react.views.textinput.ReactContentSizeChangedEvent;

/* JADX INFO: compiled from: ContentSizeChangeEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends c<b> {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3133b;

    @Deprecated
    public b(int i, int i2, int i3) {
        this(-1, i, i2, i3);
    }

    @Override // com.facebook.react.uimanager.events.c
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, o.a(this.a));
        writableMapCreateMap.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, o.a(this.f3133b));
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return ReactContentSizeChangedEvent.EVENT_NAME;
    }

    public b(int i, int i2, int i3, int i4) {
        super(i, i2);
        this.a = i3;
        this.f3133b = i4;
    }
}
