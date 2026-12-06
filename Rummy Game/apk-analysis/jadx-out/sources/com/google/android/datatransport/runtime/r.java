package com.google.android.datatransport.runtime;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: classes2.dex */
final class r<T> implements com.google.android.datatransport.e<T> {
    private final p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3348b;
    private final com.google.android.datatransport.b c;
    private final com.google.android.datatransport.d<T, byte[]> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s f3349e;

    r(p pVar, String str, com.google.android.datatransport.b bVar, com.google.android.datatransport.d<T, byte[]> dVar, s sVar) {
        this.a = pVar;
        this.f3348b = str;
        this.c = bVar;
        this.d = dVar;
        this.f3349e = sVar;
    }

    static /* synthetic */ void c(Exception exc) {
    }

    @Override // com.google.android.datatransport.e
    public void a(com.google.android.datatransport.c<T> cVar) {
        b(cVar, new com.google.android.datatransport.g() { // from class: com.google.android.datatransport.runtime.a
            @Override // com.google.android.datatransport.g
            public final void a(Exception exc) {
                r.c(exc);
            }
        });
    }

    @Override // com.google.android.datatransport.e
    public void b(com.google.android.datatransport.c<T> cVar, com.google.android.datatransport.g gVar) {
        s sVar = this.f3349e;
        o.a aVarA = o.a();
        aVarA.e(this.a);
        aVarA.c(cVar);
        aVarA.f(this.f3348b);
        aVarA.d(this.d);
        aVarA.b(this.c);
        sVar.a(aVarA.a(), gVar);
    }
}
