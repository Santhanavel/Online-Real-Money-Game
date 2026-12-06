package d2.a.b.l;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: JsonWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static final d2.a.b.l.d<d2.a.b.f> c = new j();
    public static final d2.a.b.l.d<d2.a.b.f> d = new k();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d2.a.b.l.d<d2.a.b.c> f5595e = new l();
    public static final d2.a.b.l.d<d2.a.b.b> f = new m();
    public static final d2.a.b.l.d<Iterable<? extends Object>> g = new n();
    public static final d2.a.b.l.d<Enum<?>> h = new o();
    public static final d2.a.b.l.d<Map<String, ? extends Object>> i = new p();
    public static final d2.a.b.l.d<Object> j = new d2.a.b.l.b();
    public static final d2.a.b.l.d<Object> k = new d2.a.b.l.a();
    public static final d2.a.b.l.d<Object> l = new q();
    private ConcurrentHashMap<Class<?>, d2.a.b.l.d<?>> a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LinkedList<s> f5596b = new LinkedList<>();

    /* JADX INFO: compiled from: JsonWriter.java */
    class a implements d2.a.b.l.d<Double> {
        a(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Double d, Appendable appendable, d2.a.b.g gVar) throws IOException {
            if (d.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(d.toString());
            }
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class b implements d2.a.b.l.d<Date> {
        b(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, Appendable appendable, d2.a.b.g gVar) throws IOException {
            appendable.append('\"');
            d2.a.b.i.c(date.toString(), appendable, gVar);
            appendable.append('\"');
        }
    }

    /* JADX INFO: renamed from: d2.a.b.l.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonWriter.java */
    class C0318c implements d2.a.b.l.d<Float> {
        C0318c(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Float f, Appendable appendable, d2.a.b.g gVar) throws IOException {
            if (f.isInfinite()) {
                appendable.append("null");
            } else {
                appendable.append(f.toString());
            }
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class d implements d2.a.b.l.d<int[]> {
        d(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(int[] iArr, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.c(appendable);
            boolean z = false;
            for (int i : iArr) {
                if (z) {
                    gVar.m(appendable);
                } else {
                    z = true;
                }
                appendable.append(Integer.toString(i));
            }
            gVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class e implements d2.a.b.l.d<short[]> {
        e(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(short[] sArr, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.c(appendable);
            boolean z = false;
            for (short s : sArr) {
                if (z) {
                    gVar.m(appendable);
                } else {
                    z = true;
                }
                appendable.append(Short.toString(s));
            }
            gVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class f implements d2.a.b.l.d<long[]> {
        f(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(long[] jArr, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.c(appendable);
            boolean z = false;
            for (long j : jArr) {
                if (z) {
                    gVar.m(appendable);
                } else {
                    z = true;
                }
                appendable.append(Long.toString(j));
            }
            gVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class g implements d2.a.b.l.d<float[]> {
        g(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(float[] fArr, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.c(appendable);
            boolean z = false;
            for (float f : fArr) {
                if (z) {
                    gVar.m(appendable);
                } else {
                    z = true;
                }
                appendable.append(Float.toString(f));
            }
            gVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class h implements d2.a.b.l.d<double[]> {
        h(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(double[] dArr, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.c(appendable);
            boolean z = false;
            for (double d : dArr) {
                if (z) {
                    gVar.m(appendable);
                } else {
                    z = true;
                }
                appendable.append(Double.toString(d));
            }
            gVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class i implements d2.a.b.l.d<boolean[]> {
        i(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(boolean[] zArr, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.c(appendable);
            boolean z = false;
            for (boolean z2 : zArr) {
                if (z) {
                    gVar.m(appendable);
                } else {
                    z = true;
                }
                appendable.append(Boolean.toString(z2));
            }
            gVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class j implements d2.a.b.l.d<d2.a.b.f> {
        j() {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends d2.a.b.f> void a(E e2, Appendable appendable, d2.a.b.g gVar) throws IOException {
            e2.b(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class k implements d2.a.b.l.d<d2.a.b.f> {
        k() {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends d2.a.b.f> void a(E e2, Appendable appendable, d2.a.b.g gVar) throws IOException {
            e2.a(appendable, gVar);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class l implements d2.a.b.l.d<d2.a.b.c> {
        l() {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends d2.a.b.c> void a(E e2, Appendable appendable, d2.a.b.g gVar) throws IOException {
            appendable.append(e2.e(gVar));
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class m implements d2.a.b.l.d<d2.a.b.b> {
        m() {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends d2.a.b.b> void a(E e2, Appendable appendable, d2.a.b.g gVar) throws IOException {
            appendable.append(e2.d());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class n implements d2.a.b.l.d<Iterable<? extends Object>> {
        n() {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Iterable<? extends Object>> void a(E e2, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.c(appendable);
            boolean z = true;
            for (Object obj : e2) {
                if (z) {
                    z = false;
                    gVar.e(appendable);
                } else {
                    gVar.a(appendable);
                }
                if (obj == null) {
                    appendable.append("null");
                } else {
                    d2.a.b.i.d(obj, appendable, gVar);
                }
                gVar.b(appendable);
            }
            gVar.d(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class o implements d2.a.b.l.d<Enum<?>> {
        o() {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Enum<?>> void a(E e2, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.p(appendable, e2.name());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class p implements d2.a.b.l.d<Map<String, ? extends Object>> {
        p() {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public <E extends Map<String, ? extends Object>> void a(E e2, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.n(appendable);
            boolean z = true;
            for (Map.Entry entry : e2.entrySet()) {
                Object value = entry.getValue();
                if (value != null || !gVar.g()) {
                    if (z) {
                        gVar.l(appendable);
                        z = false;
                    } else {
                        gVar.m(appendable);
                    }
                    c.g(entry.getKey().toString(), value, appendable, gVar);
                }
            }
            gVar.o(appendable);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class q implements d2.a.b.l.d<Object> {
        q() {
        }

        @Override // d2.a.b.l.d
        public void a(Object obj, Appendable appendable, d2.a.b.g gVar) throws IOException {
            appendable.append(obj.toString());
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    class r implements d2.a.b.l.d<String> {
        r(c cVar) {
        }

        @Override // d2.a.b.l.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(String str, Appendable appendable, d2.a.b.g gVar) throws IOException {
            gVar.p(appendable, str);
        }
    }

    /* JADX INFO: compiled from: JsonWriter.java */
    static class s {
        public Class<?> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d2.a.b.l.d<?> f5597b;

        public s(Class<?> cls, d2.a.b.l.d<?> dVar) {
            this.a = cls;
            this.f5597b = dVar;
        }
    }

    public c() {
        c();
    }

    public static void g(String str, Object obj, Appendable appendable, d2.a.b.g gVar) throws IOException {
        if (str == null) {
            appendable.append("null");
        } else if (gVar.h(str)) {
            appendable.append('\"');
            d2.a.b.i.c(str, appendable, gVar);
            appendable.append('\"');
        } else {
            appendable.append(str);
        }
        gVar.k(appendable);
        if (obj instanceof String) {
            gVar.p(appendable, (String) obj);
        } else {
            d2.a.b.i.d(obj, appendable, gVar);
        }
        gVar.j(appendable);
    }

    public d2.a.b.l.d a(Class cls) {
        return this.a.get(cls);
    }

    public d2.a.b.l.d b(Class<?> cls) {
        for (s sVar : this.f5596b) {
            if (sVar.a.isAssignableFrom(cls)) {
                return sVar.f5597b;
            }
        }
        return null;
    }

    public void c() {
        d(new r(this), String.class);
        d(new a(this), Double.class);
        d(new b(this), Date.class);
        d(new C0318c(this), Float.class);
        d(l, Integer.class, Long.class, Byte.class, Short.class, BigInteger.class, BigDecimal.class);
        d(l, Boolean.class);
        d(new d(this), int[].class);
        d(new e(this), short[].class);
        d(new f(this), long[].class);
        d(new g(this), float[].class);
        d(new h(this), double[].class);
        d(new i(this), boolean[].class);
        e(d2.a.b.f.class, d);
        e(d2.a.b.e.class, c);
        e(d2.a.b.c.class, f5595e);
        e(d2.a.b.b.class, f);
        e(Map.class, i);
        e(Iterable.class, g);
        e(Enum.class, h);
        e(Number.class, l);
    }

    public <T> void d(d2.a.b.l.d<T> dVar, Class<?>... clsArr) {
        for (Class<?> cls : clsArr) {
            this.a.put(cls, dVar);
        }
    }

    public void e(Class<?> cls, d2.a.b.l.d<?> dVar) {
        f(cls, dVar);
    }

    public void f(Class<?> cls, d2.a.b.l.d<?> dVar) {
        this.f5596b.addLast(new s(cls, dVar));
    }
}
