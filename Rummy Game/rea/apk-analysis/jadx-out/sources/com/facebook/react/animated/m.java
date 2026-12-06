package com.facebook.react.animated;

import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: PropsAnimatedNode.java */
/* JADX INFO: loaded from: classes2.dex */
class m extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3000e = -1;
    private final l f;
    private final Map<String, Integer> g;
    private final JavaOnlyMap h;
    private UIManager i;

    m(ReadableMap readableMap, l lVar) {
        ReadableMap map = readableMap.getMap("props");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        this.g = new HashMap();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            this.g.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
        this.h = new JavaOnlyMap();
        this.f = lVar;
    }

    @Override // com.facebook.react.animated.b
    public String d() {
        StringBuilder sb = new StringBuilder();
        sb.append("PropsAnimatedNode[");
        sb.append(this.d);
        sb.append("] connectedViewTag: ");
        sb.append(this.f3000e);
        sb.append(" mPropNodeMapping: ");
        Map<String, Integer> map = this.g;
        sb.append(map != null ? map.toString() : "null");
        sb.append(" mPropMap: ");
        JavaOnlyMap javaOnlyMap = this.h;
        sb.append(javaOnlyMap != null ? javaOnlyMap.toString() : "null");
        return sb.toString();
    }

    public void h(int i, UIManager uIManager) {
        if (this.f3000e == -1) {
            this.f3000e = i;
            this.i = uIManager;
            return;
        }
        throw new JSApplicationIllegalArgumentException("Animated node " + this.d + " is already attached to a view: " + this.f3000e);
    }

    public void i(int i) {
        int i2 = this.f3000e;
        if (i2 == i || i2 == -1) {
            this.f3000e = -1;
            return;
        }
        throw new JSApplicationIllegalArgumentException("Attempting to disconnect view that has not been connected with the given animated node: " + i + " but is connected to view " + this.f3000e);
    }

    public void j() {
        int i = this.f3000e;
        if (i == -1 || com.facebook.react.uimanager.c1.a.a(i) == 2) {
            return;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = this.h.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            this.h.putNull(readableMapKeySetIteratorKeySetIterator.nextKey());
        }
        this.i.synchronouslyUpdateViewOnUIThread(this.f3000e, this.h);
    }

    public final void k() {
        if (this.f3000e == -1) {
            return;
        }
        for (Map.Entry<String, Integer> entry : this.g.entrySet()) {
            b bVarO = this.f.o(entry.getValue().intValue());
            if (bVarO == null) {
                throw new IllegalArgumentException("Mapped property node does not exists");
            }
            if (bVarO instanceof o) {
                ((o) bVarO).h(this.h);
            } else {
                if (!(bVarO instanceof s)) {
                    throw new IllegalArgumentException("Unsupported type of node used in property node " + bVarO.getClass());
                }
                s sVar = (s) bVarO;
                Object objJ = sVar.j();
                if (objJ instanceof String) {
                    this.h.putString(entry.getKey(), (String) objJ);
                } else {
                    this.h.putDouble(entry.getKey(), sVar.k());
                }
            }
        }
        this.i.synchronouslyUpdateViewOnUIThread(this.f3000e, this.h);
    }
}
