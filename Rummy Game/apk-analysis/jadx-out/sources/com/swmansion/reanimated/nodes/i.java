package com.swmansion.reanimated.nodes;

import android.util.Log;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: DebugNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends m {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5285b;

    public i(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.a = com.swmansion.reanimated.a.b(readableMap, "message", "Reanimated: First argument passed to debug node is either of wrong type or is missing.");
        this.f5285b = com.swmansion.reanimated.a.a(readableMap, "value", "Reanimated: Second argument passed to debug node is either of wrong type or is missing.");
    }

    @Override // com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        Object objValue = this.mNodesManager.o(this.f5285b, m.class).value();
        Log.d("REANIMATED", String.format("%s %s", this.a, objValue));
        return objValue;
    }
}
