package com.facebook.react.animated;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: StyleAnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
class o extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f3004e;
    private final Map<String, Integer> f;

    o(ReadableMap readableMap, l lVar) {
        ReadableMap map = readableMap.getMap("style");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        this.f = new HashMap();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            this.f.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
        this.f3004e = lVar;
    }

    @Override // com.facebook.react.animated.b
    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("StyleAnimatedNode[");
        sb.append(this.d);
        sb.append("] mPropMapping: ");
        Map<String, Integer> map = this.f;
        sb.append(map != null ? map.toString() : "null");
        return sb.toString();
    }

    public void h(JavaOnlyMap javaOnlyMap) {
        for (Map.Entry<String, Integer> entry : this.f.entrySet()) {
            b bVarO = this.f3004e.o(entry.getValue().intValue());
            if (bVarO == null) {
                throw new IllegalArgumentException("Mapped style node does not exists");
            }
            if (bVarO instanceof r) {
                ((r) bVarO).h(javaOnlyMap);
            } else {
                if (!(bVarO instanceof s)) {
                    throw new IllegalArgumentException("Unsupported type of node used in property node " + bVarO.getClass());
                }
                javaOnlyMap.putDouble(entry.getKey(), ((s) bVarO).k());
            }
        }
    }
}
