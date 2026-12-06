package com.google.firebase.perf.h;

/* JADX INFO: compiled from: FlgTransport.java */
/* JADX INFO: loaded from: classes2.dex */
final class h {
    private static final com.google.firebase.perf.g.a d = com.google.firebase.perf.g.a.e();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.m.b<com.google.android.datatransport.f> f4832b;
    private com.google.android.datatransport.e<com.google.firebase.perf.v1.g> c;

    h(com.google.firebase.m.b<com.google.android.datatransport.f> bVar, String str) {
        this.a = str;
        this.f4832b = bVar;
    }

    private boolean a() {
        if (this.c == null) {
            com.google.android.datatransport.f fVar = this.f4832b.get();
            if (fVar != null) {
                this.c = fVar.a(this.a, com.google.firebase.perf.v1.g.class, com.google.android.datatransport.b.b("proto"), new com.google.android.datatransport.d() { // from class: com.google.firebase.perf.h.a
                    @Override // com.google.android.datatransport.d
                    public final Object apply(Object obj) {
                        return ((com.google.firebase.perf.v1.g) obj).u();
                    }
                });
            } else {
                d.j("Flg TransportFactory is not available at the moment");
            }
        }
        return this.c != null;
    }

    public void b(com.google.firebase.perf.v1.g gVar) {
        if (a()) {
            this.c.a(com.google.android.datatransport.c.d(gVar));
        } else {
            d.j("Unable to dispatch event because Flg Transport is not available");
        }
    }
}
