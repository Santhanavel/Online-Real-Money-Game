package com.google.protobuf;

/* JADX INFO: compiled from: LazyFieldLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class a0 {
    private h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f4919b;
    protected volatile n0 c;
    private volatile h d;

    static {
        o.b();
    }

    protected void a(n0 n0Var) {
        if (this.c != null) {
            return;
        }
        synchronized (this) {
            if (this.c != null) {
                return;
            }
            try {
                if (this.a != null) {
                    this.c = n0Var.m().a(this.a, this.f4919b);
                    this.d = this.a;
                } else {
                    this.c = n0Var;
                    this.d = h.f4941b;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.c = n0Var;
                this.d = h.f4941b;
            }
        }
    }

    public int b() {
        if (this.d != null) {
            return this.d.size();
        }
        h hVar = this.a;
        if (hVar != null) {
            return hVar.size();
        }
        if (this.c != null) {
            return this.c.j();
        }
        return 0;
    }

    public n0 c(n0 n0Var) {
        a(n0Var);
        return this.c;
    }

    public n0 d(n0 n0Var) {
        n0 n0Var2 = this.c;
        this.a = null;
        this.d = null;
        this.c = n0Var;
        return n0Var2;
    }

    public h e() {
        if (this.d != null) {
            return this.d;
        }
        h hVar = this.a;
        if (hVar != null) {
            return hVar;
        }
        synchronized (this) {
            if (this.d != null) {
                return this.d;
            }
            if (this.c == null) {
                this.d = h.f4941b;
            } else {
                this.d = this.c.g();
            }
            return this.d;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        n0 n0Var = this.c;
        n0 n0Var2 = a0Var.c;
        if (n0Var == null && n0Var2 == null) {
            return e().equals(a0Var.e());
        }
        if (n0Var == null || n0Var2 == null) {
            return n0Var != null ? n0Var.equals(a0Var.c(n0Var.b())) : c(n0Var2.b()).equals(n0Var2);
        }
        return n0Var.equals(n0Var2);
    }

    public int hashCode() {
        return 1;
    }
}
