package com.clevertap.android.sdk.inapp;

import android.widget.RelativeLayout;

/* JADX INFO: compiled from: CTInAppHtmlCoverFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends c {
    @Override // com.clevertap.android.sdk.inapp.c
    protected RelativeLayout.LayoutParams z() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(11, this.h.getId());
        layoutParams.addRule(10, this.h.getId());
        int iL = l(40) / 4;
        layoutParams.setMargins(0, iL, iL, 0);
        return layoutParams;
    }
}
