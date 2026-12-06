package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: PickerFragment.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class o<S> extends Fragment {
    protected final LinkedHashSet<n<S>> a = new LinkedHashSet<>();

    o() {
    }

    boolean e(n<S> nVar) {
        return this.a.add(nVar);
    }

    void f() {
        this.a.clear();
    }
}
