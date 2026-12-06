package androidx.room;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SQLiteCopyOpenHelperFactory.java */
/* JADX INFO: loaded from: classes.dex */
class w0 implements u.g.a.c.InterfaceC0435c {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f1613b;
    private final Callable<InputStream> c;
    private final u.g.a.c.InterfaceC0435c d;

    w0(String str, File file, Callable<InputStream> callable, u.g.a.c.InterfaceC0435c interfaceC0435c) {
        this.a = str;
        this.f1613b = file;
        this.c = callable;
        this.d = interfaceC0435c;
    }

    @Override // u.g.a.c.InterfaceC0435c
    public u.g.a.c a(u.g.a.c.b bVar) {
        return new v0(bVar.a, this.a, this.f1613b, this.c, bVar.c.a, this.d.a(bVar));
    }
}
