package com.facebook.react.views.modal;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.c;

/* JADX INFO: loaded from: classes2.dex */
class ShowEvent extends c<ShowEvent> {
    public static final String EVENT_NAME = "topShow";

    @Deprecated
    protected ShowEvent(int i) {
        this(-1, i);
    }

    @Override // com.facebook.react.uimanager.events.c
    protected WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return EVENT_NAME;
    }

    protected ShowEvent(int i, int i2) {
        super(i, i2);
    }
}
