package com.facebook.react.animated;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: ModulusAnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
class j extends s {
    private final l i;
    private final int j;
    private final double k;

    public j(ReadableMap readableMap, l lVar) {
        this.i = lVar;
        this.j = readableMap.getInt("input");
        this.k = readableMap.getDouble("modulus");
    }

    @Override // com.facebook.react.animated.s, com.facebook.react.animated.b
    public String d() {
        return "NativeAnimatedNodesManager[" + this.d + "] inputNode: " + this.j + " modulus: " + this.k + " super: " + super.d();
    }

    @Override // com.facebook.react.animated.b
    public void g() {
        b bVarO = this.i.o(this.j);
        if (bVarO == null || !(bVarO instanceof s)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.modulus node");
        }
        double dK = ((s) bVarO).k();
        double d = this.k;
        this.f = ((dK % d) + d) % d;
    }
}
