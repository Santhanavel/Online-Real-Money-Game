package com.facebook.react.views.view;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.c;

/* JADX INFO: loaded from: classes2.dex */
public class ViewGroupClickEvent extends c<ViewGroupClickEvent> {
    private static final String EVENT_NAME = "topClick";

    @Deprecated
    public ViewGroupClickEvent(int i) {
        this(-1, i);
    }

    @Override // com.facebook.react.uimanager.events.c
    public boolean canCoalesce() {
        return false;
    }

    @Override // com.facebook.react.uimanager.events.c
    protected WritableMap getEventData() {
        return Arguments.createMap();
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return EVENT_NAME;
    }

    public ViewGroupClickEvent(int i, int i2) {
        super(i, i2);
    }
}
