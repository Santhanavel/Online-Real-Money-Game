package com.facebook.datasource;

import java.util.Map;
import p1.b.d.c.k;

/* JADX INFO: compiled from: SimpleDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T> extends AbstractDataSource<T> {
    private g() {
    }

    public static <T> g<T> w() {
        return new g<>();
    }

    @Override // com.facebook.datasource.AbstractDataSource
    public boolean o(Throwable th) {
        k.g(th);
        return super.o(th);
    }

    @Override // com.facebook.datasource.AbstractDataSource
    public boolean r(float f) {
        return super.r(f);
    }

    @Override // com.facebook.datasource.AbstractDataSource
    public boolean t(T t2, boolean z, Map<String, Object> map) {
        k.g(t2);
        return super.t(t2, z, map);
    }
}
