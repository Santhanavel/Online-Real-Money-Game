package com.swmansion.rnscreens;

import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: compiled from: FragmentBackPressOverrider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5305b;
    private final Fragment c;
    private final androidx.activity.b d;

    public d(Fragment fragment, androidx.activity.b bVar) {
        kotlin.u.d.l.e(fragment, "fragment");
        kotlin.u.d.l.e(bVar, "mOnBackPressedCallback");
        this.c = fragment;
        this.d = bVar;
        this.f5305b = true;
    }

    public final boolean a() {
        return this.f5305b;
    }

    public final void b() {
        OnBackPressedDispatcher onBackPressedDispatcher;
        if (this.a || !this.f5305b) {
            return;
        }
        FragmentActivity activity = this.c.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.a(this.c, this.d);
        }
        this.a = true;
    }

    public final void c() {
        if (this.a) {
            this.d.d();
            this.a = false;
        }
    }

    public final void d(boolean z) {
        this.f5305b = z;
    }
}
