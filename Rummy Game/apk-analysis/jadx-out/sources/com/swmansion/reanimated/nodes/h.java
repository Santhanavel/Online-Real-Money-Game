package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: CondNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends m {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5284b;
    private final int c;

    public h(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = com.swmansion.reanimated.a.a(readableMap, "cond", "Reanimated: First argument passed to cond node is either of wrong type or is missing.");
        this.f5284b = com.swmansion.reanimated.a.a(readableMap, "ifBlock", "Reanimated: Second argument passed to cond node is either of wrong type or is missing.");
        this.c = readableMap.hasKey("elseBlock") ? com.swmansion.reanimated.a.a(readableMap, "elseBlock", "Reanimated: Second argument passed to cond node is either of wrong type or is missing.") : -1;
    }

    @Override // com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        Object objP = this.mNodesManager.p(this.a);
        if (!(objP instanceof Number) || ((Number) objP).doubleValue() == 0.0d) {
            int i = this.c;
            return i != -1 ? this.mNodesManager.p(i) : m.ZERO;
        }
        int i2 = this.f5284b;
        return i2 != -1 ? this.mNodesManager.p(i2) : m.ZERO;
    }
}
