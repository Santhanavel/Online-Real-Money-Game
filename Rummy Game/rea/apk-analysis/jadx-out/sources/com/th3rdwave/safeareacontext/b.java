package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;

/* JADX INFO: compiled from: InsetsChangeEvent.java */
/* JADX INFO: loaded from: classes3.dex */
class b extends com.facebook.react.uimanager.events.c<b> {
    private a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f5327b;

    b(int i, a aVar, c cVar) {
        super(i);
        this.a = aVar;
        this.f5327b = cVar;
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap("insets", i.b(this.a));
        writableMapCreateMap.putMap("frame", i.d(this.f5327b));
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), writableMapCreateMap);
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "topInsetsChange";
    }
}
