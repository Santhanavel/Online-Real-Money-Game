package androidx.appcompat.d;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.b0;
import androidx.core.view.c0;
import androidx.core.view.d0;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private Interpolator c;
    c0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f959e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f958b = -1;
    private final d0 f = new a();
    final ArrayList<b0> a = new ArrayList<>();

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompatSet.java */
    class a extends d0 {
        private boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f960b = 0;

        a() {
        }

        @Override // androidx.core.view.c0
        public void b(View view) {
            int i = this.f960b + 1;
            this.f960b = i;
            if (i == h.this.a.size()) {
                c0 c0Var = h.this.d;
                if (c0Var != null) {
                    c0Var.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.d0, androidx.core.view.c0
        public void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            c0 c0Var = h.this.d;
            if (c0Var != null) {
                c0Var.c(null);
            }
        }

        void d() {
            this.f960b = 0;
            this.a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f959e) {
            Iterator<b0> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f959e = false;
        }
    }

    void b() {
        this.f959e = false;
    }

    public h c(b0 b0Var) {
        if (!this.f959e) {
            this.a.add(b0Var);
        }
        return this;
    }

    public h d(b0 b0Var, b0 b0Var2) {
        this.a.add(b0Var);
        b0Var2.h(b0Var.c());
        this.a.add(b0Var2);
        return this;
    }

    public h e(long j) {
        if (!this.f959e) {
            this.f958b = j;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f959e) {
            this.c = interpolator;
        }
        return this;
    }

    public h g(c0 c0Var) {
        if (!this.f959e) {
            this.d = c0Var;
        }
        return this;
    }

    public void h() {
        if (this.f959e) {
            return;
        }
        for (b0 b0Var : this.a) {
            long j = this.f958b;
            if (j >= 0) {
                b0Var.d(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                b0Var.e(interpolator);
            }
            if (this.d != null) {
                b0Var.f(this.f);
            }
            b0Var.j();
        }
        this.f959e = true;
    }
}
