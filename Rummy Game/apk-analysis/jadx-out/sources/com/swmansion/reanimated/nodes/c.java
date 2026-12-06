package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: BlockNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends m {
    private final int[] a;

    public c(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = com.swmansion.reanimated.e.a(readableMap.getArray("block"));
    }

    @Override // com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        Object objValue = null;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                return objValue;
            }
            objValue = this.mNodesManager.o(iArr[i], m.class).value();
            i++;
        }
    }
}
