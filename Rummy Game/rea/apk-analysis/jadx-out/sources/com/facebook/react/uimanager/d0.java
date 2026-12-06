package com.facebook.react.uimanager;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: ShadowNodeRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public class d0 {
    private final SparseArray<w> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseBooleanArray f3129b = new SparseBooleanArray();
    private final com.facebook.react.common.d c = new com.facebook.react.common.d();

    public void a(w wVar) {
        this.c.a();
        this.a.put(wVar.getReactTag(), wVar);
    }

    public void b(w wVar) {
        this.c.a();
        int reactTag = wVar.getReactTag();
        this.a.put(reactTag, wVar);
        this.f3129b.put(reactTag, true);
    }

    public w c(int i) {
        this.c.a();
        return this.a.get(i);
    }

    public int d() {
        this.c.a();
        return this.f3129b.size();
    }

    public int e(int i) {
        this.c.a();
        return this.f3129b.keyAt(i);
    }

    public boolean f(int i) {
        this.c.a();
        return this.f3129b.get(i);
    }

    public void g(int i) {
        this.c.a();
        if (!this.f3129b.get(i)) {
            this.a.remove(i);
            return;
        }
        throw new IllegalViewOperationException("Trying to remove root node " + i + " without using removeRootNode!");
    }

    public void h(int i) {
        this.c.a();
        if (i == -1) {
            return;
        }
        if (this.f3129b.get(i)) {
            this.a.remove(i);
            this.f3129b.delete(i);
        } else {
            throw new IllegalViewOperationException("View with tag " + i + " is not registered as a root view");
        }
    }
}
