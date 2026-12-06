package com.facebook.react.views.drawer.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.c;

/* JADX INFO: loaded from: classes2.dex */
public class DrawerClosedEvent extends c<DrawerClosedEvent> {
    public static final String EVENT_NAME = "topDrawerClose";

    @Deprecated
    public DrawerClosedEvent(int i) {
        this(-1, i);
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // com.facebook.react.uimanager.events.c
    protected WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return EVENT_NAME;
    }

    public DrawerClosedEvent(int i, int i2) {
        super(i, i2);
    }
}
