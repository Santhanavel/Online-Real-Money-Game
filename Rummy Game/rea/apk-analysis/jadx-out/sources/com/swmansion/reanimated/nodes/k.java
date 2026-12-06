package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: FunctionNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class k extends m {
    private final int a;

    public k(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = readableMap.getInt("what");
    }

    @Override // com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        return this.mNodesManager.o(this.a, m.class).value();
    }
}
