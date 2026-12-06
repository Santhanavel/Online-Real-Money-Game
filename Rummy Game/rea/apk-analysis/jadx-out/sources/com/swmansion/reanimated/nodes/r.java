package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: SetNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class r extends m {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5293b;

    public r(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = com.swmansion.reanimated.a.a(readableMap, "what", "Reanimated: First argument passed to set node is either of wrong type or is missing.");
        this.f5293b = com.swmansion.reanimated.a.a(readableMap, "value", "Reanimated: Second argument passed to set node is either of wrong type or is missing.");
    }

    @Override // com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        Object objP = this.mNodesManager.p(this.f5293b);
        ((u) this.mNodesManager.o(this.a, u.class)).c(objP);
        return objP;
    }
}
