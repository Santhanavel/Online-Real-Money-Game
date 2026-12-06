package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class ev {
    private fa a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final fh f609a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ByteArrayOutputStream f610a;

    public ev() {
        this(new ew.a());
    }

    public ev(fc fcVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f610a = byteArrayOutputStream;
        fh fhVar = new fh(byteArrayOutputStream);
        this.f609a = fhVar;
        this.a = fcVar.a(fhVar);
    }

    public byte[] a(eq eqVar) {
        this.f610a.reset();
        eqVar.b(this.a);
        return this.f610a.toByteArray();
    }
}
