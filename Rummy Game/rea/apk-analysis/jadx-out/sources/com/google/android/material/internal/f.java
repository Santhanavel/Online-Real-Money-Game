package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TextDrawableHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    private float c;
    private com.google.android.material.n.d f;
    private final TextPaint a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.material.n.f f4193b = new a();
    private boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<b> f4194e = new WeakReference<>(null);

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    class a extends com.google.android.material.n.f {
        a() {
        }

        @Override // com.google.android.material.n.f
        public void a(int i) {
            f.this.d = true;
            b bVar = (b) f.this.f4194e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // com.google.android.material.n.f
        public void b(Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            f.this.d = true;
            b bVar = (b) f.this.f4194e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    /* JADX INFO: compiled from: TextDrawableHelper.java */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public f(b bVar) {
        g(bVar);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.a.measureText(charSequence, 0, charSequence.length());
    }

    public com.google.android.material.n.d d() {
        return this.f;
    }

    public TextPaint e() {
        return this.a;
    }

    public float f(String str) {
        if (!this.d) {
            return this.c;
        }
        float fC = c(str);
        this.c = fC;
        this.d = false;
        return fC;
    }

    public void g(b bVar) {
        this.f4194e = new WeakReference<>(bVar);
    }

    public void h(com.google.android.material.n.d dVar, Context context) {
        if (this.f != dVar) {
            this.f = dVar;
            if (dVar != null) {
                dVar.j(context, this.a, this.f4193b);
                b bVar = this.f4194e.get();
                if (bVar != null) {
                    this.a.drawableState = bVar.getState();
                }
                dVar.i(context, this.a, this.f4193b);
                this.d = true;
            }
            b bVar2 = this.f4194e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z) {
        this.d = z;
    }

    public void j(Context context) {
        this.f.i(context, this.a, this.f4193b);
    }
}
