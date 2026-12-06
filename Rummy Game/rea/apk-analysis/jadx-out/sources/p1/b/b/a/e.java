package p1.b.b.a;

import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.common.CacheEventListener;
import com.facebook.common.statfs.StatFsHelper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p1.b.d.c.k;

/* JADX INFO: compiled from: DiskStorageCache.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements i, p1.b.d.a.a {
    private static final Class<?> q = e.class;
    private static final long r = TimeUnit.HOURS.toMillis(2);
    private static final long s = TimeUnit.MINUTES.toMillis(30);
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6919b;
    private final CountDownLatch c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CacheEventListener f6920e;
    final Set<String> f;
    private long g;
    private final StatFsHelper h;
    private final d i;
    private final h j;
    private final CacheErrorLogger k;
    private final boolean l;
    private final b m;
    private final com.facebook.common.time.a n;
    private final Object o = new Object();
    private boolean p;

    /* JADX INFO: compiled from: DiskStorageCache.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (e.this.o) {
                e.this.p();
            }
            e.this.p = true;
            e.this.c.countDown();
        }
    }

    /* JADX INFO: compiled from: DiskStorageCache.java */
    static class b {
        private boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f6921b = -1;
        private long c = -1;

        b() {
        }

        public synchronized long a() {
            return this.c;
        }

        public synchronized long b() {
            return this.f6921b;
        }

        public synchronized void c(long j, long j2) {
            if (this.a) {
                this.f6921b += j;
                this.c += j2;
            }
        }

        public synchronized boolean d() {
            return this.a;
        }

        public synchronized void e() {
            this.a = false;
            this.c = -1L;
            this.f6921b = -1L;
        }

        public synchronized void f(long j, long j2) {
            this.c = j2;
            this.f6921b = j;
            this.a = true;
        }
    }

    /* JADX INFO: compiled from: DiskStorageCache.java */
    public static class c {
        public final long a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6922b;
        public final long c;

        public c(long j, long j2, long j3) {
            this.a = j;
            this.f6922b = j2;
            this.c = j3;
        }
    }

    public e(d dVar, h hVar, c cVar, CacheEventListener cacheEventListener, CacheErrorLogger cacheErrorLogger, p1.b.d.a.b bVar, Executor executor, boolean z) {
        this.a = cVar.f6922b;
        long j = cVar.c;
        this.f6919b = j;
        this.d = j;
        this.h = StatFsHelper.d();
        this.i = dVar;
        this.j = hVar;
        this.g = -1L;
        this.f6920e = cacheEventListener;
        long j2 = cVar.a;
        this.k = cacheErrorLogger;
        this.m = new b();
        this.n = com.facebook.common.time.c.a();
        this.l = z;
        this.f = new HashSet();
        if (bVar != null) {
            bVar.a(this);
        }
        if (!this.l) {
            this.c = new CountDownLatch(0);
        } else {
            this.c = new CountDownLatch(1);
            executor.execute(new a());
        }
    }

    private p1.b.a.a l(d.b bVar, com.facebook.cache.common.b bVar2, String str) throws IOException {
        p1.b.a.a aVarJ;
        synchronized (this.o) {
            aVarJ = bVar.j(bVar2);
            this.f.add(str);
            this.m.c(aVarJ.size(), 1L);
        }
        return aVarJ;
    }

    private void m(long j, CacheEventListener.EvictionReason evictionReason) throws IOException {
        try {
            Collection<d.a> collectionN = n(this.i.h());
            long jB = this.m.b();
            long j2 = jB - j;
            int i = 0;
            long j3 = 0;
            for (d.a aVar : collectionN) {
                if (j3 > j2) {
                    break;
                }
                long j4 = this.i.j(aVar);
                this.f.remove(aVar.a());
                if (j4 > 0) {
                    i++;
                    j3 += j4;
                    j jVarA = j.a();
                    jVarA.j(aVar.a());
                    jVarA.g(evictionReason);
                    jVarA.i(j4);
                    jVarA.f(jB - j3);
                    jVarA.e(j);
                    this.f6920e.b(jVarA);
                    jVarA.b();
                }
            }
            this.m.c(-j3, -i);
            this.i.c();
        } catch (IOException e2) {
            this.k.a(CacheErrorLogger.CacheErrorCategory.EVICTION, q, "evictAboveSize: " + e2.getMessage(), e2);
            throw e2;
        }
    }

    private Collection<d.a> n(Collection<d.a> collection) {
        long jNow = this.n.now() + r;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        for (d.a aVar : collection) {
            if (aVar.c() > jNow) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        Collections.sort(arrayList2, this.j.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private void o() throws IOException {
        synchronized (this.o) {
            boolean zP = p();
            s();
            long jB = this.m.b();
            if (jB > this.d && !zP) {
                this.m.e();
                p();
            }
            if (jB > this.d) {
                m((this.d * 9) / 10, CacheEventListener.EvictionReason.CACHE_FULL);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        long jNow = this.n.now();
        if (this.m.d()) {
            long j = this.g;
            if (j != -1 && jNow - j <= s) {
                return false;
            }
        }
        return q();
    }

    private boolean q() {
        long j;
        long jNow = this.n.now();
        long j2 = r + jNow;
        Set<String> hashSet = (this.l && this.f.isEmpty()) ? this.f : this.l ? new HashSet<>() : null;
        try {
            long jB = 0;
            long jMax = -1;
            int iB = 0;
            boolean z = false;
            int i = 0;
            int i2 = 0;
            for (d.a aVar : this.i.h()) {
                i++;
                jB += aVar.b();
                if (aVar.c() > j2) {
                    i2++;
                    iB = (int) (((long) iB) + aVar.b());
                    j = j2;
                    jMax = Math.max(aVar.c() - jNow, jMax);
                    z = true;
                } else {
                    j = j2;
                    if (this.l) {
                        k.g(hashSet);
                        hashSet.add(aVar.a());
                    }
                }
                j2 = j;
            }
            if (z) {
                this.k.a(CacheErrorLogger.CacheErrorCategory.READ_INVALID_ENTRY, q, "Future timestamp found in " + i2 + " files , with a total size of " + iB + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j3 = i;
            if (this.m.a() != j3 || this.m.b() != jB) {
                if (this.l && this.f != hashSet) {
                    k.g(hashSet);
                    this.f.clear();
                    this.f.addAll(hashSet);
                }
                this.m.f(jB, j3);
            }
            this.g = jNow;
            return true;
        } catch (IOException e2) {
            this.k.a(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, q, "calcFileCacheSize: " + e2.getMessage(), e2);
            return false;
        }
    }

    private d.b r(String str, com.facebook.cache.common.b bVar) throws IOException {
        o();
        return this.i.d(str, bVar);
    }

    private void s() {
        if (this.h.f(this.i.b() ? StatFsHelper.StorageType.EXTERNAL : StatFsHelper.StorageType.INTERNAL, this.f6919b - this.m.b())) {
            this.d = this.a;
        } else {
            this.d = this.f6919b;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p1.b.b.a.i
    public void a() {
        synchronized (this.o) {
            try {
                this.i.a();
                this.f.clear();
                this.f6920e.c();
            } catch (IOException | NullPointerException e2) {
                this.k.a(CacheErrorLogger.CacheErrorCategory.EVICTION, q, "clearAll: " + e2.getMessage(), e2);
            }
            this.m.e();
        }
    }

    @Override // p1.b.b.a.i
    public boolean b(com.facebook.cache.common.b bVar) throws Throwable {
        String str;
        IOException e2;
        String str2 = null;
        try {
            try {
                synchronized (this.o) {
                    try {
                        List<String> listB = com.facebook.cache.common.c.b(bVar);
                        int i = 0;
                        while (i < listB.size()) {
                            String str3 = listB.get(i);
                            if (this.i.e(str3, bVar)) {
                                this.f.add(str3);
                                return true;
                            }
                            i++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th) {
                        str = str2;
                        th = th;
                        try {
                            throw th;
                        } catch (IOException e3) {
                            e2 = e3;
                            j jVarA = j.a();
                            jVarA.d(bVar);
                            jVarA.j(str);
                            jVarA.h(e2);
                            this.f6920e.g(jVarA);
                            jVarA.b();
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e4) {
            str = null;
            e2 = e4;
        }
    }

    @Override // p1.b.b.a.i
    public p1.b.a.a c(com.facebook.cache.common.b bVar) {
        p1.b.a.a aVarG;
        j jVarA = j.a();
        jVarA.d(bVar);
        try {
            try {
                synchronized (this.o) {
                    List<String> listB = com.facebook.cache.common.c.b(bVar);
                    String str = null;
                    aVarG = null;
                    for (int i = 0; i < listB.size(); i++) {
                        str = listB.get(i);
                        jVarA.j(str);
                        aVarG = this.i.g(str, bVar);
                        if (aVarG != null) {
                            break;
                        }
                    }
                    if (aVarG == null) {
                        this.f6920e.a(jVarA);
                        this.f.remove(str);
                    } else {
                        k.g(str);
                        this.f6920e.e(jVarA);
                        this.f.add(str);
                    }
                }
                jVarA.b();
                return aVarG;
            } catch (IOException e2) {
                this.k.a(CacheErrorLogger.CacheErrorCategory.GENERIC_IO, q, "getResource", e2);
                jVarA.h(e2);
                this.f6920e.g(jVarA);
                jVarA.b();
                return null;
            }
        } catch (Throwable th) {
            jVarA.b();
            throw th;
        }
    }

    @Override // p1.b.b.a.i
    public boolean d(com.facebook.cache.common.b bVar) {
        synchronized (this.o) {
            List<String> listB = com.facebook.cache.common.c.b(bVar);
            for (int i = 0; i < listB.size(); i++) {
                if (this.f.contains(listB.get(i))) {
                    return true;
                }
            }
            return false;
        }
    }

    @Override // p1.b.b.a.i
    public void e(com.facebook.cache.common.b bVar) {
        synchronized (this.o) {
            try {
                List<String> listB = com.facebook.cache.common.c.b(bVar);
                for (int i = 0; i < listB.size(); i++) {
                    String str = listB.get(i);
                    this.i.i(str);
                    this.f.remove(str);
                }
            } catch (IOException e2) {
                this.k.a(CacheErrorLogger.CacheErrorCategory.DELETE_FILE, q, "delete: " + e2.getMessage(), e2);
            }
        }
    }

    @Override // p1.b.b.a.i
    public boolean f(com.facebook.cache.common.b bVar) {
        synchronized (this.o) {
            if (d(bVar)) {
                return true;
            }
            try {
                List<String> listB = com.facebook.cache.common.c.b(bVar);
                for (int i = 0; i < listB.size(); i++) {
                    String str = listB.get(i);
                    if (this.i.f(str, bVar)) {
                        this.f.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // p1.b.b.a.i
    public p1.b.a.a g(com.facebook.cache.common.b bVar, com.facebook.cache.common.h hVar) throws IOException {
        String strA;
        j jVarA = j.a();
        jVarA.d(bVar);
        this.f6920e.h(jVarA);
        synchronized (this.o) {
            strA = com.facebook.cache.common.c.a(bVar);
        }
        jVarA.j(strA);
        try {
            try {
                d.b bVarR = r(strA, bVar);
                try {
                    bVarR.i(hVar, bVar);
                    p1.b.a.a aVarL = l(bVarR, bVar, strA);
                    jVarA.i(aVarL.size());
                    jVarA.f(this.m.b());
                    this.f6920e.f(jVarA);
                    if (!bVarR.h()) {
                        p1.b.d.d.a.e(q, "Failed to delete temp file");
                    }
                    jVarA.b();
                    return aVarL;
                } catch (Throwable th) {
                    if (!bVarR.h()) {
                        p1.b.d.d.a.e(q, "Failed to delete temp file");
                    }
                    throw th;
                }
            } catch (IOException e2) {
                jVarA.h(e2);
                this.f6920e.d(jVarA);
                p1.b.d.d.a.f(q, "Failed inserting a file into the cache", e2);
                throw e2;
            }
        } catch (Throwable th2) {
            jVarA.b();
            throw th2;
        }
    }
}
