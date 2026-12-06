package com.swmansion.rnscreens.r;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ScreenTransitionProgressEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.facebook.react.uimanager.events.c<b> {
    private final float a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5324b;
    private final boolean c;
    private final short d;

    public e(int i, float f, boolean z, boolean z2, short s) {
        super(i);
        this.a = f;
        this.f5324b = z;
        this.c = z2;
        this.d = s;
    }

    @Override // com.facebook.react.uimanager.events.c
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        l.e(rCTEventEmitter, "rctEventEmitter");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("progress", this.a);
        writableMapCreateMap.putInt("closing", this.f5324b ? 1 : 0);
        writableMapCreateMap.putInt("goingForward", this.c ? 1 : 0);
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), writableMapCreateMap);
    }

    @Override // com.facebook.react.uimanager.events.c
    public short getCoalescingKey() {
        return this.d;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "topTransitionProgress";
    }
}
