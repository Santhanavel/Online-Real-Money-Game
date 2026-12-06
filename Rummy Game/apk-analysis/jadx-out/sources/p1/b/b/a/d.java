package p1.b.b.a;

import java.io.IOException;
import java.util.Collection;

/* JADX INFO: compiled from: DiskStorage.java */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: compiled from: DiskStorage.java */
    public interface a {
        String a();

        long b();

        long c();
    }

    /* JADX INFO: compiled from: DiskStorage.java */
    public interface b {
        boolean h();

        void i(com.facebook.cache.common.h hVar, Object obj) throws IOException;

        p1.b.a.a j(Object obj) throws IOException;
    }

    void a() throws IOException;

    boolean b();

    void c();

    b d(String str, Object obj) throws IOException;

    boolean e(String str, Object obj) throws IOException;

    boolean f(String str, Object obj) throws IOException;

    p1.b.a.a g(String str, Object obj) throws IOException;

    Collection<a> h() throws IOException;

    long i(String str) throws IOException;

    long j(a aVar) throws IOException;
}
