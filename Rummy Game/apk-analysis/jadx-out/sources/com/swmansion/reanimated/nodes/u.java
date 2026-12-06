package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;

/* JADX INFO: compiled from: ValueNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class u extends m {
    private Object a;

    public u(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        if (readableMap == null || !readableMap.hasKey("value")) {
            this.a = null;
            return;
        }
        ReadableType type = readableMap.getType("value");
        if (type == ReadableType.String) {
            this.a = readableMap.getString("value");
        } else if (type == ReadableType.Number) {
            this.a = Double.valueOf(readableMap.getDouble("value"));
        } else {
            if (type != ReadableType.Null) {
                throw new IllegalStateException("Not supported value type. Must be boolean, number or string");
            }
            this.a = null;
        }
    }

    public void c(Object obj) {
        this.a = obj;
        forceUpdateMemoizedValue(obj);
    }

    @Override // com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        return this.a;
    }
}
