package com.reactnativepagerview.i;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.u.d.l;

/* JADX INFO: compiled from: PageScrollEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.facebook.react.uimanager.events.c<a> {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f5162b;

    public a(int i, int i2, float f) {
        super(i);
        this.a = i2;
        this.f5162b = (Float.isInfinite(f) || Float.isNaN(f)) ? 0.0f : f;
    }

    private final WritableMap serializeEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("position", this.a);
        writableMapCreateMap.putDouble("offset", this.f5162b);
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
        return "topPageScroll";
    }
}
