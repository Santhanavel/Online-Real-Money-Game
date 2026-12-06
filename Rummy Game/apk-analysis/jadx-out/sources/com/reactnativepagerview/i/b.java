package com.reactnativepagerview.i;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.u.d.l;

/* JADX INFO: compiled from: PageScrollStateChangedEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends com.facebook.react.uimanager.events.c<b> {
    private final String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i, String str) {
        super(i);
        l.e(str, "mPageScrollState");
        this.a = str;
    }

    private final WritableMap serializeEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("pageScrollState", this.a);
        l.d(writableMapCreateMap, "eventData");
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        l.e(rCTEventEmitter, "rctEventEmitter");
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), serializeEventData());
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "topPageScrollStateChanged";
    }
}
