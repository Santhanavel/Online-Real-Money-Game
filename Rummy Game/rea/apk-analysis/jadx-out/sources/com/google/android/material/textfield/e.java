package com.google.android.material.textfield;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: EndIconDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class e {
    TextInputLayout a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Context f4265b;
    CheckableImageButton c;

    e(TextInputLayout textInputLayout) {
        this.a = textInputLayout;
        this.f4265b = textInputLayout.getContext();
        this.c = textInputLayout.getEndIconView();
    }

    abstract void a();

    boolean b(int i) {
        return true;
    }

    boolean c() {
        return false;
    }
}
