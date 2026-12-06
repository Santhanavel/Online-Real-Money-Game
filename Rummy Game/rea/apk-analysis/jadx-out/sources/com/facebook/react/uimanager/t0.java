package com.facebook.react.uimanager;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: ViewGroupDrawingOrderHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class t0 {
    private final ViewGroup a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3201b = 0;
    private int[] c;

    /* JADX INFO: compiled from: ViewGroupDrawingOrderHelper.java */
    class a implements Comparator<View> {
        a(t0 t0Var) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            Integer viewZIndex = ViewGroupManager.getViewZIndex(view);
            Integer num = 0;
            if (viewZIndex == null) {
                viewZIndex = num;
            }
            Integer viewZIndex2 = ViewGroupManager.getViewZIndex(view2);
            return viewZIndex.intValue() - (viewZIndex2 != null ? viewZIndex2 : 0).intValue();
        }
    }

    public t0(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public int a(int i, int i2) {
        if (this.c == null) {
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < i; i3++) {
                arrayList.add(this.a.getChildAt(i3));
            }
            Collections.sort(arrayList, new a(this));
            this.c = new int[i];
            for (int i4 = 0; i4 < i; i4++) {
                this.c[i4] = this.a.indexOfChild((View) arrayList.get(i4));
            }
        }
        return this.c[i2];
    }

    public void b(View view) {
        if (ViewGroupManager.getViewZIndex(view) != null) {
            this.f3201b++;
        }
        this.c = null;
    }

    public void c(View view) {
        if (ViewGroupManager.getViewZIndex(view) != null) {
            this.f3201b--;
        }
        this.c = null;
    }

    public boolean d() {
        return this.f3201b > 0;
    }

    public void e() {
        this.f3201b = 0;
        for (int i = 0; i < this.a.getChildCount(); i++) {
            if (ViewGroupManager.getViewZIndex(this.a.getChildAt(i)) != null) {
                this.f3201b++;
            }
        }
        this.c = null;
    }
}
