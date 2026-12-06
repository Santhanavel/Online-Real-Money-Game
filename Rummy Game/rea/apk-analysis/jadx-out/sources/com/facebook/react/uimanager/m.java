package com.facebook.react.uimanager;

import android.util.SparseBooleanArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.views.view.ReactViewManager;

/* JADX INFO: compiled from: NativeViewHierarchyOptimizer.java */
/* JADX INFO: loaded from: classes2.dex */
public class m {
    private final r0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f3164b;
    private final SparseBooleanArray c = new SparseBooleanArray();

    /* JADX INFO: compiled from: NativeViewHierarchyOptimizer.java */
    private static class a {
        public final w a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3165b;

        a(w wVar, int i) {
            this.a = wVar;
            this.f3165b = i;
        }
    }

    public m(r0 r0Var, d0 d0Var) {
        this.a = r0Var;
        this.f3164b = d0Var;
    }

    private void a(w wVar, w wVar2, int i) {
        com.facebook.infer.annotation.a.a(wVar2.getNativeKind() != NativeKind.PARENT);
        for (int i2 = 0; i2 < wVar2.getChildCount(); i2++) {
            w childAt = wVar2.getChildAt(i2);
            com.facebook.infer.annotation.a.a(childAt.getNativeParent() == null);
            int nativeChildCount = wVar.getNativeChildCount();
            if (childAt.getNativeKind() == NativeKind.NONE) {
                d(wVar, childAt, i);
            } else {
                b(wVar, childAt, i);
            }
            i += wVar.getNativeChildCount() - nativeChildCount;
        }
    }

    private void b(w wVar, w wVar2, int i) {
        wVar.addNativeChildAt(wVar2, i);
        this.a.I(wVar.getReactTag(), null, new s0[]{new s0(wVar2.getReactTag(), i)}, null);
        if (wVar2.getNativeKind() != NativeKind.PARENT) {
            a(wVar, wVar2, i + 1);
        }
    }

    private void c(w wVar, w wVar2, int i) {
        int nativeOffsetForChild = wVar.getNativeOffsetForChild(wVar.getChildAt(i));
        if (wVar.getNativeKind() != NativeKind.PARENT) {
            a aVarS = s(wVar, nativeOffsetForChild);
            if (aVarS == null) {
                return;
            }
            w wVar3 = aVarS.a;
            nativeOffsetForChild = aVarS.f3165b;
            wVar = wVar3;
        }
        if (wVar2.getNativeKind() != NativeKind.NONE) {
            b(wVar, wVar2, nativeOffsetForChild);
        } else {
            d(wVar, wVar2, nativeOffsetForChild);
        }
    }

    private void d(w wVar, w wVar2, int i) {
        a(wVar, wVar2, i);
    }

    private void e(w wVar) {
        int reactTag = wVar.getReactTag();
        if (this.c.get(reactTag)) {
            return;
        }
        this.c.put(reactTag, true);
        int screenX = wVar.getScreenX();
        int screenY = wVar.getScreenY();
        for (w parent = wVar.getParent(); parent != null && parent.getNativeKind() != NativeKind.PARENT; parent = parent.getParent()) {
            if (!parent.isVirtual()) {
                screenX += Math.round(parent.getLayoutX());
                screenY += Math.round(parent.getLayoutY());
            }
        }
        f(wVar, screenX, screenY);
    }

    private void f(w wVar, int i, int i2) {
        if (wVar.getNativeKind() != NativeKind.NONE && wVar.getNativeParent() != null) {
            this.a.S(wVar.getLayoutParent().getReactTag(), wVar.getReactTag(), i, i2, wVar.getScreenWidth(), wVar.getScreenHeight());
            return;
        }
        for (int i3 = 0; i3 < wVar.getChildCount(); i3++) {
            w childAt = wVar.getChildAt(i3);
            int reactTag = childAt.getReactTag();
            if (!this.c.get(reactTag)) {
                this.c.put(reactTag, true);
                f(childAt, childAt.getScreenX() + i, childAt.getScreenY() + i2);
            }
        }
    }

    public static void j(w wVar) {
        wVar.removeAllNativeChildren();
    }

    private static boolean n(y yVar) {
        if (yVar == null) {
            return true;
        }
        if (yVar.g("collapsable") && !yVar.b("collapsable", true)) {
            return false;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = yVar.a.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            if (!z0.a(yVar.a, readableMapKeySetIteratorKeySetIterator.nextKey())) {
                return false;
            }
        }
        return true;
    }

