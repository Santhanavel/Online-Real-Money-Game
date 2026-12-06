package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class c9 {
    protected volatile x9 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile w7 f3675b;

    static {
        i8.a();
    }

    public final int a() {
        if (this.f3675b != null) {
            return ((u7) this.f3675b).c.length;
        }
        if (this.a != null) {
            return this.a.c();
        }
        return 0;
    }

    public final w7 b() {
        if (this.f3675b != null) {
            return this.f3675b;
        }
        synchronized (this) {
            if (this.f3675b != null) {
                return this.f3675b;
            }
            if (this.a == null) {
                this.f3675b = w7.f3795b;
            } else {
                this.f3675b = this.a.f();
            }
            return this.f3675b;
        }
    }

    protected final void c(x9 x9Var) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a == null) {
                try {
                    this.a = x9Var;
                    this.f3675b = w7.f3795b;
                } catch (zzkm unused) {
                    this.a = x9Var;
                    this.f3675b = w7.f3795b;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c9)) {
            return false;
        }
        c9 c9Var = (c9) obj;
        x9 x9Var = this.a;
        x9 x9Var2 = c9Var.a;
        if (x9Var == null && x9Var2 == null) {
            return b().equals(c9Var.b());
        }
        if (x9Var != null && x9Var2 != null) {
            return x9Var.equals(x9Var2);
        }
        if (x9Var != null) {
            c9Var.c(x9Var.a());
            return x9Var.equals(c9Var.a);
        }
        c(x9Var2.a());
        return this.a.equals(x9Var2);
    }

    public int hashCode() {
        return 1;
    }
}
