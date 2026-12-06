package com.google.android.datatransport.runtime;

import java.util.Set;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: classes2.dex */
final class q implements com.google.android.datatransport.f {
    private final Set<com.google.android.datatransport.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f3347b;
    private final s c;

    q(Set<com.google.android.datatransport.b> set, p pVar, s sVar) {
        this.a = set;
        this.f3347b = pVar;
        this.c = sVar;
    }

    @Override // com.google.android.datatransport.f
    public <T> com.google.android.datatransport.e<T> a(String str, Class<T> cls, com.google.android.datatransport.b bVar, com.google.android.datatransport.d<T, byte[]> dVar) {
        if (this.a.contains(bVar)) {
            return new r(this.f3347b, str, bVar, dVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.a));
    }
}
