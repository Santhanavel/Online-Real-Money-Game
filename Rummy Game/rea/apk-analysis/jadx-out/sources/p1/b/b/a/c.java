package p1.b.b.a;

import android.content.Context;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.common.CacheEventListener;
import java.io.File;
import p1.b.d.c.k;
import p1.b.d.c.n;

/* JADX INFO: compiled from: DiskCacheConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6915b;
    private final n<File> c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f6916e;
    private final long f;
    private final h g;
    private final CacheErrorLogger h;
    private final CacheEventListener i;
    private final p1.b.d.a.b j;
    private final Context k;
    private final boolean l;

    /* JADX INFO: compiled from: DiskCacheConfig.java */
    class a implements n<File> {
        a() {
        }

        @Override // p1.b.d.c.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public File get() {
            k.g(c.this.k);
            return c.this.k.getApplicationContext().getCacheDir();
        }
    }

    /* JADX INFO: compiled from: DiskCacheConfig.java */
    public static class b {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6917b;
        private n<File> c;
        private long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f6918e;
        private long f;
        private h g;
        private CacheErrorLogger h;
        private CacheEventListener i;
        private p1.b.d.a.b j;
        private boolean k;
        private final Context l;

        /* synthetic */ b(Context context, a aVar) {
            this(context);
        }

        public c n() {
            return new c(this);
        }

        private b(Context context) {
            this.a = 1;
            this.f6917b = "image_cache";
            this.d = 41943040L;
            this.f6918e = 10485760L;
            this.f = 2097152L;
            this.g = new p1.b.b.a.b();
            this.l = context;
        }
    }

    protected c(b bVar) {
        this.k = bVar.l;
        k.j((bVar.c == null && this.k == null) ? false : true, "Either a non-null context or a base directory path or supplier must be provided.");
        if (bVar.c == null && this.k != null) {
            bVar.c = new a();
        }
        this.a = bVar.a;
        String str = bVar.f6917b;
        k.g(str);
        this.f6915b = str;
        n<File> nVar = bVar.c;
        k.g(nVar);
        this.c = nVar;
        this.d = bVar.d;
        this.f6916e = bVar.f6918e;
        this.f = bVar.f;
        h hVar = bVar.g;
        k.g(hVar);
        this.g = hVar;
        this.h = bVar.h == null ? com.facebook.cache.common.e.b() : bVar.h;
        this.i = bVar.i == null ? com.facebook.cache.common.f.i() : bVar.i;
        this.j = bVar.j == null ? p1.b.d.a.c.b() : bVar.j;
        this.l = bVar.k;
    }

    public static b m(Context context) {
        return new b(context, null);
    }

    public String b() {
        return this.f6915b;
    }

    public n<File> c() {
        return this.c;
    }

    public CacheErrorLogger d() {
        return this.h;
    }

    public CacheEventListener e() {
        return this.i;
    }

    public long f() {
        return this.d;
    }

    public p1.b.d.a.b g() {
        return this.j;
    }

    public h h() {
        return this.g;
    }

    public boolean i() {
        return this.l;
    }

    public long j() {
        return this.f6916e;
    }

    public long k() {
        return this.f;
    }

    public int l() {
        return this.a;
    }
}
