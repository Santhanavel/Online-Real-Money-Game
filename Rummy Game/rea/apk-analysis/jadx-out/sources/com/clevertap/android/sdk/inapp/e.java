package com.clevertap.android.sdk.inapp;

import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.j0;

/* JADX INFO: compiled from: CTInAppBasePartialFragment.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends a {
    @Override // com.clevertap.android.sdk.inapp.a
    void e() {
        androidx.fragment.app.m fragmentManager;
        if (!j0.s(getActivity()) && !this.f.get() && (fragmentManager = getFragmentManager()) != null) {
            androidx.fragment.app.w wVarM = fragmentManager.m();
            try {
                wVarM.o(this);
                wVarM.h();
            } catch (IllegalStateException unused) {
                androidx.fragment.app.w wVarM2 = fragmentManager.m();
                wVarM2.o(this);
                wVarM2.i();
            }
        }
        this.f.set(true);
    }

    @Override // com.clevertap.android.sdk.inapp.a
    void j() {
        com.clevertap.android.sdk.n nVar = this.f2518b;
        if (nVar != null) {
            n(CleverTapAPI.s0(this.c, nVar).P().k());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        g(null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (this.f.get()) {
            e();
        }
    }
}
