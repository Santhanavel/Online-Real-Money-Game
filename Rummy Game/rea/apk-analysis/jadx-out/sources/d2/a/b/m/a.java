package d2.a.b.m;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ArraysMapper.java */
/* JADX INFO: loaded from: classes4.dex */
public class a<T> extends d2.a.b.m.f<T> {
    public static d2.a.b.m.f<int[]> c = new h(null);
    public static d2.a.b.m.f<Integer[]> d = new i(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static d2.a.b.m.f<byte[]> f5598e = new j(null);
    public static d2.a.b.m.f<Byte[]> f = new k(null);
    public static d2.a.b.m.f<char[]> g = new l(null);
    public static d2.a.b.m.f<Character[]> h = new m(null);
    public static d2.a.b.m.f<long[]> i = new n(null);
    public static d2.a.b.m.f<Long[]> j = new C0319a(null);
    public static d2.a.b.m.f<float[]> k = new b(null);
    public static d2.a.b.m.f<Float[]> l = new c(null);
    public static d2.a.b.m.f<double[]> m = new d(null);
    public static d2.a.b.m.f<Double[]> n = new e(null);
    public static d2.a.b.m.f<boolean[]> o = new f(null);
    public static d2.a.b.m.f<Boolean[]> p = new g(null);

    /* JADX INFO: renamed from: d2.a.b.m.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ArraysMapper.java */
    class C0319a extends a<Long[]> {
        C0319a(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Long[] b(Object obj) {
            List list = (List) obj;
            Long[] lArr = new Long[list.size()];
            int i = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Float) {
                        lArr[i] = (Long) obj2;
                    } else {
                        lArr[i] = Long.valueOf(((Number) obj2).longValue());
                    }
                    i++;
                }
            }
            return lArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class b extends a<float[]> {
        b(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public float[] b(Object obj) {
            List list = (List) obj;
            float[] fArr = new float[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                fArr[i] = ((Number) it.next()).floatValue();
                i++;
            }
            return fArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class c extends a<Float[]> {
        c(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Float[] b(Object obj) {
            List list = (List) obj;
            Float[] fArr = new Float[list.size()];
            int i = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Float) {
                        fArr[i] = (Float) obj2;
                    } else {
                        fArr[i] = Float.valueOf(((Number) obj2).floatValue());
                    }
                    i++;
                }
            }
            return fArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class d extends a<double[]> {
        d(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public double[] b(Object obj) {
            List list = (List) obj;
            double[] dArr = new double[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                dArr[i] = ((Number) it.next()).doubleValue();
                i++;
            }
            return dArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class e extends a<Double[]> {
        e(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Double[] b(Object obj) {
            List list = (List) obj;
            Double[] dArr = new Double[list.size()];
            int i = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Double) {
                        dArr[i] = (Double) obj2;
                    } else {
                        dArr[i] = Double.valueOf(((Number) obj2).doubleValue());
                    }
                    i++;
                }
            }
            return dArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class f extends a<boolean[]> {
        f(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public boolean[] b(Object obj) {
            List list = (List) obj;
            boolean[] zArr = new boolean[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                zArr[i] = ((Boolean) it.next()).booleanValue();
                i++;
            }
            return zArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class g extends a<Boolean[]> {
        g(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean[] b(Object obj) {
            List list = (List) obj;
            Boolean[] boolArr = new Boolean[list.size()];
            int i = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Boolean) {
                        boolArr[i] = Boolean.valueOf(((Boolean) obj2).booleanValue());
                    } else {
                        if (!(obj2 instanceof Number)) {
                            throw new RuntimeException("can not convert " + obj2 + " toBoolean");
                        }
                        boolArr[i] = Boolean.valueOf(((Number) obj2).intValue() != 0);
                    }
                    i++;
                }
            }
            return boolArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class h extends a<int[]> {
        h(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public int[] b(Object obj) {
            List list = (List) obj;
            int[] iArr = new int[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                iArr[i] = ((Number) it.next()).intValue();
                i++;
            }
            return iArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class i extends a<Integer[]> {
        i(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Integer[] b(Object obj) {
            List list = (List) obj;
            Integer[] numArr = new Integer[list.size()];
            int i = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Integer) {
                        numArr[i] = (Integer) obj2;
                    } else {
                        numArr[i] = Integer.valueOf(((Number) obj2).intValue());
                    }
                    i++;
                }
            }
            return numArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class j extends a<byte[]> {
        j(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public byte[] b(Object obj) {
            List list = (List) obj;
            byte[] bArr = new byte[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                bArr[i] = ((Number) it.next()).byteValue();
                i++;
            }
            return bArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class k extends a<Byte[]> {
        k(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Byte[] b(Object obj) {
            List list = (List) obj;
            Byte[] bArr = new Byte[list.size()];
            int i = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    if (obj2 instanceof Byte) {
                        bArr[i] = (Byte) obj2;
                    } else {
                        bArr[i] = Byte.valueOf(((Number) obj2).byteValue());
                    }
                    i++;
                }
            }
            return bArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class l extends a<char[]> {
        l(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public char[] b(Object obj) {
            List list = (List) obj;
            char[] cArr = new char[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                cArr[i] = it.next().toString().charAt(0);
                i++;
            }
            return cArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class m extends a<Character[]> {
        m(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Character[] b(Object obj) {
            List list = (List) obj;
            Character[] chArr = new Character[list.size()];
            int i = 0;
            for (Object obj2 : list) {
                if (obj2 != null) {
                    chArr[i] = Character.valueOf(obj2.toString().charAt(0));
                    i++;
                }
            }
            return chArr;
        }
    }

    /* JADX INFO: compiled from: ArraysMapper.java */
    class n extends a<long[]> {
        n(d2.a.b.m.e eVar) {
            super(eVar);
        }

        @Override // d2.a.b.m.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public long[] b(Object obj) {
            List list = (List) obj;
            long[] jArr = new long[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                jArr[i] = ((Number) it.next()).intValue();
                i++;
            }
            return jArr;
        }
    }

    public a(d2.a.b.m.e eVar) {
        super(eVar);
    }

    @Override // d2.a.b.m.f
    public void a(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }

    @Override // d2.a.b.m.f
    public Object c() {
        return new ArrayList();
    }
}
