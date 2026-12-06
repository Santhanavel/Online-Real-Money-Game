package com.reactnativepagerview;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ViewPagerAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends RecyclerView.Adapter<h> {
    private final ArrayList<View> d = new ArrayList<>();

    public final void A(View view, int i) {
        l.e(view, "child");
        this.d.add(i, view);
        l(i);
    }

    public final View B(int i) {
        View view = this.d.get(i);
        l.d(view, "childrenViews[index]");
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void p(h hVar, int i) {
        l.e(hVar, "holder");
        FrameLayout frameLayoutM = hVar.M();
        View viewB = B(i);
        if (frameLayoutM.getChildCount() > 0) {
            frameLayoutM.removeAllViews();
        }
        if (viewB.getParent() != null) {
            ViewParent parent = viewB.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout");
            }
            ((FrameLayout) parent).removeView(viewB);
        }
        frameLayoutM.addView(viewB);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public h r(ViewGroup viewGroup, int i) {
        l.e(viewGroup, "parent");
        return h.f5161u.a(viewGroup);
    }

    public final void E() {
        int size = this.d.size();
        int i = 1;
        if (1 <= size) {
            while (true) {
                int i2 = i + 1;
                View view = this.d.get(i - 1);
                l.d(view, "childrenViews[index-1]");
                View view2 = view;
                ViewParent parent = view2.getParent();
                if ((parent == null ? null : parent.getParent()) != null) {
                    ViewParent parent2 = view2.getParent().getParent();
                    if (parent2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
                    }
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    Object parent3 = view2.getParent();
                    if (parent3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                    }
                    viewGroup.removeView((View) parent3);
                }
                if (i == size) {
                    break;
                } else {
                    i = i2;
                }
            }
        }
        int size2 = this.d.size();
        this.d.clear();
        m(0, size2);
    }

    public final void F(View view) {
        l.e(view, "child");
        int iIndexOf = this.d.indexOf(view);
        if (iIndexOf > -1) {
            G(iIndexOf);
        }
    }

    public final void G(int i) {
        this.d.remove(i);
        n(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int f() {
        return this.d.size();
    }
}
