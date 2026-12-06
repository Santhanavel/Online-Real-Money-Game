package com.swmansion.rnscreens.r;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.u.d.l;

/* JADX INFO: compiled from: HeaderBackButtonClickedEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.facebook.react.uimanager.events.c<b> {
    public a(int i) {
        super(i);
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        l.e(rCTEventEmitter, "rctEventEmitter");
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), Arguments.createMap());
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "topHeaderBackButtonClickedEvent";
    }
}
