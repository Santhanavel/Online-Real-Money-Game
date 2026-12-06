package okhttp3.k0.e;

import f2.a0;
import f2.c0;
import f2.g;
import f2.h;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.q;
import kotlin.text.f;
import kotlin.text.p;
import kotlin.u.c.l;
import kotlin.u.d.m;

/* JADX INFO: compiled from: DiskLruCache.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Closeable, Flushable {
    public static final long A = -1;
    public static final f B = new f("[a-z0-9_-]{1,120}");
    public static final String C = "CLEAN";
    public static final String S = "DIRTY";
    public static final String T = "REMOVE";
    public static final String U = "READ";
    public static final String v = "journal";
    public static final String w = "journal.tmp";
    public static final String x = "journal.bkp";
    public static final String y = "libcore.io.DiskLruCache";
    public static final String z = "1";
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f6686b;
    private final File c;
    private final File d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f6687e;
    private g f;
    private final LinkedHashMap<String, b> g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private long o;
    private final okhttp3.k0.f.d p;
    private final C0407d q;
    private final okhttp3.k0.i.b r;
    private final File s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f6688t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f6689u;

    /* JADX INFO: compiled from: DiskLruCache.kt */
    public final class a {
        private final boolean[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6690b;
        private final b c;
        final /* synthetic */ d d;

        /* JADX INFO: renamed from: okhttp3.k0.e.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DiskLruCache.kt */
        static final class C0406a extends m implements l<IOException, q> {
            C0406a(int i) {
                super(1);
            }

            public final void a(IOException iOException) {
                kotlin.u.d.l.e(iOException, "it");
                synchronized (a.this.d) {
                    a.this.c();
                    q qVar = q.a;
                }
            }

            @Override // kotlin.u.c.l
            public /* bridge */ /* synthetic */ q invoke(IOException iOException) {
                a(iOException);
                return q.a;
            }
        }

        public a(d dVar, b bVar) {
            kotlin.u.d.l.e(bVar, "entry");
            this.d = dVar;
            this.c = bVar;
            this.a = bVar.g() ? null : new boolean[dVar.H()];
        }

        public final void a() throws IOException {
            synchronized (this.d) {
                if (!(!this.f6690b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (kotlin.u.d.l.a(this.c.b(), this)) {
                    this.d.w(this, false);
                }
                this.f6690b = true;
                q qVar = q.a;
            }
        }

        public final void b() throws IOException {
            synchronized (this.d) {
                if (!(!this.f6690b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (kotlin.u.d.l.a(this.c.b(), this)) {
                    this.d.w(this, true);
                }
                this.f6690b = true;
                q qVar = q.a;
            }
        }

        public final void c() throws IOException {
            if (kotlin.u.d.l.a(this.c.b(), this)) {
                if (this.d.j) {
                    this.d.w(this, false);
                } else {
                    this.c.q(true);
                }
            }
        }

        public final b d() {
            return this.c;
        }

        public final boolean[] e() {
            return this.a;
        }

        public final a0 f(int i) {
            synchronized (this.d) {
                if (!(!this.f6690b)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (!kotlin.u.d.l.a(this.c.b(), this)) {
                    return f2.q.b();
                }
                if (!this.c.g()) {
                    boolean[] zArr = this.a;
                    kotlin.u.d.l.c(zArr);
                    zArr[i] = true;
                }
                try {
                    return new okhttp3.k0.e.e(this.d.G().b(this.c.c().get(i)), new C0406a(i));
                } catch (FileNotFoundException unused) {
                    return f2.q.b();
                }
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    public final class b {
        private final long[] a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<File> f6691b;
        private final List<File> c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6692e;
        private a f;
        private int g;
        private long h;
        private final String i;
        final /* synthetic */ d j;

        /* JADX INFO: compiled from: DiskLruCache.kt */
        public static final class a extends f2.l {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f6693b;

            a(c0 c0Var, c0 c0Var2) {
                super(c0Var2);
            }

            @Override // f2.l, f2.c0, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                if (this.f6693b) {
                    return;
                }
                this.f6693b = true;
                synchronized (b.this.j) {
                    b bVar = b.this;
                    bVar.n(bVar.f() - 1);
                    if (b.this.f() == 0 && b.this.i()) {
                        b.this.j.j0(b.this);
                    }
                    q qVar = q.a;
                }
            }
        }

        public b(d dVar, String str) {
            kotlin.u.d.l.e(str, "key");
            this.j = dVar;
            this.i = str;
            this.a = new long[dVar.H()];
            this.f6691b = new ArrayList();
            this.c = new ArrayList();
            StringBuilder sb = new StringBuilder(this.i);
            sb.append('.');
            int length = sb.length();
            int iH = dVar.H();
            for (int i = 0; i < iH; i++) {
                sb.append(i);
                this.f6691b.add(new File(dVar.F(), sb.toString()));
                sb.append(".tmp");
                this.c.add(new File(dVar.F(), sb.toString()));
                sb.setLength(length);
            }
        }

        private final Void j(List<String> list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }

        private final c0 k(int i) throws FileNotFoundException {
            c0 c0VarA = this.j.G().a(this.f6691b.get(i));
            if (this.j.j) {
                return c0VarA;
            }
            this.g++;
            return new a(c0VarA, c0VarA);
        }

        public final List<File> a() {
            return this.f6691b;
        }

        public final a b() {
            return this.f;
        }

        public final List<File> c() {
            return this.c;
        }

        public final String d() {
            return this.i;
        }

        public final long[] e() {
            return this.a;
        }

        public final int f() {
            return this.g;
        }

        public final boolean g() {
            return this.d;
        }

        public final long h() {
            return this.h;
        }

        public final boolean i() {
            return this.f6692e;
        }

        public final void l(a aVar) {
            this.f = aVar;
        }

        public final void m(List<String> list) throws IOException {
            kotlin.u.d.l.e(list, "strings");
            if (list.size() != this.j.H()) {
                j(list);
                throw null;
            }
            try {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    this.a[i] = Long.parseLong(list.get(i));
                }
            } catch (NumberFormatException unused) {
                j(list);
                throw null;
            }
        }

        public final void n(int i) {
            this.g = i;
        }

        public final void o(boolean z) {
            this.d = z;
        }

        public final void p(long j) {
            this.h = j;
        }

        public final void q(boolean z) {
            this.f6692e = z;
        }

        public final c r() {
            d dVar = this.j;
            if (okhttp3.k0.c.g && !Thread.holdsLock(dVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST hold lock on ");
                sb.append(dVar);
                throw new AssertionError(sb.toString());
            }
            if (!this.d) {
                return null;
            }
            if (!this.j.j && (this.f != null || this.f6692e)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.a.clone();
            try {
                int iH = this.j.H();
                for (int i = 0; i < iH; i++) {
                    arrayList.add(k(i));
                }
                return new c(this.j, this.i, this.h, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    okhttp3.k0.c.j((c0) it.next());
                }
                try {
                    this.j.j0(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void s(g gVar) throws IOException {
            kotlin.u.d.l.e(gVar, "writer");
            for (long j : this.a) {
                gVar.K(32).D0(j);
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    public final class c implements Closeable {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f6694b;
        private final List<c0> c;
        final /* synthetic */ d d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(d dVar, String str, long j, List<? extends c0> list, long[] jArr) {
            kotlin.u.d.l.e(str, "key");
            kotlin.u.d.l.e(list, "sources");
            kotlin.u.d.l.e(jArr, "lengths");
            this.d = dVar;
            this.a = str;
            this.f6694b = j;
            this.c = list;
        }

        public final a a() throws IOException {
            return this.d.y(this.a, this.f6694b);
        }

        public final c0 b(int i) {
            return this.c.get(i);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<c0> it = this.c.iterator();
            while (it.hasNext()) {
                okhttp3.k0.c.j(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.k0.e.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskLruCache.kt */
    public static final class C0407d extends okhttp3.k0.f.a {
        C0407d(String str) {
            super(str, false, 2, null);
        }

        @Override // okhttp3.k0.f.a
        public long f() {
            synchronized (d.this) {
                if (!d.this.k || d.this.E()) {
                    return -1L;
                }
                try {
                    d.this.r0();
                } catch (IOException unused) {
                    d.this.m = true;
                }
                try {
                    if (d.this.L()) {
                        d.this.a0();
                        d.this.h = 0;
                    }
                } catch (IOException unused2) {
                    d.this.n = true;
                    d.this.f = f2.q.c(f2.q.b());
                }
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: DiskLruCache.kt */
    static final class e extends m implements l<IOException, q> {
        e() {
            super(1);
        }

        public final void a(IOException iOException) {
            kotlin.u.d.l.e(iOException, "it");
            d dVar = d.this;
            if (!okhttp3.k0.c.g || Thread.holdsLock(dVar)) {
                d.this.i = true;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(dVar);
            throw new AssertionError(sb.toString());
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ q invoke(IOException iOException) {
            a(iOException);
            return q.a;
        }
    }

    public d(okhttp3.k0.i.b bVar, File file, int i, int i2, long j, okhttp3.k0.f.e eVar) {
        kotlin.u.d.l.e(bVar, "fileSystem");
        kotlin.u.d.l.e(file, "directory");
        kotlin.u.d.l.e(eVar, "taskRunner");
        this.r = bVar;
        this.s = file;
        this.f6688t = i;
        this.f6689u = i2;
        this.a = j;
        this.g = new LinkedHashMap<>(0, 0.75f, true);
        this.p = eVar.i();
        this.q = new C0407d(okhttp3.k0.c.h + " Cache");
        if (!(j > 0)) {
            throw new IllegalArgumentException("maxSize <= 0".toString());
        }
        if (!(this.f6689u > 0)) {
            throw new IllegalArgumentException("valueCount <= 0".toString());
        }
        this.f6686b = new File(this.s, v);
        this.c = new File(this.s, w);
        this.d = new File(this.s, x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L() {
        int i = this.h;
        return i >= 2000 && i >= this.g.size();
    }

    private final g N() throws FileNotFoundException {
        return f2.q.c(new okhttp3.k0.e.e(this.r.g(this.f6686b), new e()));
    }

    private final void T() throws IOException {
        this.r.f(this.c);
        Iterator<b> it = this.g.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            kotlin.u.d.l.d(next, "i.next()");
            b bVar = next;
            int i = 0;
            if (bVar.b() == null) {
                int i2 = this.f6689u;
                while (i < i2) {
                    this.f6687e += bVar.e()[i];
                    i++;
                }
            } else {
                bVar.l(null);
                int i3 = this.f6689u;
                while (i < i3) {
                    this.r.f(bVar.a().get(i));
                    this.r.f(bVar.c().get(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    private final void W() throws IOException {
        h hVarD = f2.q.d(this.r.a(this.f6686b));
        try {
            String strN0 = hVarD.n0();
            String strN1 = hVarD.n0();
            String strN2 = hVarD.n0();
            String strN3 = hVarD.n0();
            String strN4 = hVarD.n0();
            if (!(!kotlin.u.d.l.a(y, strN0)) && !(!kotlin.u.d.l.a(z, strN1)) && !(!kotlin.u.d.l.a(String.valueOf(this.f6688t), strN2)) && !(!kotlin.u.d.l.a(String.valueOf(this.f6689u), strN3))) {
                int i = 0;
                if (!(strN4.length() > 0)) {
                    while (true) {
                        try {
                            Y(hVarD.n0());
                            i++;
                        } catch (EOFException unused) {
                            this.h = i - this.g.size();
                            if (hVarD.I()) {
                                this.f = N();
                            } else {
                                a0();
                            }
                            q qVar = q.a;
                            kotlin.io.a.a(hVarD, null);
                            return;
                        }
                    }
                }
            }
            throw new IOException("unexpected journal header: [" + strN0 + ", " + strN1 + ", " + strN3 + ", " + strN4 + ']');
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.a.a(hVarD, th);
                throw th2;
            }
        }
    }

    private final void Y(String str) throws IOException {
        String strSubstring;
        int iQ = kotlin.text.q.Q(str, ' ', 0, false, 6, null);
        if (iQ == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iQ + 1;
        int iQ2 = kotlin.text.q.Q(str, ' ', i, false, 4, null);
        if (iQ2 == -1) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str.substring(i);
            kotlin.u.d.l.d(strSubstring, "(this as java.lang.String).substring(startIndex)");
            if (iQ == T.length() && p.B(str, T, false, 2, null)) {
                this.g.remove(strSubstring);
                return;
            }
        } else {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str.substring(i, iQ2);
            kotlin.u.d.l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        b bVar = this.g.get(strSubstring);
        if (bVar == null) {
            bVar = new b(this, strSubstring);
            this.g.put(strSubstring, bVar);
        }
        if (iQ2 != -1 && iQ == C.length() && p.B(str, C, false, 2, null)) {
            int i2 = iQ2 + 1;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring2 = str.substring(i2);
            kotlin.u.d.l.d(strSubstring2, "(this as java.lang.String).substring(startIndex)");
            List<String> listN0 = kotlin.text.q.n0(strSubstring2, new char[]{' '}, false, 0, 6, null);
            bVar.o(true);
            bVar.l(null);
            bVar.m(listN0);
            return;
        }
        if (iQ2 == -1 && iQ == S.length() && p.B(str, S, false, 2, null)) {
            bVar.l(new a(this, bVar));
            return;
        }
        if (iQ2 == -1 && iQ == U.length() && p.B(str, U, false, 2, null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private final boolean m0() throws IOException {
        for (b bVar : this.g.values()) {
            if (!bVar.i()) {
                kotlin.u.d.l.d(bVar, "toEvict");
                j0(bVar);
                return true;
            }
        }
        return false;
    }

    private final synchronized void s() {
        if (!(!this.l)) {
            throw new IllegalStateException("cache is closed".toString());
        }
    }

    private final void x0(String str) {
        if (B.a(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    public static /* synthetic */ a z(d dVar, String str, long j, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            j = A;
        }
        return dVar.y(str, j);
    }

    public final synchronized c D(String str) throws IOException {
        kotlin.u.d.l.e(str, "key");
        J();
        s();
        x0(str);
        b bVar = this.g.get(str);
        if (bVar == null) {
            return null;
        }
        kotlin.u.d.l.d(bVar, "lruEntries[key] ?: return null");
        c cVarR = bVar.r();
        if (cVarR == null) {
            return null;
        }
        this.h++;
        g gVar = this.f;
        kotlin.u.d.l.c(gVar);
        gVar.X(U).K(32).X(str).K(10);
        if (L()) {
            okhttp3.k0.f.d.j(this.p, this.q, 0L, 2, null);
        }
        return cVarR;
    }

    public final boolean E() {
        return this.l;
    }

    public final File F() {
        return this.s;
    }

    public final okhttp3.k0.i.b G() {
        return this.r;
    }

    public final int H() {
        return this.f6689u;
    }

    public final synchronized void J() throws IOException {
        if (okhttp3.k0.c.g && !Thread.holdsLock(this)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            kotlin.u.d.l.d(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(this);
            throw new AssertionError(sb.toString());
        }
        if (this.k) {
            return;
        }
        if (this.r.d(this.d)) {
            if (this.r.d(this.f6686b)) {
                this.r.f(this.d);
            } else {
                this.r.e(this.d, this.f6686b);
            }
        }
        this.j = okhttp3.k0.c.C(this.r, this.d);
        if (this.r.d(this.f6686b)) {
            try {
                W();
                T();
                this.k = true;
                return;
            } catch (IOException e2) {
                okhttp3.k0.j.h.c.g().k("DiskLruCache " + this.s + " is corrupt: " + e2.getMessage() + ", removing", 5, e2);
                try {
                    x();
                    this.l = false;
                    a0();
                    this.k = true;
                } catch (Throwable th) {
                    this.l = false;
                    throw th;
                }
            }
        }
        a0();
        this.k = true;
    }

    public final synchronized void a0() throws IOException {
        try {
            g gVar = this.f;
            if (gVar != null) {
                gVar.close();
            }
            g gVarC = f2.q.c(this.r.b(this.c));
            try {
                gVarC.X(y).K(10);
                gVarC.X(z).K(10);
                gVarC.D0(this.f6688t).K(10);
                gVarC.D0(this.f6689u).K(10);
                gVarC.K(10);
                for (b bVar : this.g.values()) {
                    if (bVar.b() != null) {
                        gVarC.X(S).K(32);
                        gVarC.X(bVar.d());
                        gVarC.K(10);
                    } else {
                        gVarC.X(C).K(32);
                        gVarC.X(bVar.d());
                        bVar.s(gVarC);
                        gVarC.K(10);
                    }
                }
                q qVar = q.a;
                kotlin.io.a.a(gVarC, null);
                if (this.r.d(this.f6686b)) {
                    this.r.e(this.f6686b, this.d);
                }
                this.r.e(this.c, this.f6686b);
                this.r.f(this.d);
                this.f = N();
                this.i = false;
                this.n = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.a.a(gVarC, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        a aVarB;
        if (this.k && !this.l) {
            Collection<b> collectionValues = this.g.values();
            kotlin.u.d.l.d(collectionValues, "lruEntries.values");
            Object[] array = collectionValues.toArray(new b[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            for (b bVar : (b[]) array) {
                if (bVar.b() != null && (aVarB = bVar.b()) != null) {
                    aVarB.c();
                }
            }
            r0();
            g gVar = this.f;
            kotlin.u.d.l.c(gVar);
            gVar.close();
            this.f = null;
            this.l = true;
            return;
        }
        this.l = true;
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.k) {
            s();
            r0();
            g gVar = this.f;
            kotlin.u.d.l.c(gVar);
            gVar.flush();
        }
    }

    public final synchronized boolean i0(String str) throws IOException {
        kotlin.u.d.l.e(str, "key");
        J();
        s();
        x0(str);
        b bVar = this.g.get(str);
        if (bVar == null) {
            return false;
        }
        kotlin.u.d.l.d(bVar, "lruEntries[key] ?: return false");
        boolean zJ0 = j0(bVar);
        if (zJ0 && this.f6687e <= this.a) {
            this.m = false;
        }
        return zJ0;
    }

    public final boolean j0(b bVar) throws IOException {
        g gVar;
        kotlin.u.d.l.e(bVar, "entry");
        if (!this.j) {
            if (bVar.f() > 0 && (gVar = this.f) != null) {
                gVar.X(S);
                gVar.K(32);
                gVar.X(bVar.d());
                gVar.K(10);
                gVar.flush();
            }
            if (bVar.f() > 0 || bVar.b() != null) {
                bVar.q(true);
                return true;
            }
        }
        a aVarB = bVar.b();
        if (aVarB != null) {
            aVarB.c();
        }
        int i = this.f6689u;
        for (int i2 = 0; i2 < i; i2++) {
            this.r.f(bVar.a().get(i2));
            this.f6687e -= bVar.e()[i2];
            bVar.e()[i2] = 0;
        }
        this.h++;
        g gVar2 = this.f;
        if (gVar2 != null) {
            gVar2.X(T);
            gVar2.K(32);
            gVar2.X(bVar.d());
            gVar2.K(10);
        }
        this.g.remove(bVar.d());
        if (L()) {
            okhttp3.k0.f.d.j(this.p, this.q, 0L, 2, null);
        }
        return true;
    }

    public final void r0() throws IOException {
        while (this.f6687e > this.a) {
            if (!m0()) {
                return;
            }
        }
        this.m = false;
    }

    public final synchronized void w(a aVar, boolean z2) throws IOException {
        kotlin.u.d.l.e(aVar, "editor");
        b bVarD = aVar.d();
        if (!kotlin.u.d.l.a(bVarD.b(), aVar)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (z2 && !bVarD.g()) {
            int i = this.f6689u;
            for (int i2 = 0; i2 < i; i2++) {
                boolean[] zArrE = aVar.e();
                kotlin.u.d.l.c(zArrE);
                if (!zArrE[i2]) {
                    aVar.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                }
                if (!this.r.d(bVarD.c().get(i2))) {
                    aVar.a();
                    return;
                }
            }
        }
        int i3 = this.f6689u;
        for (int i4 = 0; i4 < i3; i4++) {
            File file = bVarD.c().get(i4);
            if (!z2 || bVarD.i()) {
                this.r.f(file);
            } else if (this.r.d(file)) {
                File file2 = bVarD.a().get(i4);
                this.r.e(file, file2);
                long j = bVarD.e()[i4];
                long jH = this.r.h(file2);
                bVarD.e()[i4] = jH;
                this.f6687e = (this.f6687e - j) + jH;
            }
        }
        bVarD.l(null);
        if (bVarD.i()) {
            j0(bVarD);
            return;
        }
        this.h++;
        g gVar = this.f;
        kotlin.u.d.l.c(gVar);
        if (bVarD.g() || z2) {
            bVarD.o(true);
            gVar.X(C).K(32);
            gVar.X(bVarD.d());
            bVarD.s(gVar);
            gVar.K(10);
            if (z2) {
                long j2 = this.o;
                this.o = 1 + j2;
                bVarD.p(j2);
            }
        } else {
            this.g.remove(bVarD.d());
            gVar.X(T).K(32);
            gVar.X(bVarD.d());
            gVar.K(10);
        }
        gVar.flush();
        if (this.f6687e > this.a || L()) {
            okhttp3.k0.f.d.j(this.p, this.q, 0L, 2, null);
        }
    }

    public final void x() throws IOException {
        close();
        this.r.c(this.s);
    }

    public final synchronized a y(String str, long j) throws IOException {
        kotlin.u.d.l.e(str, "key");
        J();
        s();
        x0(str);
        b bVar = this.g.get(str);
        if (j != A && (bVar == null || bVar.h() != j)) {
            return null;
        }
        if ((bVar != null ? bVar.b() : null) != null) {
            return null;
        }
        if (bVar != null && bVar.f() != 0) {
            return null;
        }
        if (!this.m && !this.n) {
            g gVar = this.f;
            kotlin.u.d.l.c(gVar);
            gVar.X(S).K(32).X(str).K(10);
            gVar.flush();
            if (this.i) {
                return null;
            }
            if (bVar == null) {
                bVar = new b(this, str);
                this.g.put(str, bVar);
            }
            a aVar = new a(this, bVar);
            bVar.l(aVar);
            return aVar;
        }
        okhttp3.k0.f.d.j(this.p, this.q, 0L, 2, null);
        return null;
    }
}
