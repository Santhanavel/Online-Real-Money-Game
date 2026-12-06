package androidx.room;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: QueryInterceptorOpenHelperFactory.java */
/* JADX INFO: loaded from: classes.dex */
final class o0 implements u.g.a.c.InterfaceC0435c {
    private final u.g.a.c.InterfaceC0435c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RoomDatabase.e f1603b;
    private final Executor c;

    o0(u.g.a.c.InterfaceC0435c interfaceC0435c, RoomDatabase.e eVar, Executor executor) {
        this.a = interfaceC0435c;
        this.f1603b = eVar;
        this.c = executor;
    }

    @Override // u.g.a.c.InterfaceC0435c
    public u.g.a.c a(u.g.a.c.b bVar) {
        return new n0(this.a.a(bVar), this.f1603b, this.c);
    }
}
