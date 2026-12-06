package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: CallFuncNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends m {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5282b;
    private final int[] c;
    private final int[] d;

    public d(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.f5282b = readableMap.getInt("what");
        this.d = com.swmansion.reanimated.e.a(readableMap.getArray("params"));
        this.c = com.swmansion.reanimated.e.a(readableMap.getArray("args"));
    }

    private void c() {
        com.swmansion.reanimated.d dVar = this.mNodesManager.p;
        this.a = dVar.f5275b;
        dVar.f5275b = this.mNodesManager.p.f5275b + '/' + String.valueOf(this.mNodeID);
        int i = 0;
        while (true) {
            int[] iArr = this.d;
            if (i >= iArr.length) {
                return;
            }
            ((p) this.mNodesManager.o(iArr[i], p.class)).d(Integer.valueOf(this.c[i]), this.a);
            i++;
        }
    }

    private void d() {
        int i = 0;
        while (true) {
            int[] iArr = this.d;
            if (i >= iArr.length) {
                this.mNodesManager.p.f5275b = this.a;
                return;
            } else {
                ((p) this.mNodesManager.o(iArr[i], p.class)).e();
                i++;
            }
        }
    }

    @Override // com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        c();
        Object objValue = this.mNodesManager.o(this.f5282b, m.class).value();
        d();
        return objValue;
    }
}
