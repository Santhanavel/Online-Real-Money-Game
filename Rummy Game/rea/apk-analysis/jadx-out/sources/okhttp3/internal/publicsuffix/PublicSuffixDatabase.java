package okhttp3.internal.publicsuffix;

import f2.h;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.m;
import kotlin.collections.n;
import kotlin.collections.o;
import kotlin.collections.w;
import kotlin.text.q;
import kotlin.u.d.g;
import kotlin.u.d.l;
import kotlin.y.j;
import okhttp3.k0.c;

/* JADX INFO: compiled from: PublicSuffixDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class PublicSuffixDatabase {
    private final AtomicBoolean a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CountDownLatch f6673b = new CountDownLatch(1);
    private byte[] c;
    private byte[] d;
    public static final a h = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f6672e = {(byte) 42};
    private static final List<String> f = n.d("*");
    private static final PublicSuffixDatabase g = new PublicSuffixDatabase();

    /* JADX INFO: compiled from: PublicSuffixDatabase.kt */
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(byte[] bArr, byte[][] bArr2, int i) {
            int i2;
            boolean z;
            int iB;
            int iB2;
            int length = bArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = (i3 + length) / 2;
                while (i4 > -1 && bArr[i4] != ((byte) 10)) {
                    i4--;
                }
                int i5 = i4 + 1;
                int i6 = 1;
                while (true) {
                    i2 = i5 + i6;
                    if (bArr[i2] == ((byte) 10)) {
                        break;
                    }
                    i6++;
                }
                int i7 = i2 - i5;
                int i8 = i;
                boolean z2 = false;
                int i9 = 0;
                int i10 = 0;
                while (true) {
                    if (z2) {
                        iB = 46;
                        z = false;
                    } else {
                        z = z2;
                        iB = c.b(bArr2[i8][i9], 255);
                    }
                    iB2 = iB - c.b(bArr[i5 + i10], 255);
                    if (iB2 != 0) {
                        break;
                    }
                    i10++;
                    i9++;
                    if (i10 == i7) {
                        break;
                    }
                    if (bArr2[i8].length != i9) {
                        z2 = z;
                    } else {
                        if (i8 == bArr2.length - 1) {
                            break;
                        }
                        i8++;
                        z2 = true;
                        i9 = -1;
                    }
                }
                if (iB2 >= 0) {
                    if (iB2 <= 0) {
                        int i11 = i7 - i10;
                        int length2 = bArr2[i8].length - i9;
                        int length3 = bArr2.length;
                        for (int i12 = i8 + 1; i12 < length3; i12++) {
                            length2 += bArr2[i12].length;
                        }
                        if (length2 >= i11) {
                            if (length2 <= i11) {
                                Charset charset = StandardCharsets.UTF_8;
                                l.d(charset, "UTF_8");
                                return new String(bArr, i5, i7, charset);
                            }
                        }
                    }
                    i3 = i2 + 1;
                }
                length = i5 - 1;
            }
            return null;
        }

        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.g;
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    private final List<String> b(List<String> list) {
        String str;
        String strB;
        String str2;
        List<String> listI;
        List<String> listI2;
        if (this.a.get() || !this.a.compareAndSet(false, true)) {
            try {
                this.f6673b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            e();
        }
        if (!(this.c != null)) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i = 0; i < size; i++) {
            String str3 = list.get(i);
            Charset charset = StandardCharsets.UTF_8;
            l.d(charset, "UTF_8");
            if (str3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str3.getBytes(charset);
            l.d(bytes, "(this as java.lang.String).getBytes(charset)");
            bArr[i] = bytes;
        }
        int i2 = 0;
        while (true) {
            str = null;
            if (i2 >= size) {
                strB = null;
                break;
            }
            a aVar = h;
            byte[] bArr2 = this.c;
            if (bArr2 == null) {
                l.q("publicSuffixListBytes");
                throw null;
            }
            strB = aVar.b(bArr2, bArr, i2);
            if (strB != null) {
                break;
            }
            i2++;
        }
        if (size <= 1) {
            str2 = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str2 = null;
                break;
            }
            bArr3[i3] = f6672e;
            a aVar2 = h;
            byte[] bArr4 = this.c;
            if (bArr4 == null) {
                l.q("publicSuffixListBytes");
                throw null;
            }
            String strB2 = aVar2.b(bArr4, bArr3, i3);
            if (strB2 != null) {
                str2 = strB2;
                break;
            }
            i3++;
        }
        if (str2 != null) {
            int i4 = size - 1;
            for (int i5 = 0; i5 < i4; i5++) {
                a aVar3 = h;
                byte[] bArr5 = this.d;
                if (bArr5 == null) {
                    l.q("publicSuffixExceptionListBytes");
                    throw null;
                }
                String strB3 = aVar3.b(bArr5, bArr, i5);
                if (strB3 != null) {
                    str = strB3;
                    break;
                }
            }
        }
        if (str != null) {
            return q.n0('!' + str, new char[]{'.'}, false, 0, 6, null);
        }
        if (strB == null && str2 == null) {
            return f;
        }
        if (strB == null || (listI = q.n0(strB, new char[]{'.'}, false, 0, 6, null)) == null) {
            listI = o.i();
        }
        if (str2 == null || (listI2 = q.n0(str2, new char[]{'.'}, false, 0, 6, null)) == null) {
            listI2 = o.i();
        }
        return listI.size() > listI2.size() ? listI : listI2;
    }

    private final void d() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream != null) {
            h hVarD = f2.q.d(new f2.n(f2.q.k(resourceAsStream)));
            try {
                byte[] bArrO0 = hVarD.o0(hVarD.readInt());
                byte[] bArrO1 = hVarD.o0(hVarD.readInt());
                kotlin.q qVar = kotlin.q.a;
                kotlin.io.a.a(hVarD, null);
                synchronized (this) {
                    l.c(bArrO0);
                    this.c = bArrO0;
                    l.c(bArrO1);
                    this.d = bArrO1;
                    kotlin.q qVar2 = kotlin.q.a;
                }
                this.f6673b.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.a.a(hVarD, th);
                    throw th2;
                }
            }
        }
    }

    private final void e() {
        boolean z = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e2) {
                    okhttp3.k0.j.h.c.g().k("Failed to read public suffix list", 5, e2);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final List<String> f(String str) {
        List<String> listN0 = q.n0(str, new char[]{'.'}, false, 0, 6, null);
        return l.a((String) m.N(listN0), "") ? w.C(listN0, 1) : listN0;
    }

    public final String c(String str) {
        int size;
        int size2;
        l.e(str, "domain");
        String unicode = IDN.toUnicode(str);
        l.d(unicode, "unicodeDomain");
        List<String> listF = f(unicode);
        List<String> listB = b(listF);
        if (listF.size() == listB.size() && listB.get(0).charAt(0) != '!') {
            return null;
        }
        if (listB.get(0).charAt(0) == '!') {
            size = listF.size();
            size2 = listB.size();
        } else {
            size = listF.size();
            size2 = listB.size() + 1;
        }
        return j.g(j.d(w.z(f(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }
}
