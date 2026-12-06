package okhttp3.k0;

import com.xiaomi.mipush.sdk.Constants;
import f2.a0;
import f2.g;
import f2.h;
import f2.i;
import f2.t;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.collections.j;
import kotlin.collections.o;
import kotlin.collections.p;
import kotlin.text.d;
import kotlin.text.f;
import kotlin.text.q;
import kotlin.u.d.l;
import okhttp3.c0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.u;
import okhttp3.w;
import okhttp3.x;

/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final byte[] a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f6677b = w.f6766b.h(new String[0]);
    public static final g0 c = g0.a.d(g0.a, a, null, 1, null);
    private static final t d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeZone f6678e;
    private static final f f;
    public static final boolean g;
    public static final String h;

    /* JADX INFO: compiled from: Util.kt */
    static final class a implements u.b {
        final /* synthetic */ u a;

        a(u uVar) {
            this.a = uVar;
        }

        @Override // okhttp3.u.b
        public final u a(okhttp3.f fVar) {
            l.e(fVar, "it");
            return this.a;
        }
    }

    /* JADX INFO: compiled from: Util.kt */
    static final class b implements ThreadFactory {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6679b;

        b(String str, boolean z) {
            this.a = str;
            this.f6679b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.a);
            thread.setDaemon(this.f6679b);
            return thread;
        }
    }

    static {
        e0.a.h(e0.a, a, null, 0, 0, 7, null);
        d = t.d.d(i.f5612e.b("efbbbf"), i.f5612e.b("feff"), i.f5612e.b("fffe"), i.f5612e.b("0000ffff"), i.f5612e.b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        l.c(timeZone);
        f6678e = timeZone;
        f = new f("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        g = c0.class.desiredAssertionStatus();
        String name = c0.class.getName();
        l.d(name, "OkHttpClient::class.java.name");
        h = q.g0(q.f0(name, "okhttp3."), "Client");
    }

    public static final int A(String str, int i) {
        l.e(str, "$this$indexOfNonWhitespace");
        int length = str.length();
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i;
            }
            i++;
        }
        return str.length();
    }

    public static final String[] B(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        l.e(strArr, "$this$intersect");
        l.e(strArr2, "other");
        l.e(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final boolean C(okhttp3.k0.i.b bVar, File file) throws IOException {
        l.e(bVar, "$this$isCivilized");
        l.e(file, "file");
        a0 a0VarB = bVar.b(file);
        try {
            try {
                bVar.f(file);
                kotlin.io.a.a(a0VarB, null);
                return true;
            } catch (IOException unused) {
                kotlin.q qVar = kotlin.q.a;
                kotlin.io.a.a(a0VarB, null);
                bVar.f(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.a.a(a0VarB, th);
                throw th2;
            }
        }
    }

    public static final boolean D(Socket socket, h hVar) {
        l.e(socket, "$this$isHealthy");
        l.e(hVar, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !hVar.I();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final int E(char c2) {
        if ('0' <= c2 && '9' >= c2) {
            return c2 - '0';
        }
        char c3 = 'a';
        if ('a' > c2 || 'f' < c2) {
            c3 = 'A';
            if ('A' > c2 || 'F' < c2) {
                return -1;
            }
        }
        return (c2 - c3) + 10;
    }

    public static final Charset F(h hVar, Charset charset) throws IOException {
        l.e(hVar, "$this$readBomAsCharset");
        l.e(charset, "default");
        int iI0 = hVar.I0(d);
        if (iI0 == -1) {
            return charset;
        }
        if (iI0 == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            l.d(charset2, "UTF_8");
            return charset2;
        }
        if (iI0 == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            l.d(charset3, "UTF_16BE");
            return charset3;
        }
        if (iI0 == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            l.d(charset4, "UTF_16LE");
            return charset4;
        }
        if (iI0 == 3) {
            return d.a.a();
        }
        if (iI0 == 4) {
            return d.a.b();
        }
        throw new AssertionError();
    }

    public static final int G(h hVar) throws IOException {
        l.e(hVar, "$this$readMedium");
        return b(hVar.readByte(), 255) | (b(hVar.readByte(), 255) << 16) | (b(hVar.readByte(), 255) << 8);
    }

    public static final int H(f2.f fVar, byte b2) throws EOFException {
        l.e(fVar, "$this$skipAll");
        int i = 0;
        while (!fVar.I() && fVar.p(0L) == b2) {
            i++;
            fVar.readByte();
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005b A[PHI: r12
  0x005b: PHI (r12v6 boolean) = (r12v5 boolean), (r12v10 boolean) binds: [B:23:0x007e, B:13:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:568)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:594)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    public static final boolean I(f2.c0 c0Var, int i, TimeUnit timeUnit) throws IOException {
        boolean z;
        l.e(c0Var, "$this$skipAll");
        l.e(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jC = c0Var.j().e() ? c0Var.j().c() - jNanoTime : Long.MAX_VALUE;
        c0Var.j().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            f2.f fVar = new f2.f();
            while (c0Var.u0(fVar, 8192L) != -1) {
                fVar.a();
            }
            z = true;
            if (jC == Long.MAX_VALUE) {
                c0Var.j().a();
            } else {
                c0Var.j().d(jNanoTime + jC);
            }
        } catch (InterruptedIOException unused) {
            z = false;
            if (jC != Long.MAX_VALUE) {
                c0Var.j().d(jNanoTime + jC);
            }
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                c0Var.j().a();
            } else {
                c0Var.j().d(jNanoTime + jC);
            }
            throw th;
        }
        return z;
    }

    public static final ThreadFactory J(String str, boolean z) {
        l.e(str, "name");
        return new b(str, z);
    }

    public static final List<okhttp3.internal.http2.a> K(w wVar) {
        l.e(wVar, "$this$toHeaderList");
        kotlin.x.f fVarI = kotlin.x.i.i(0, wVar.size());
        ArrayList arrayList = new ArrayList(p.r(fVarI, 10));
        Iterator<Integer> it = fVarI.iterator();
        while (it.hasNext()) {
            int iA = ((kotlin.collections.c0) it).a();
            arrayList.add(new okhttp3.internal.http2.a(wVar.b(iA), wVar.h(iA)));
        }
        return arrayList;
    }

    public static final w L(List<okhttp3.internal.http2.a> list) {
        l.e(list, "$this$toHeaders");
        w.a aVar = new w.a();
        for (okhttp3.internal.http2.a aVar2 : list) {
            aVar.c(aVar2.a().z(), aVar2.b().z());
        }
        return aVar.d();
    }

    public static final String M(int i) {
        String hexString = Integer.toHexString(i);
        l.d(hexString, "Integer.toHexString(this)");
        return hexString;
    }

    public static final String N(long j) {
        String hexString = Long.toHexString(j);
        l.d(hexString, "java.lang.Long.toHexString(this)");
        return hexString;
    }

    public static final String O(x xVar, boolean z) {
        String strH;
        l.e(xVar, "$this$toHostHeader");
        if (q.G(xVar.h(), Constants.COLON_SEPARATOR, false, 2, null)) {
            strH = '[' + xVar.h() + ']';
        } else {
            strH = xVar.h();
        }
        if (!z && xVar.m() == x.k.c(xVar.q())) {
            return strH;
        }
        return strH + ':' + xVar.m();
    }

    public static /* synthetic */ String P(x xVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return O(xVar, z);
    }

    public static final <T> List<T> Q(List<? extends T> list) {
        l.e(list, "$this$toImmutableList");
        List<T> listUnmodifiableList = Collections.unmodifiableList(kotlin.collections.w.c0(list));
        l.d(listUnmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    public static final <K, V> Map<K, V> R(Map<K, ? extends V> map) {
        l.e(map, "$this$toImmutableMap");
        if (map.isEmpty()) {
            return kotlin.collections.g0.d();
        }
        Map<K, V> mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        l.d(mapUnmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return mapUnmodifiableMap;
    }

    public static final long S(String str, long j) {
        l.e(str, "$this$toLongOrDefault");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public static final int T(String str, int i) {
        if (str != null) {
            try {
                long j = Long.parseLong(str);
                if (j > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
                if (j < 0) {
                    return 0;
                }
                return (int) j;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    public static final String U(String str, int i, int i2) {
        l.e(str, "$this$trimSubstring");
        int iW = w(str, i, i2);
        String strSubstring = str.substring(iW, y(str, iW, i2));
        l.d(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String V(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return U(str, i, i2);
    }

    public static final Throwable W(Exception exc, List<? extends Exception> list) {
        l.e(exc, "$this$withSuppressed");
        l.e(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator<? extends Exception> it = list.iterator();
        while (it.hasNext()) {
            kotlin.b.a(exc, it.next());
        }
        return exc;
    }

    public static final void X(g gVar, int i) throws IOException {
        l.e(gVar, "$this$writeMedium");
        gVar.K((i >>> 16) & 255);
        gVar.K((i >>> 8) & 255);
        gVar.K(i & 255);
    }

    public static final <E> void a(List<E> list, E e2) {
        l.e(list, "$this$addIfAbsent");
        if (list.contains(e2)) {
            return;
        }
        list.add(e2);
    }

    public static final int b(byte b2, int i) {
        return b2 & i;
    }

    public static final int c(short s, int i) {
        return s & i;
    }

    public static final long d(int i, long j) {
        return ((long) i) & j;
    }

    public static final u.b e(u uVar) {
        l.e(uVar, "$this$asFactory");
        return new a(uVar);
    }

    public static final boolean f(String str) {
        l.e(str, "$this$canParseAsIpAddress");
        return f.a(str);
    }

    public static final boolean g(x xVar, x xVar2) {
        l.e(xVar, "$this$canReuseConnectionFor");
        l.e(xVar2, "other");
        return l.a(xVar.h(), xVar2.h()) && xVar.m() == xVar2.m() && l.a(xVar.q(), xVar2.q());
    }

    public static final int h(String str, long j, TimeUnit timeUnit) {
        l.e(str, "name");
        boolean z = true;
        if (!(j >= 0)) {
            throw new IllegalStateException((str + " < 0").toString());
        }
        if (!(timeUnit != null)) {
            throw new IllegalStateException("unit == null".toString());
        }
        long millis = timeUnit.toMillis(j);
        if (!(millis <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException((str + " too large.").toString());
        }
        if (millis == 0 && j > 0) {
            z = false;
        }
        if (z) {
            return (int) millis;
        }
        throw new IllegalArgumentException((str + " too small.").toString());
    }

    public static final void i(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void j(Closeable closeable) {
        l.e(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final void k(Socket socket) {
        l.e(socket, "$this$closeQuietly");
        try {
            socket.close();
        } catch (AssertionError e2) {
            throw e2;
        } catch (RuntimeException e3) {
            if (!l.a(e3.getMessage(), "bio == null")) {
                throw e3;
            }
        } catch (Exception unused) {
        }
    }

    public static final String[] l(String[] strArr, String str) {
        l.e(strArr, "$this$concat");
        l.e(str, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        l.d(objArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[j.r(strArr2)] = str;
        if (strArr2 != null) {
            return strArr2;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
    }

    public static final int m(String str, char c2, int i, int i2) {
        l.e(str, "$this$delimiterOffset");
        while (i < i2) {
            if (str.charAt(i) == c2) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final int n(String str, String str2, int i, int i2) {
        l.e(str, "$this$delimiterOffset");
        l.e(str2, "delimiters");
        while (i < i2) {
            if (q.F(str2, str.charAt(i), false, 2, null)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int o(String str, char c2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return m(str, c2, i, i2);
    }

    public static final boolean p(f2.c0 c0Var, int i, TimeUnit timeUnit) {
        l.e(c0Var, "$this$discard");
        l.e(timeUnit, "timeUnit");
        try {
            return I(c0Var, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String q(String str, Object... objArr) {
        l.e(str, "format");
        l.e(objArr, "args");
        kotlin.u.d.a0 a0Var = kotlin.u.d.a0.a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        l.d(str2, "java.lang.String.format(locale, format, *args)");
        return str2;
    }

    public static final boolean r(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        l.e(strArr, "$this$hasIntersection");
        l.e(comparator, "comparator");
        if (!(strArr.length == 0) && strArr2 != null) {
            if (!(strArr2.length == 0)) {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (comparator.compare(str, str2) == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long s(f0 f0Var) {
        l.e(f0Var, "$this$headersContentLength");
        String strA = f0Var.x().a("Content-Length");
        if (strA != null) {
            return S(strA, -1L);
        }
        return -1L;
    }

    @SafeVarargs
    public static final <T> List<T> t(T... tArr) {
        l.e(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(o.k(Arrays.copyOf(objArr, objArr.length)));
        l.d(listUnmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int u(String[] strArr, String str, Comparator<String> comparator) {
        l.e(strArr, "$this$indexOf");
        l.e(str, "value");
        l.e(comparator, "comparator");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int v(String str) {
        l.e(str, "$this$indexOfControlOrNonAscii");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (l.g(cCharAt, 31) <= 0 || l.g(cCharAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int w(String str, int i, int i2) {
        l.e(str, "$this$indexOfFirstNonAsciiWhitespace");
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static /* synthetic */ int x(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return w(str, i, i2);
    }

    public static final int y(String str, int i, int i2) {
        l.e(str, "$this$indexOfLastNonAsciiWhitespace");
        int i3 = i2 - 1;
        if (i3 >= i) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    public static /* synthetic */ int z(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return y(str, i, i2);
    }
}
