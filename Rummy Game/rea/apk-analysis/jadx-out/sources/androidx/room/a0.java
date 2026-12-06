package androidx.room;

/* JADX INFO: compiled from: AutoClosingRoomOpenHelperFactory.java */
/* JADX INFO: loaded from: classes.dex */
final class a0 implements u.g.a.c.InterfaceC0435c {
    private final u.g.a.c.InterfaceC0435c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f1566b;

    a0(u.g.a.c.InterfaceC0435c interfaceC0435c, y yVar) {
        this.a = interfaceC0435c;
        this.f1566b = yVar;
    }

    @Override // u.g.a.c.InterfaceC0435c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public z a(u.g.a.c.b bVar) {
        return new z(this.a.a(bVar), this.f1566b);
    }
}
