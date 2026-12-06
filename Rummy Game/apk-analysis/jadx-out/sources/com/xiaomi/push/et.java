package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public class et {
    private final fa a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final fi f608a;

    public et() {
        this(new ew.a());
    }

    public et(fc fcVar) {
        fi fiVar = new fi();
        this.f608a = fiVar;
        this.a = fcVar.a(fiVar);
    }

    public void a(eq eqVar, byte[] bArr) {
        try {
            this.f608a.a(bArr);
            eqVar.a(this.a);
        } finally {
            this.a.k();
        }
    }
}
