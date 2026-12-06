package d2.a.a;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: DynamicClassLoader.java */
/* JADX INFO: loaded from: classes4.dex */
class i extends ClassLoader {
    private static final String a = d.class.getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?>[] f5589b;

    static {
        Class<?> cls = Integer.TYPE;
        f5589b = new Class[]{String.class, byte[].class, cls, cls};
    }

    i(ClassLoader classLoader) {
        super(classLoader);
    }

    Class<?> a(String str, byte[] bArr) throws ClassFormatError {
        try {
            Method declaredMethod = ClassLoader.class.getDeclaredMethod("defineClass", f5589b);
            declaredMethod.setAccessible(true);
            return (Class) declaredMethod.invoke(getParent(), str, bArr, 0, Integer.valueOf(bArr.length));
        } catch (Exception unused) {
            return defineClass(str, bArr, 0, bArr.length);
        }
    }

    @Override // java.lang.ClassLoader
    protected synchronized Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        if (str.equals(a)) {
            return d.class;
        }
        return super.loadClass(str, z);
    }
}
