package com.facebook.react.animated;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: DiffClampAnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
class f extends s {
    private final l i;
    private final int j;
    private final double k;
    private final double l;
    private double m = 0.0d;

    public f(ReadableMap readableMap, l lVar) {
        this.i = lVar;
        this.j = readableMap.getInt("input");
        this.k = readableMap.getDouble("min");
        this.l = readableMap.getDouble("max");
        this.f = 0.0d;
    }

    private double n() {
        b bVarO = this.i.o(this.j);
        if (bVarO == null || !(bVarO instanceof s)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.DiffClamp node");
        }
        return ((s) bVarO).k();
    }

    @Override // com.facebook.react.animated.s, com.facebook.react.animated.b
    public String d() {
        return "DiffClampAnimatedNode[" + this.d + "]: InputNodeTag: " + this.j + " min: " + this.k + " max: " + this.l + " lastValue: " + this.m + " super: " + super.d();
    }

    @Override // com.facebook.react.animated.b
    public void g() {
        double dN = n();
        double d = dN - this.m;
        this.m = dN;
        this.f = Math.min(Math.max(this.f + d, this.k), this.l);
    }
}
