package com.clevertap.android.sdk.inbox;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CTInboxTabAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends r {
    private final Fragment[] h;
    private final List<String> i;

    public l(androidx.fragment.app.m mVar, int i) {
        super(mVar);
        this.i = new ArrayList();
        this.h = new Fragment[i];
    }

    @Override // androidx.viewpager.widget.a
    public int d() {
        return this.h.length;
    }

    @Override // androidx.viewpager.widget.a
    public CharSequence f(int i) {
        return this.i.get(i);
    }

    @Override // androidx.fragment.app.r, androidx.viewpager.widget.a
    public Object h(ViewGroup viewGroup, int i) {
        Object objH = super.h(viewGroup, i);
        this.h[i] = (Fragment) objH;
        return objH;
    }

    @Override // androidx.fragment.app.r
    public Fragment t(int i) {
        return this.h[i];
    }

    void w(Fragment fragment, String str, int i) {
        this.h[i] = fragment;
        this.i.add(str);
    }
}
