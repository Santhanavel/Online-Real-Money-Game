package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;

/* JADX INFO: compiled from: StyleNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class s extends m {
    private final Map<String, Integer> a;

    public s(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = com.swmansion.reanimated.e.b(readableMap.getMap("style"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public WritableMap evaluate() {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        for (Map.Entry<String, Integer> entry : this.a.entrySet()) {
            m mVarO = this.mNodesManager.o(entry.getValue().intValue(), m.class);
            if (mVarO instanceof t) {
                javaOnlyMap.putArray(entry.getKey(), (WritableArray) mVarO.value());
            } else {
                Object objValue = mVarO.value();
                if (objValue instanceof Double) {
                    javaOnlyMap.putDouble(entry.getKey(), ((Double) objValue).doubleValue());
                } else {
                    if (!(objValue instanceof String)) {
                        throw new IllegalStateException("Wrong style form");
                    }
                    javaOnlyMap.putString(entry.getKey(), (String) objValue);
                }
            }
        }
        return javaOnlyMap;
    }
}
