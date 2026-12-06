package com.reactnativecommunity.webview.e;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.u.d.l;

/* JADX INFO: compiled from: TopShouldStartLoadWithRequestEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.facebook.react.uimanager.events.c<h> {
    private final WritableMap a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i, WritableMap writableMap) {
        super(i);
        l.f(writableMap, "mData");
        this.a = writableMap;
        writableMap.putString("navigationType", "other");
        this.a.putBoolean("isTopFrame", true);
    }

    @Override // com.facebook.react.uimanager.events.c
    public boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        l.f(rCTEventEmitter, "rctEventEmitter");
        rCTEventEmitter.receiveEvent(getViewTag(), "topShouldStartLoadWithRequest", this.a);
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "topShouldStartLoadWithRequest";
    }
}
