package androidx.work;

import android.os.Build;

/* JADX INFO: compiled from: Constraints.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b i = new a().a();
    private NetworkType a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1756b;
    private boolean c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1757e;
    private long f;
    private long g;
    private c h;

    /* JADX INFO: compiled from: Constraints.java */
    public static final class a {
        boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f1758b = false;
        NetworkType c = NetworkType.NOT_REQUIRED;
        boolean d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f1759e = false;
        long f = -1;
        long g = -1;
        c h = new c();

        public b a() {
            return new b(this);
        }
    }

    public b() {
        this.a = NetworkType.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new c();
    }

    public c a() {
        return this.h;
    }

    public NetworkType b() {
        return this.a;
    }

    public long c() {
        return this.f;
    }

    public long d() {
        return this.g;
    }

    public boolean e() {
        return this.h.c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f1756b == bVar.f1756b && this.c == bVar.c && this.d == bVar.d && this.f1757e == bVar.f1757e && this.f == bVar.f && this.g == bVar.g && this.a == bVar.a) {
            return this.h.equals(bVar.h);
        }
        return false;
    }

    public boolean f() {
        return this.d;
    }

    public boolean g() {
        return this.f1756b;
    }

    public boolean h() {
        return this.c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + (this.f1756b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f1757e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.h.hashCode();
    }

    public boolean i() {
        return this.f1757e;
    }

    public void j(c cVar) {
        this.h = cVar;
    }

    public void k(NetworkType networkType) {
        this.a = networkType;
    }

    public void l(boolean z) {
        this.d = z;
    }

    public void m(boolean z) {
        this.f1756b = z;
    }

    public void n(boolean z) {
        this.c = z;
    }

    public void o(boolean z) {
        this.f1757e = z;
    }

    public void p(long j) {
        this.f = j;
    }

    public void q(long j) {
        this.g = j;
    }

    b(a aVar) {
        this.a = NetworkType.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new c();
        this.f1756b = aVar.a;
        this.c = Build.VERSION.SDK_INT >= 23 && aVar.f1758b;
        this.a = aVar.c;
        this.d = aVar.d;
        this.f1757e = aVar.f1759e;
        if (Build.VERSION.SDK_INT >= 24) {
            this.h = aVar.h;
            this.f = aVar.f;
            this.g = aVar.g;
        }
    }

    public b(b bVar) {
        this.a = NetworkType.NOT_REQUIRED;
        this.f = -1L;
        this.g = -1L;
        this.h = new c();
        this.f1756b = bVar.f1756b;
        this.c = bVar.c;
        this.a = bVar.a;
        this.d = bVar.d;
        this.f1757e = bVar.f1757e;
        this.h = bVar.h;
    }
}
