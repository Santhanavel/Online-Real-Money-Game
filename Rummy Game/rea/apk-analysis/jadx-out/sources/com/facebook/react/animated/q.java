package com.facebook.react.animated;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: TrackingAnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
class q extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f3005e;
    private final int f;
    private final int g;
    private final int h;
    private final JavaOnlyMap i;

    q(ReadableMap readableMap, l lVar) {
        this.f3005e = lVar;
        this.f = readableMap.getInt("animationId");
        this.g = readableMap.getInt("toValue");
        this.h = readableMap.getInt("value");
        this.i = JavaOnlyMap.deepClone(readableMap.getMap("animationConfig"));
    }

    @Override // com.facebook.react.animated.b
    public String d() {
        return "TrackingAnimatedNode[" + this.d + "]: animationID: " + this.f + " toValueNode: " + this.g + " valueNode: " + this.h + " animationConfig: " + this.i;
    }

    @Override // com.facebook.react.animated.b
    public void g() {
        this.i.putDouble("toValue", ((s) this.f3005e.o(this.g)).k());
        this.f3005e.y(this.f, this.h, this.i, null);
    }
}
