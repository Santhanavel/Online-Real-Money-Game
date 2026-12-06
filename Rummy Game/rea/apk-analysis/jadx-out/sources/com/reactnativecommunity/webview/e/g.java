package com.reactnativecommunity.webview.e;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.u.d.l;

/* JADX INFO: compiled from: TopRenderProcessGoneEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.facebook.react.uimanager.events.c<g> {
    private final WritableMap a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i, WritableMap writableMap) {
        super(i);
        l.f(writableMap, "mEventData");
        this.a = writableMap;
    }

    @Override // com.facebook.react.uimanager.events.c
    public boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        l.f(rCTEventEmitter, "rctEventEmitter");
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), this.a);
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "topRenderProcessGone";
    }
}
