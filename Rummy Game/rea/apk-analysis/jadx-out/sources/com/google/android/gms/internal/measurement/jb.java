package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class jb {
    private static final Unsafe a = l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class f3718b = k7.a();
    private static final boolean c = A(Long.TYPE);
    private static final ib d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f3719e;
    private static final boolean f;
    static final long g;
    static final boolean h;

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    static {
        boolean z;
        boolean z2;
        ib ibVar;
        boolean zA = A(Integer.TYPE);
        Unsafe unsafe = a;
        ib gbVar = null;
        if (unsafe != null) {
            if (c) {
                gbVar = new hb(unsafe);
            } else if (zA) {
                gbVar = new gb(unsafe);
            }
        }
        d = gbVar;
        if (gbVar == null) {
            z = false;
        } else {
            try {
                Class<?> cls = gbVar.a.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                if (b() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                m(th);
            }
        }
        f3719e = z;
        ib ibVar2 = d;
        if (ibVar2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls2 = ibVar2.a.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("arrayBaseOffset", Class.class);
                cls2.getMethod("arrayIndexScale", Class.class);
                cls2.getMethod("getInt", Object.class, Long.TYPE);
                cls2.getMethod("putInt", Object.class, Long.TYPE, Integer.TYPE);
                cls2.getMethod("getLong", Object.class, Long.TYPE);
                cls2.getMethod("putLong", Object.class, Long.TYPE, Long.TYPE);
                cls2.getMethod("getObject", Object.class, Long.TYPE);
                cls2.getMethod("putObject", Object.class, Long.TYPE, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                m(th2);
                z2 = false;
            }
        }
        f = z2;
        g = E(byte[].class);
        E(boolean[].class);
        a(boolean[].class);
        E(int[].class);
        a(int[].class);
        E(long[].class);
        a(long[].class);
        E(float[].class);
        a(float[].class);
        E(double[].class);
        a(double[].class);
        E(Object[].class);
        a(Object[].class);
        Field fieldB = b();
        if (fieldB != null && (ibVar = d) != null) {
            ibVar.l(fieldB);
        }
        h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private jb() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean A(Class cls) {
        int i = k7.a;
        try {
            Class cls2 = f3718b;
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

    static boolean B(Object obj, long j) {
        return d.g(obj, j);
    }

    static boolean C() {
        return f;
    }

    static boolean D() {
        return f3719e;
    }

    private static int E(Class cls) {
        if (f) {
            return d.h(cls);
        }
        return -1;
    }

    private static int a(Class cls) {
        if (f) {
            return d.i(cls);
        }
        return -1;
    }

    private static Field b() {
        int i = k7.a;
        Field fieldC = c(Buffer.class, "effectiveDirectAddress");
        if (fieldC != null) {
            return fieldC;
        }
        Field fieldC2 = c(Buffer.class, "address");
        if (fieldC2 == null || fieldC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldC2;
    }

    private static Field c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int iJ = d.j(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        d.n(obj, j2, ((b2 & 255) << i) | (iJ & (~(255 << i))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(Object obj, long j, byte b2) {
        long j2 = (-4) & j;
        int iJ = d.j(obj, j2);
        int i = (((int) j) & 3) << 3;
        d.n(obj, j2, ((b2 & 255) << i) | (iJ & (~(255 << i))));
    }

    static double f(Object obj, long j) {
        return d.a(obj, j);
    }

    static float g(Object obj, long j) {
        return d.b(obj, j);
    }

    static int h(Object obj, long j) {
        return d.j(obj, j);
    }

    static long i(Object obj, long j) {
        return d.k(obj, j);
    }

    static Object j(Class cls) {
        try {
            return a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static Object k(Object obj, long j) {
        return d.m(obj, j);
    }

    static Unsafe l() {
        try {
            return (Unsafe) AccessController.doPrivileged(new fb());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void m(Throwable th) {
        Logger.getLogger(jb.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void r(Object obj, long j, boolean z) {
        d.c(obj, j, z);
    }

    static void s(byte[] bArr, long j, byte b2) {
        d.d(bArr, g + j, b2);
    }

    static void t(Object obj, long j, double d3) {
        d.e(obj, j, d3);
    }

    static void u(Object obj, long j, float f3) {
        d.f(obj, j, f3);
    }

    static void v(Object obj, long j, int i) {
        d.n(obj, j, i);
    }

    static void w(Object obj, long j, long j2) {
        d.o(obj, j, j2);
    }

    static void x(Object obj, long j, Object obj2) {
        d.p(obj, j, obj2);
    }

    static /* bridge */ /* synthetic */ boolean y(Object obj, long j) {
        return ((byte) ((d.j(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean z(Object obj, long j) {
        return ((byte) ((d.j(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }
}
