package p1.b.b.a;

import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.common.file.FileUtils;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import p1.b.d.c.k;
import p1.b.d.c.n;

/* JADX INFO: compiled from: DynamicDefaultDiskStorage.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {
    private static final Class<?> f = f.class;
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<File> f6923b;
    private final String c;
    private final CacheErrorLogger d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile a f6924e = new a(null, null);

    /* JADX INFO: compiled from: DynamicDefaultDiskStorage.java */
    static class a {
        public final d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final File f6925b;

        a(File file, d dVar) {
            this.a = dVar;
            this.f6925b = file;
        }
    }

    public f(int i, n<File> nVar, String str, CacheErrorLogger cacheErrorLogger) {
        this.a = i;
        this.d = cacheErrorLogger;
        this.f6923b = nVar;
        this.c = str;
    }

    private void l() throws IOException {
        File file = new File(this.f6923b.get(), this.c);
        k(file);
        this.f6924e = new a(file, new p1.b.b.a.a(file, this.a, this.d));
    }

    private boolean o() {
        File file;
        a aVar = this.f6924e;
        return aVar.a == null || (file = aVar.f6925b) == null || !file.exists();
    }

    @Override // p1.b.b.a.d
    public void a() throws IOException {
        n().a();
    }

    @Override // p1.b.b.a.d
    public boolean b() {
        try {
            return n().b();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p1.b.b.a.d
    public void c() {
        try {
            n().c();
        } catch (IOException e2) {
            p1.b.d.d.a.f(f, "purgeUnexpectedResources", e2);
        }
    }

    @Override // p1.b.b.a.d
    public d.b d(String str, Object obj) throws IOException {
        return n().d(str, obj);
    }

    @Override // p1.b.b.a.d
    public boolean e(String str, Object obj) throws IOException {
        return n().e(str, obj);
    }

    @Override // p1.b.b.a.d
    public boolean f(String str, Object obj) throws IOException {
        return n().f(str, obj);
    }

    @Override // p1.b.b.a.d
    public p1.b.a.a g(String str, Object obj) throws IOException {
        return n().g(str, obj);
    }

    @Override // p1.b.b.a.d
    public Collection<d.a> h() throws IOException {
        return n().h();
    }

    @Override // p1.b.b.a.d
    public long i(String str) throws IOException {
        return n().i(str);
    }

    @Override // p1.b.b.a.d
    public long j(d.a aVar) throws IOException {
        return n().j(aVar);
    }

    void k(File file) throws IOException {
        try {
            FileUtils.a(file);
            p1.b.d.d.a.a(f, "Created cache directory %s", file.getAbsolutePath());
        } catch (FileUtils.CreateDirectoryException e2) {
            this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_CREATE_DIR, f, "createRootDirectoryIfNecessary", e2);
            throw e2;
        }
    }

    void m() {
        if (this.f6924e.a == null || this.f6924e.f6925b == null) {
            return;
        }
        com.facebook.common.file.a.b(this.f6924e.f6925b);
    }

    synchronized d n() throws IOException {
        d dVar;
        if (o()) {
            m();
            l();
        }
        dVar = this.f6924e.a;
        k.g(dVar);
        return dVar;
    }
}
