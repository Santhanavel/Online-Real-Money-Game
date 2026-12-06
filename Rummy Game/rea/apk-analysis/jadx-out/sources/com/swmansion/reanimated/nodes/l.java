package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: JSCallNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends m {
    private final int[] a;

    public l(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = com.swmansion.reanimated.e.a(readableMap.getArray("input"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.m
    public Double evaluate() {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("id", this.mNodeID);
                writableMapCreateMap.putArray("args", writableArrayCreateArray);
                this.mNodesManager.x("onReanimatedCall", writableMapCreateMap);
                return m.ZERO;
            }
            m mVarO = this.mNodesManager.o(iArr[i], m.class);
            if (mVarO.value() == null) {
                writableArrayCreateArray.pushNull();
            } else {
                Object objValue = mVarO.value();
                if (objValue instanceof String) {
                    writableArrayCreateArray.pushString((String) objValue);
                } else {
                    writableArrayCreateArray.pushDouble(mVarO.doubleValue().doubleValue());
                }
            }
            i++;
        }
    }
}
