package okhttp3.internal.http2;

import f2.c0;
import f2.q;
import in.juspay.hypersdk.core.Labels;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.w;

/* JADX INFO: compiled from: Hpack.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    private static final okhttp3.internal.http2.a[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<f2.i, Integer> f6629b;
    public static final b c;

    static {
        b bVar = new b();
        c = bVar;
        a = new okhttp3.internal.http2.a[]{new okhttp3.internal.http2.a(okhttp3.internal.http2.a.i, ""), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f, "GET"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f, "POST"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.g, "/"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.g, "/index.html"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.h, "http"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.h, "https"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f6627e, "200"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f6627e, "204"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f6627e, "206"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f6627e, "304"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f6627e, "400"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f6627e, "404"), new okhttp3.internal.http2.a(okhttp3.internal.http2.a.f6627e, "500"), new okhttp3.internal.http2.a("accept-charset", ""), new okhttp3.internal.http2.a("accept-encoding", "gzip, deflate"), new okhttp3.internal.http2.a("accept-language", ""), new okhttp3.internal.http2.a("accept-ranges", ""), new okhttp3.internal.http2.a("accept", ""), new okhttp3.internal.http2.a("access-control-allow-origin", ""), new okhttp3.internal.http2.a("age", ""), new okhttp3.internal.http2.a("allow", ""), new okhttp3.internal.http2.a("authorization", ""), new okhttp3.internal.http2.a("cache-control", ""), new okhttp3.internal.http2.a("content-disposition", ""), new okhttp3.internal.http2.a("content-encoding", ""), new okhttp3.internal.http2.a("content-language", ""), new okhttp3.internal.http2.a("content-length", ""), new okhttp3.internal.http2.a("content-location", ""), new okhttp3.internal.http2.a("content-range", ""), new okhttp3.internal.http2.a("content-type", ""), new okhttp3.internal.http2.a("cookie", ""), new okhttp3.internal.http2.a("date", ""), new okhttp3.internal.http2.a("etag", ""), new okhttp3.internal.http2.a("expect", ""), new okhttp3.internal.http2.a("expires", ""), new okhttp3.internal.http2.a("from", ""), new okhttp3.internal.http2.a("host", ""), new okhttp3.internal.http2.a("if-match", ""), new okhttp3.internal.http2.a("if-modified-since", ""), new okhttp3.internal.http2.a("if-none-match", ""), new okhttp3.internal.http2.a("if-range", ""), new okhttp3.internal.http2.a("if-unmodified-since", ""), new okhttp3.internal.http2.a("last-modified", ""), new okhttp3.internal.http2.a("link", ""), new okhttp3.internal.http2.a("location", ""), new okhttp3.internal.http2.a("max-forwards", ""), new okhttp3.internal.http2.a("proxy-authenticate", ""), new okhttp3.internal.http2.a("proxy-authorization", ""), new okhttp3.internal.http2.a("range", ""), new okhttp3.internal.http2.a("referer", ""), new okhttp3.internal.http2.a("refresh", ""), new okhttp3.internal.http2.a("retry-after", ""), new okhttp3.internal.http2.a("server", ""), new okhttp3.internal.http2.a("set-cookie", ""), new okhttp3.internal.http2.a("strict-transport-security", ""), new okhttp3.internal.http2.a("transfer-encoding", ""), new okhttp3.internal.http2.a("user-agent", ""), new okhttp3.internal.http2.a("vary", ""), new okhttp3.internal.http2.a("via", ""), new okhttp3.internal.http2.a("www-authenticate", "")};
        f6629b = bVar.d();
    }

    private b() {
    }

    private final Map<f2.i, Integer> d() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int length = a.length;
        for (int i = 0; i < length; i++) {
            if (!linkedHashMap.containsKey(a[i].f6628b)) {
                linkedHashMap.put(a[i].f6628b, Integer.valueOf(i));
            }
        }
        Map<f2.i, Integer> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.u.d.l.d(mapUnmodifiableMap, "Collections.unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    public final f2.i a(f2.i iVar) throws IOException {
        kotlin.u.d.l.e(iVar, "name");
        int iV = iVar.v();
        for (int i = 0; i < iV; i++) {
            byte b2 = (byte) 65;
            byte b3 = (byte) 90;
            byte bF = iVar.f(i);
            if (b2 <= bF && b3 >= bF) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + iVar.z());
            }
        }
        return iVar;
    }

    public final Map<f2.i, Integer> b() {
        return f6629b;
    }

    public final okhttp3.internal.http2.a[] c() {
        return a;
    }

    /* JADX INFO: compiled from: Hpack.kt */
    public static final class a {
        private final List<okhttp3.internal.http2.a> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f2.h f6630b;
        public okhttp3.internal.http2.a[] c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f6631e;
        public int f;
        private final int g;
        private int h;

        public a(c0 c0Var, int i, int i2) {
            kotlin.u.d.l.e(c0Var, "source");
            this.g = i;
            this.h = i2;
            this.a = new ArrayList();
            this.f6630b = q.d(c0Var);
            okhttp3.internal.http2.a[] aVarArr = new okhttp3.internal.http2.a[8];
            this.c = aVarArr;
            this.d = aVarArr.length - 1;
        }

        private final void a() {
            int i = this.h;
            int i2 = this.f;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    d(i2 - i);
                }
            }
        }

        private final void b() {
            kotlin.collections.i.j(this.c, null, 0, 0, 6, null);
            this.d = this.c.length - 1;
            this.f6631e = 0;
            this.f = 0;
        }

        private final int c(int i) {
            return this.d + 1 + i;
        }

        private final int d(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.c.length;
                while (true) {
                    length--;
                    if (length < this.d || i <= 0) {
                        break;
                    }
                    okhttp3.internal.http2.a aVar = this.c[length];
                    kotlin.u.d.l.c(aVar);
                    int i3 = aVar.a;
                    i -= i3;
                    this.f -= i3;
                    this.f6631e--;
                    i2++;
                }
                okhttp3.internal.http2.a[] aVarArr = this.c;
                int i4 = this.d;
                System.arraycopy(aVarArr, i4 + 1, aVarArr, i4 + 1 + i2, this.f6631e);
                this.d += i2;
            }
            return i2;
        }

        private final f2.i f(int i) throws IOException {
            if (h(i)) {
                return b.c.c()[i].f6628b;
            }
            int iC = c(i - b.c.c().length);
            if (iC >= 0) {
                okhttp3.internal.http2.a[] aVarArr = this.c;
                if (iC < aVarArr.length) {
                    okhttp3.internal.http2.a aVar = aVarArr[iC];
                    kotlin.u.d.l.c(aVar);
                    return aVar.f6628b;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private final void g(int i, okhttp3.internal.http2.a aVar) {
            this.a.add(aVar);
            int i2 = aVar.a;
            if (i != -1) {
                okhttp3.internal.http2.a aVar2 = this.c[c(i)];
                kotlin.u.d.l.c(aVar2);
                i2 -= aVar2.a;
            }
            int i3 = this.h;
            if (i2 > i3) {
                b();
                return;
            }
            int iD = d((this.f + i2) - i3);
            if (i == -1) {
                int i4 = this.f6631e + 1;
                okhttp3.internal.http2.a[] aVarArr = this.c;
                if (i4 > aVarArr.length) {
                    okhttp3.internal.http2.a[] aVarArr2 = new okhttp3.internal.http2.a[aVarArr.length * 2];
                    System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                    this.d = this.c.length - 1;
                    this.c = aVarArr2;
                }
                int i5 = this.d;
                this.d = i5 - 1;
                this.c[i5] = aVar;
                this.f6631e++;
            } else {
                this.c[i + c(i) + iD] = aVar;
            }
            this.f += i2;
        }

        private final boolean h(int i) {
            return i >= 0 && i <= b.c.c().length - 1;
        }

        private final int i() throws IOException {
            return okhttp3.k0.c.b(this.f6630b.readByte(), 255);
        }

        private final void l(int i) throws IOException {
            if (h(i)) {
                this.a.add(b.c.c()[i]);
                return;
            }
            int iC = c(i - b.c.c().length);
            if (iC >= 0) {
                okhttp3.internal.http2.a[] aVarArr = this.c;
                if (iC < aVarArr.length) {
                    List<okhttp3.internal.http2.a> list = this.a;
                    okhttp3.internal.http2.a aVar = aVarArr[iC];
                    kotlin.u.d.l.c(aVar);
                    list.add(aVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private final void n(int i) throws IOException {
            g(-1, new okhttp3.internal.http2.a(f(i), j()));
        }

        private final void o() throws IOException {
            b bVar = b.c;
            f2.i iVarJ = j();
            bVar.a(iVarJ);
            g(-1, new okhttp3.internal.http2.a(iVarJ, j()));
        }

        private final void p(int i) throws IOException {
            this.a.add(new okhttp3.internal.http2.a(f(i), j()));
        }

        private final void q() throws IOException {
            b bVar = b.c;
            f2.i iVarJ = j();
            bVar.a(iVarJ);
            this.a.add(new okhttp3.internal.http2.a(iVarJ, j()));
        }

        public final List<okhttp3.internal.http2.a> e() {
            List<okhttp3.internal.http2.a> listA0 = w.a0(this.a);
            this.a.clear();
            return listA0;
        }

        public final f2.i j() throws IOException {
            int i = i();
            boolean z = (i & 128) == 128;
            long jM = m(i, 127);
            if (!z) {
                return this.f6630b.o(jM);
            }
            f2.f fVar = new f2.f();
            i.d.b(this.f6630b, jM, fVar);
            return fVar.W();
        }

        public final void k() throws IOException {
            while (!this.f6630b.I()) {
                int iB = okhttp3.k0.c.b(this.f6630b.readByte(), 255);
                if (iB == 128) {
                    throw new IOException("index == 0");
                }
                if ((iB & 128) == 128) {
                    l(m(iB, 127) - 1);
                } else if (iB == 64) {
                    o();
                } else if ((iB & 64) == 64) {
                    n(m(iB, 63) - 1);
                } else if ((iB & 32) == 32) {
                    int iM = m(iB, 31);
                    this.h = iM;
                    if (iM < 0 || iM > this.g) {
                        throw new IOException("Invalid dynamic table size update " + this.h);
                    }
                    a();
                } else if (iB == 16 || iB == 0) {
                    q();
                } else {
                    p(m(iB, 15) - 1);
                }
            }
        }

        public final int m(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = i();
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }

        public /* synthetic */ a(c0 c0Var, int i, int i2, int i3, kotlin.u.d.g gVar) {
            this(c0Var, i, (i3 & 4) != 0 ? i : i2);
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.http2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Hpack.kt */
    public static final class C0402b {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6632b;
        public int c;
        public okhttp3.internal.http2.a[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6633e;
        public int f;
        public int g;
        public int h;
        private final boolean i;
        private final f2.f j;

        public C0402b(int i, boolean z, f2.f fVar) {
            kotlin.u.d.l.e(fVar, "out");
            this.h = i;
            this.i = z;
            this.j = fVar;
            this.a = Integer.MAX_VALUE;
            this.c = i;
            okhttp3.internal.http2.a[] aVarArr = new okhttp3.internal.http2.a[8];
            this.d = aVarArr;
            this.f6633e = aVarArr.length - 1;
        }

        private final void a() {
            int i = this.c;
            int i2 = this.g;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    c(i2 - i);
                }
            }
        }

        private final void b() {
            kotlin.collections.i.j(this.d, null, 0, 0, 6, null);
            this.f6633e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
        }

        private final int c(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.d.length;
                while (true) {
                    length--;
                    if (length < this.f6633e || i <= 0) {
                        break;
                    }
                    okhttp3.internal.http2.a aVar = this.d[length];
                    kotlin.u.d.l.c(aVar);
                    i -= aVar.a;
                    int i3 = this.g;
                    okhttp3.internal.http2.a aVar2 = this.d[length];
                    kotlin.u.d.l.c(aVar2);
                    this.g = i3 - aVar2.a;
                    this.f--;
                    i2++;
                }
                okhttp3.internal.http2.a[] aVarArr = this.d;
                int i4 = this.f6633e;
                System.arraycopy(aVarArr, i4 + 1, aVarArr, i4 + 1 + i2, this.f);
                okhttp3.internal.http2.a[] aVarArr2 = this.d;
                int i5 = this.f6633e;
                Arrays.fill(aVarArr2, i5 + 1, i5 + 1 + i2, (Object) null);
                this.f6633e += i2;
            }
            return i2;
        }

        private final void d(okhttp3.internal.http2.a aVar) {
            int i = aVar.a;
            int i2 = this.c;
            if (i > i2) {
                b();
                return;
            }
            c((this.g + i) - i2);
            int i3 = this.f + 1;
            okhttp3.internal.http2.a[] aVarArr = this.d;
            if (i3 > aVarArr.length) {
                okhttp3.internal.http2.a[] aVarArr2 = new okhttp3.internal.http2.a[aVarArr.length * 2];
                System.arraycopy(aVarArr, 0, aVarArr2, aVarArr.length, aVarArr.length);
                this.f6633e = this.d.length - 1;
                this.d = aVarArr2;
            }
            int i4 = this.f6633e;
            this.f6633e = i4 - 1;
            this.d[i4] = aVar;
            this.f++;
            this.g += i;
        }

        public final void e(int i) {
            this.h = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.c;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.a = Math.min(this.a, iMin);
            }
            this.f6632b = true;
            this.c = iMin;
            a();
        }

        public final void f(f2.i iVar) throws IOException {
            kotlin.u.d.l.e(iVar, Labels.Device.DATA);
            if (!this.i || i.d.d(iVar) >= iVar.v()) {
                h(iVar.v(), 127, 0);
                this.j.N0(iVar);
                return;
            }
            f2.f fVar = new f2.f();
            i.d.c(iVar, fVar);
            f2.i iVarW = fVar.W();
            h(iVarW.v(), 127, 128);
            this.j.N0(iVarW);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x007e  */
        public final void g(List<okhttp3.internal.http2.a> list) throws IOException {
            int length;
            int length2;
            kotlin.u.d.l.e(list, "headerBlock");
            if (this.f6632b) {
                int i = this.a;
                if (i < this.c) {
                    h(i, 31, 32);
                }
                this.f6632b = false;
                this.a = Integer.MAX_VALUE;
                h(this.c, 31, 32);
            }
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                okhttp3.internal.http2.a aVar = list.get(i2);
                f2.i iVarX = aVar.f6628b.x();
                f2.i iVar = aVar.c;
                Integer num = b.c.b().get(iVarX);
                if (num != null) {
                    length = num.intValue() + 1;
                    if (2 > length || 7 < length) {
                        length2 = length;
                        length = -1;
                    } else if (kotlin.u.d.l.a(b.c.c()[length - 1].c, iVar)) {
                        length2 = length;
                    } else if (kotlin.u.d.l.a(b.c.c()[length].c, iVar)) {
                        length2 = length;
                        length++;
                    } else {
                        length2 = length;
                        length = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length == -1) {
                    int length3 = this.d.length;
                    for (int i3 = this.f6633e + 1; i3 < length3; i3++) {
                        okhttp3.internal.http2.a aVar2 = this.d[i3];
                        kotlin.u.d.l.c(aVar2);
                        if (kotlin.u.d.l.a(aVar2.f6628b, iVarX)) {
                            okhttp3.internal.http2.a aVar3 = this.d[i3];
                            kotlin.u.d.l.c(aVar3);
                            if (kotlin.u.d.l.a(aVar3.c, iVar)) {
                                length = b.c.c().length + (i3 - this.f6633e);
                                break;
                            } else if (length2 == -1) {
                                length2 = (i3 - this.f6633e) + b.c.c().length;
                            }
                        }
                    }
                }
                if (length != -1) {
                    h(length, 127, 128);
                } else if (length2 == -1) {
                    this.j.Q0(64);
                    f(iVarX);
                    f(iVar);
                    d(aVar);
                } else if (iVarX.w(okhttp3.internal.http2.a.d) && (!kotlin.u.d.l.a(okhttp3.internal.http2.a.i, iVarX))) {
                    h(length2, 15, 0);
                    f(iVar);
                } else {
                    h(length2, 63, 64);
                    f(iVar);
                    d(aVar);
                }
            }
        }

        public final void h(int i, int i2, int i3) {
            if (i < i2) {
                this.j.Q0(i | i3);
                return;
            }
            this.j.Q0(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.j.Q0(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.j.Q0(i4);
        }

        public /* synthetic */ C0402b(int i, boolean z, f2.f fVar, int i2, kotlin.u.d.g gVar) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, fVar);
        }
    }
}
