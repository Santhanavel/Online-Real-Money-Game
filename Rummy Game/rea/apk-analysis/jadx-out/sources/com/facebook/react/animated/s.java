package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: ValueAnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
class s extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f3009e;
    double f;
    double g;
    private c h;

    public s() {
        this.f3009e = null;
        this.f = Double.NaN;
        this.g = 0.0d;
    }

    @Override // com.facebook.react.animated.b
    public String d() {
        return "ValueAnimatedNode[" + this.d + "]: value: " + this.f + " offset: " + this.g;
    }

    public void h() {
        this.g += this.f;
        this.f = 0.0d;
    }

    public void i() {
        this.f += this.g;
        this.g = 0.0d;
    }

    public Object j() {
        return this.f3009e;
    }

    public double k() {
        if (Double.isNaN(this.g + this.f)) {
            g();
        }
        return this.g + this.f;
    }

    public void l() {
        c cVar = this.h;
        if (cVar == null) {
            return;
        }
        cVar.a(k());
    }

    public void m(c cVar) {
        this.h = cVar;
    }

    public s(ReadableMap readableMap) {
        this.f3009e = null;
        this.f = Double.NaN;
        this.g = 0.0d;
        this.f = readableMap.getDouble("value");
        this.g = readableMap.getDouble("offset");
    }
}
