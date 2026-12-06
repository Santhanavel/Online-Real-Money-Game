package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: classes2.dex */
final class m1 {
    private static final Unsafe a = D();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f4955b = com.google.protobuf.d.b();
    private static final boolean c = o(Long.TYPE);
    private static final boolean d = o(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f4956e = B();
    private static final boolean f = U();
    private static final boolean g = T();
    static final long h = l(byte[].class);
    static final boolean i;

    /* JADX INFO: compiled from: UnsafeUtil.java */
    static class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.m1.e
        public boolean c(Object obj, long j) {
            return m1.i ? m1.s(obj, j) : m1.t(obj, j);
        }

        @Override // com.google.protobuf.m1.e
        public byte d(Object obj, long j) {
            return m1.i ? m1.v(obj, j) : m1.w(obj, j);
        }

        @Override // com.google.protobuf.m1.e
        public double e(Object obj, long j) {
            return Double.longBitsToDouble(h(obj, j));
        }

        @Override // com.google.protobuf.m1.e
        public float f(Object obj, long j) {
            return Float.intBitsToFloat(g(obj, j));
        }

        @Override // com.google.protobuf.m1.e
        public void k(Object obj, long j, boolean z) {
            if (m1.i) {
                m1.J(obj, j, z);
            } else {
                m1.K(obj, j, z);
            }
        }

        @Override // com.google.protobuf.m1.e
        public void l(Object obj, long j, byte b2) {
            if (m1.i) {
                m1.M(obj, j, b2);
            } else {
                m1.N(obj, j, b2);
            }
        }

        @Override // com.google.protobuf.m1.e
        public void m(Object obj, long j, double d) {
            p(obj, j, Double.doubleToLongBits(d));
        }

        @Override // com.google.protobuf.m1.e
        public void n(Object obj, long j, float f) {
            o(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.protobuf.m1.e
        public boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.m1.e
        public boolean c(Object obj, long j) {
            return m1.i ? m1.s(obj, j) : m1.t(obj, j);
        }

        @Override // com.google.protobuf.m1.e
        public byte d(Object obj, long j) {
            return m1.i ? m1.v(obj, j) : m1.w(obj, j);
        }

        @Override // com.google.protobuf.m1.e
        public double e(Object obj, long j) {
            return Double.longBitsToDouble(h(obj, j));
        }

        @Override // com.google.protobuf.m1.e
        public float f(Object obj, long j) {
            return Float.intBitsToFloat(g(obj, j));
        }

        @Override // com.google.protobuf.m1.e
        public void k(Object obj, long j, boolean z) {
            if (m1.i) {
                m1.J(obj, j, z);
            } else {
                m1.K(obj, j, z);
            }
        }

        @Override // com.google.protobuf.m1.e
        public void l(Object obj, long j, byte b2) {
            if (m1.i) {
                m1.M(obj, j, b2);
            } else {
                m1.N(obj, j, b2);
            }
        }

        @Override // com.google.protobuf.m1.e
        public void m(Object obj, long j, double d) {
            p(obj, j, Double.doubleToLongBits(d));
        }

        @Override // com.google.protobuf.m1.e
        public void n(Object obj, long j, float f) {
            o(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.google.protobuf.m1.e
        public boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.m1.e
        public boolean c(Object obj, long j) {
            return this.a.getBoolean(obj, j);
        }

        @Override // com.google.protobuf.m1.e
        public byte d(Object obj, long j) {
            return this.a.getByte(obj, j);
        }

        @Override // com.google.protobuf.m1.e
        public double e(Object obj, long j) {
            return this.a.getDouble(obj, j);
        }

        @Override // com.google.protobuf.m1.e
        public float f(Object obj, long j) {
            return this.a.getFloat(obj, j);
        }

        @Override // com.google.protobuf.m1.e
        public void k(Object obj, long j, boolean z) {
            this.a.putBoolean(obj, j, z);
        }

        @Override // com.google.protobuf.m1.e
        public void l(Object obj, long j, byte b2) {
            this.a.putByte(obj, j, b2);
        }

        @Override // com.google.protobuf.m1.e
        public void m(Object obj, long j, double d) {
            this.a.putDouble(obj, j, d);
        }

        @Override // com.google.protobuf.m1.e
        public void n(Object obj, long j, float f) {
            this.a.putFloat(obj, j, f);
        }

        @Override // com.google.protobuf.m1.e
        public boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.a.getClass();
                cls.getMethod("getByte", Object.class, Long.TYPE);
                cls.getMethod("putByte", Object.class, Long.TYPE, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, Long.TYPE);
                cls.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, Long.TYPE);
                cls.getMethod("putFloat", Object.class, Long.TYPE, Float.TYPE);
                cls.getMethod("getDouble", Object.class, Long.TYPE);
                cls.getMethod("putDouble", Object.class, Long.TYPE, Double.TYPE);
                return true;
            } catch (Throwable th) {
                m1.G(th);
                return false;
            }
        }

        @Override // com.google.protobuf.m1.e
        public boolean s() {
            if (!super.s()) {
                return false;
            }
            try {
                Class<?> cls = this.a.getClass();
                cls.getMethod("getByte", Long.TYPE);
                cls.getMethod("putByte", Long.TYPE, Byte.TYPE);
                cls.getMethod("getInt", Long.TYPE);
                cls.getMethod("putInt", Long.TYPE, Integer.TYPE);
                cls.getMethod("getLong", Long.TYPE);
                cls.getMethod("putLong", Long.TYPE, Long.TYPE);
                cls.getMethod("copyMemory", Long.TYPE, Long.TYPE, Long.TYPE);
                cls.getMethod("copyMemory", Object.class, Long.TYPE, Object.class, Long.TYPE, Long.TYPE);
                return true;
            } catch (Throwable th) {
                m1.G(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static abstract class e {
        Unsafe a;

        e(Unsafe unsafe) {
            this.a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.a.arrayIndexScale(cls);
        }

        public abstract boolean c(Object obj, long j);

        public abstract byte d(Object obj, long j);

        public abstract double e(Object obj, long j);

        public abstract float f(Object obj, long j);

        public final int g(Object obj, long j) {
            return this.a.getInt(obj, j);
        }

        public final long h(Object obj, long j) {
            return this.a.getLong(obj, j);
        }

        public final Object i(Object obj, long j) {
            return this.a.getObject(obj, j);
        }

        public final long j(Field field) {
            return this.a.objectFieldOffset(field);
        }

        public abstract void k(Object obj, long j, boolean z);

        public abstract void l(Object obj, long j, byte b2);

        public abstract void m(Object obj, long j, double d);

        public abstract void n(Object obj, long j, float f);

        public final void o(Object obj, long j, int i) {
            this.a.putInt(obj, j, i);
        }

        public final void p(Object obj, long j, long j2) {
            this.a.putLong(obj, j, j2);
        }

        public final void q(Object obj, long j, Object obj2) {
            this.a.putObject(obj, j, obj2);
        }

        public boolean r() {
            Unsafe unsafe = this.a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                cls.getMethod("getInt", Object.class, Long.TYPE);
                cls.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                cls.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
                cls.getMethod("getObject", Object.class, Long.TYPE);
                cls.getMethod("putObject", Object.class, Long.TYPE, Object.class);
                return true;
            } catch (Throwable th) {
                m1.G(th);
                return false;
            }
        }

        public boolean s() {
            Unsafe unsafe = this.a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return m1.n() != null;
            } catch (Throwable th) {
                m1.G(th);
                return false;
            }
        }
    }

    static {
        l(boolean[].class);
        m(boolean[].class);
        l(int[].class);
        m(int[].class);
        l(long[].class);
        m(long[].class);
        l(float[].class);
        m(float[].class);
        l(double[].class);
        m(double[].class);
        l(Object[].class);
        m(Object[].class);
        q(n());
        i = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private m1() {
    }

    static long A(Object obj, long j) {
        return f4956e.h(obj, j);
    }

    private static e B() {
        if (a == null) {
            return null;
        }
        if (!com.google.protobuf.d.c()) {
            return new d(a);
        }
        if (c) {
            return new c(a);
        }
        if (d) {
            return new b(a);
        }
        return null;
    }

    static Object C(Object obj, long j) {
        return f4956e.i(obj, j);
    }

    static Unsafe D() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean E() {
        return g;
    }

    static boolean F() {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void G(Throwable th) {
        Logger.getLogger(m1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    static long H(Field field) {
        return f4956e.j(field);
    }

    static void I(Object obj, long j, boolean z) {
        f4956e.k(obj, j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void J(Object obj, long j, boolean z) {
        M(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void K(Object obj, long j, boolean z) {
        N(obj, j, z ? (byte) 1 : (byte) 0);
    }

    static void L(byte[] bArr, long j, byte b2) {
        f4956e.l(bArr, h + j, b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void M(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int iZ = z(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        Q(obj, j2, ((255 & b2) << i2) | (iZ & (~(255 << i2))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void N(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int i2 = (((int) j) & 3) << 3;
        Q(obj, j2, ((255 & b2) << i2) | (z(obj, j2) & (~(255 << i2))));
    }

    static void O(Object obj, long j, double d3) {
        f4956e.m(obj, j, d3);
    }

    static void P(Object obj, long j, float f3) {
        f4956e.n(obj, j, f3);
    }

    static void Q(Object obj, long j, int i2) {
        f4956e.o(obj, j, i2);
    }

    static void R(Object obj, long j, long j2) {
        f4956e.p(obj, j, j2);
    }

    static void S(Object obj, long j, Object obj2) {
        f4956e.q(obj, j, obj2);
    }

    private static boolean T() {
        e eVar = f4956e;
        if (eVar == null) {
            return false;
        }
        return eVar.r();
    }

    private static boolean U() {
        e eVar = f4956e;
        if (eVar == null) {
            return false;
        }
        return eVar.s();
    }

    static <T> T k(Class<T> cls) {
        try {
            return (T) a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static int l(Class<?> cls) {
        if (g) {
            return f4956e.a(cls);
        }
        return -1;
    }

    private static int m(Class<?> cls) {
        if (g) {
            return f4956e.b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field n() {
        Field fieldP;
        if (com.google.protobuf.d.c() && (fieldP = p(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldP;
        }
        Field fieldP2 = p(Buffer.class, "address");
        if (fieldP2 == null || fieldP2.getType() != Long.TYPE) {
            return null;
        }
        return fieldP2;
    }

    static boolean o(Class<?> cls) {
        if (!com.google.protobuf.d.c()) {
            return false;
        }
        try {
            Class<?> cls2 = f4955b;
            cls2.getMethod("peekLong", cls, Boolean.TYPE);
            cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
            cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
            cls2.getMethod("peekInt", cls, Boolean.TYPE);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Field p(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static long q(Field field) {
        e eVar;
        if (field == null || (eVar = f4956e) == null) {
            return -1L;
        }
        return eVar.j(field);
    }

    static boolean r(Object obj, long j) {
        return f4956e.c(obj, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean s(Object obj, long j) {
        return v(obj, j) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(Object obj, long j) {
        return w(obj, j) != 0;
    }

    static byte u(byte[] bArr, long j) {
        return f4956e.d(bArr, h + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte v(Object obj, long j) {
        return (byte) ((z(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte w(Object obj, long j) {
        return (byte) ((z(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    static double x(Object obj, long j) {
        return f4956e.e(obj, j);
    }

    static float y(Object obj, long j) {
        return f4956e.f(obj, j);
    }

    static int z(Object obj, long j) {
        return f4956e.g(obj, j);
    }
}