    private void q(w wVar, boolean z) {
        if (wVar.getNativeKind() != NativeKind.PARENT) {
            for (int childCount = wVar.getChildCount() - 1; childCount >= 0; childCount--) {
                q(wVar.getChildAt(childCount), z);
            }
        }
        w nativeParent = wVar.getNativeParent();
        if (nativeParent != null) {
            int iIndexOfNativeChild = nativeParent.indexOfNativeChild(wVar);
            nativeParent.removeNativeChildAt(iIndexOfNativeChild);
            this.a.I(nativeParent.getReactTag(), new int[]{iIndexOfNativeChild}, null, z ? new int[]{wVar.getReactTag()} : null);
        }
    }

    private void r(w wVar, y yVar) {
        w parent = wVar.getParent();
        if (parent == null) {
            wVar.setIsLayoutOnly(false);
            return;
        }
        int iIndexOf = parent.indexOf(wVar);
        parent.removeChildAt(iIndexOf);
        q(wVar, false);
        wVar.setIsLayoutOnly(false);
        this.a.C(wVar.getThemedContext(), wVar.getReactTag(), wVar.getViewClass(), yVar);
        parent.addChildAt(wVar, iIndexOf);
        c(parent, wVar, iIndexOf);
        for (int i = 0; i < wVar.getChildCount(); i++) {
            c(wVar, wVar.getChildAt(i), i);
        }
        if (com.facebook.react.v.a.f3209e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Transitioning LayoutOnlyView - tag: ");
            sb.append(wVar.getReactTag());
            sb.append(" - rootTag: ");
            sb.append(wVar.getRootTag());
            sb.append(" - hasProps: ");
            sb.append(yVar != null);
            sb.append(" - tagsWithLayout.size: ");
            sb.append(this.c.size());
            p1.b.d.d.a.n("NativeViewHierarchyOptimizer", sb.toString());
        }
        com.facebook.infer.annotation.a.a(this.c.size() == 0);
        e(wVar);
        for (int i2 = 0; i2 < wVar.getChildCount(); i2++) {
            e(wVar.getChildAt(i2));
        }
        this.c.clear();
    }

    private a s(w wVar, int i) {
        while (wVar.getNativeKind() != NativeKind.PARENT) {
            w parent = wVar.getParent();
            if (parent == null) {
                return null;
            }
            i = i + (wVar.getNativeKind() == NativeKind.LEAF ? 1 : 0) + parent.getNativeOffsetForChild(wVar);
            wVar = parent;
        }
        return new a(wVar, i);
    }

    public void g(w wVar, g0 g0Var, y yVar) {
        wVar.setIsLayoutOnly(wVar.getViewClass().equals(ReactViewManager.REACT_CLASS) && n(yVar));
        if (wVar.getNativeKind() != NativeKind.NONE) {
            this.a.C(g0Var, wVar.getReactTag(), wVar.getViewClass(), yVar);
        }
    }

    public void h(w wVar) {
        if (wVar.isLayoutOnly()) {
            r(wVar, null);
        }
    }

    public void i(w wVar, int[] iArr, int[] iArr2, s0[] s0VarArr, int[] iArr3) {
        boolean z;
        for (int i : iArr2) {
            int i2 = 0;
            while (true) {
                if (i2 >= iArr3.length) {
                    z = false;
                    break;
                } else {
                    if (iArr3[i2] == i) {
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
            q(this.f3164b.c(i), z);
        }
        for (s0 s0Var : s0VarArr) {
            c(wVar, this.f3164b.c(s0Var.a), s0Var.f3200b);
        }
    }

    public void k(w wVar, ReadableArray readableArray) {
        for (int i = 0; i < readableArray.size(); i++) {
            c(wVar, this.f3164b.c(readableArray.getInt(i)), i);
        }
    }

    public void l(w wVar) {
        e(wVar);
    }

    public void m(w wVar, String str, y yVar) {
        if (wVar.isLayoutOnly() && !n(yVar)) {
            r(wVar, yVar);
        } else {
            if (wVar.isLayoutOnly()) {
                return;
            }
            this.a.T(wVar.getReactTag(), str, yVar);
        }
    }

    public void o() {
        this.c.clear();
    }

    void p(w wVar) {
        this.c.clear();
    }
}
