package com.facebook.react.views.swiperefresh;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.c;

/* JADX INFO: loaded from: classes2.dex */
public class RefreshEvent extends c<RefreshEvent> {
    @Deprecated
    protected RefreshEvent(int i) {
        this(-1, i);
    }

    @Override // com.facebook.react.uimanager.events.c
    protected WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "topRefresh";
    }

    protected RefreshEvent(int i, int i2) {
        super(i, i2);
    }
}
