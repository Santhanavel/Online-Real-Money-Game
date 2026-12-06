package com.google.android.material.n;

import android.graphics.Typeface;

/* JADX INFO: compiled from: CancelableFontCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends f {
    private final Typeface a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0238a f4198b;
    private boolean c;

    /* JADX INFO: renamed from: com.google.android.material.n.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelableFontCallback.java */
    public interface InterfaceC0238a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0238a interfaceC0238a, Typeface typeface) {
        this.a = typeface;
        this.f4198b = interfaceC0238a;
    }

    private void d(Typeface typeface) {
        if (this.c) {
            return;
        }
        this.f4198b.a(typeface);
    }

    @Override // com.google.android.material.n.f
    public void a(int i) {
        d(this.a);
    }

    @Override // com.google.android.material.n.f
    public void b(Typeface typeface, boolean z) {
        d(typeface);
    }

    public void c() {
        this.c = true;
    }
}
