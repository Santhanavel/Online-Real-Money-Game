package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;
import java.util.Stack;

/* JADX INFO: compiled from: ParamNode.java */
/* JADX INFO: loaded from: classes3.dex */
public class p extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Stack<Integer> f5290b;
    private String c;

    public p(int i, ReadableMap readableMap, com.swmansion.reanimated.b bVar) {
        super(i, readableMap, bVar);
        this.f5290b = new Stack<>();
    }

    @Override // com.swmansion.reanimated.nodes.u
    public void c(Object obj) {
        m mVarO = this.mNodesManager.o(this.f5290b.peek().intValue(), m.class);
        com.swmansion.reanimated.d dVar = this.mUpdateContext;
        String str = dVar.f5275b;
        dVar.f5275b = this.c;
        ((u) mVarO).c(obj);
        this.mUpdateContext.f5275b = str;
        forceUpdateMemoizedValue(obj);
    }

    public void d(Integer num, String str) {
        this.c = str;
        this.f5290b.push(num);
    }

    public void e() {
        this.f5290b.pop();
    }

    @Override // com.swmansion.reanimated.nodes.u, com.swmansion.reanimated.nodes.m
    protected Object evaluate() {
        com.swmansion.reanimated.d dVar = this.mUpdateContext;
        String str = dVar.f5275b;
        dVar.f5275b = this.c;
        Object objValue = this.mNodesManager.o(this.f5290b.peek().intValue(), m.class).value();
        this.mUpdateContext.f5275b = str;
        return objValue;
    }

    public boolean f() {
        m mVarO = this.mNodesManager.o(this.f5290b.peek().intValue(), m.class);
        return mVarO instanceof p ? ((p) mVarO).f() : ((e) mVarO).a;
    }

    public void g() {
        m mVarO = this.mNodesManager.o(this.f5290b.peek().intValue(), m.class);
        if (mVarO instanceof p) {
            ((p) mVarO).g();
        } else {
            ((e) mVarO).c();
        }
    }

    public void h() {
        m mVarO = this.mNodesManager.o(this.f5290b.peek().intValue(), m.class);
        if (mVarO instanceof p) {
            ((p) mVarO).h();
        } else {
            ((e) mVarO).d();
        }
    }
}
