package androidx.work.impl.n;

import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: WorkSpec.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    private static final String s = androidx.work.m.f("WorkSpec");
    public String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WorkInfo$State f1830b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.work.d f1831e;
    public androidx.work.d f;
    public long g;
    public long h;
    public long i;
    public androidx.work.b j;
    public int k;
    public BackoffPolicy l;
    public long m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public OutOfQuotaPolicy r;

    /* JADX INFO: compiled from: WorkSpec.java */
    public static class a {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WorkInfo$State f1832b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f1832b != aVar.f1832b) {
                return false;
            }
            return this.a.equals(aVar.a);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.f1832b.hashCode();
        }
    }

    public p(String str, String str2) {
        this.f1830b = WorkInfo$State.ENQUEUED;
        androidx.work.d dVar = androidx.work.d.c;
        this.f1831e = dVar;
        this.f = dVar;
        this.j = androidx.work.b.i;
        this.l = BackoffPolicy.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = str;
        this.c = str2;
    }

    public long a() {
        if (c()) {
            return this.n + Math.min(18000000L, this.l == BackoffPolicy.LINEAR ? this.m * ((long) this.k) : (long) Math.scalb(this.m, this.k - 1));
        }
        if (!d()) {
            long jCurrentTimeMillis = this.n;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis + this.g;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j = this.n;
        if (j == 0) {
            j = this.g + jCurrentTimeMillis2;
        }
        if (this.i != this.h) {
            return j + this.h + (this.n == 0 ? this.i * (-1) : 0L);
        }
        return j + (this.n != 0 ? this.h : 0L);
    }

    public boolean b() {
        return !androidx.work.b.i.equals(this.j);
    }

    public boolean c() {
        return this.f1830b == WorkInfo$State.ENQUEUED && this.k > 0;
    }

    public boolean d() {
        return this.h != 0;
    }

    public void e(long j) {
        if (j < 900000) {
            androidx.work.m.c().h(s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j = 900000;
        }
        f(j, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        if (this.g != pVar.g || this.h != pVar.h || this.i != pVar.i || this.k != pVar.k || this.m != pVar.m || this.n != pVar.n || this.o != pVar.o || this.p != pVar.p || this.q != pVar.q || !this.a.equals(pVar.a) || this.f1830b != pVar.f1830b || !this.c.equals(pVar.c)) {
            return false;
        }
        String str = this.d;
        if (str == null ? pVar.d == null : str.equals(pVar.d)) {
            return this.f1831e.equals(pVar.f1831e) && this.f.equals(pVar.f) && this.j.equals(pVar.j) && this.l == pVar.l && this.r == pVar.r;
        }
        return false;
    }

    public void f(long j, long j2) {
        if (j < 900000) {
            androidx.work.m.c().h(s, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            j = 900000;
        }
        if (j2 < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            androidx.work.m.c().h(s, String.format("Flex duration lesser than minimum allowed value; Changed to %s", Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)), new Throwable[0]);
            j2 = 300000;
        }
        if (j2 > j) {
            androidx.work.m.c().h(s, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j)), new Throwable[0]);
            j2 = j;
        }
        this.h = j;
        this.i = j2;
    }

    public int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.f1830b.hashCode()) * 31) + this.c.hashCode()) * 31;
        String str = this.d;
        int iHashCode2 = (((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f1831e.hashCode()) * 31) + this.f.hashCode()) * 31;
        long j = this.g;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.h;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.i;
        int iHashCode3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l.hashCode()) * 31;
        long j4 = this.m;
        int i3 = (iHashCode3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.n;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.o;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.p;
        return ((((i5 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + (this.q ? 1 : 0)) * 31) + this.r.hashCode();
    }

    public String toString() {
        return "{WorkSpec: " + this.a + "}";
    }

    public p(p pVar) {
        this.f1830b = WorkInfo$State.ENQUEUED;
        androidx.work.d dVar = androidx.work.d.c;
        this.f1831e = dVar;
        this.f = dVar;
        this.j = androidx.work.b.i;
        this.l = BackoffPolicy.EXPONENTIAL;
        this.m = 30000L;
        this.p = -1L;
        this.r = OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        this.a = pVar.a;
        this.c = pVar.c;
        this.f1830b = pVar.f1830b;
        this.d = pVar.d;
        this.f1831e = new androidx.work.d(pVar.f1831e);
        this.f = new androidx.work.d(pVar.f);
        this.g = pVar.g;
        this.h = pVar.h;
        this.i = pVar.i;
        this.j = new androidx.work.b(pVar.j);
        this.k = pVar.k;
        this.l = pVar.l;
        this.m = pVar.m;
        this.n = pVar.n;
        this.o = pVar.o;
        this.p = pVar.p;
        this.q = pVar.q;
        this.r = pVar.r;
    }
}
