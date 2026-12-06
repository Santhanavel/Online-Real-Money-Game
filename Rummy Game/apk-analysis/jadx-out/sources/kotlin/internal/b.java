package kotlin.internal;

import kotlin.text.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: PlatformImplementations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final a a;

    /* JADX WARN: Code duplicated, block: B:31:0x0119  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        a aVar;
        Object objNewInstance;
        int iA = a();
        if (iA >= 65544) {
            try {
                Object objNewInstance2 = Class.forName("kotlin.internal.e.a").newInstance();
                l.d(objNewInstance2, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    try {
                        aVar = (a) objNewInstance2;
                    } catch (ClassCastException e2) {
                        Throwable thInitCause = new ClassCastException("Instance classloader: " + objNewInstance2.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e2);
                        l.d(thInitCause, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                        throw thInitCause;
                    }
                } catch (ClassNotFoundException unused) {
                    if (iA >= 65543) {
                        try {
                            try {
                                objNewInstance = Class.forName("kotlin.internal.d.a").newInstance();
                                l.d(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
                                try {
                                    aVar = (a) objNewInstance;
                                } catch (ClassCastException e3) {
                                    Throwable thInitCause2 = new ClassCastException("Instance classloader: " + objNewInstance.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e3);
                                    l.d(thInitCause2, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                                    throw thInitCause2;
                                }
                            } catch (ClassNotFoundException unused2) {
                                aVar = new a();
                            }
                        } catch (ClassNotFoundException unused3) {
                            Object objNewInstance3 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                            l.d(objNewInstance3, "forName(\"kotlin.internal…entations\").newInstance()");
                            try {
                                aVar = (a) objNewInstance3;
                            } catch (ClassCastException e4) {
                                Throwable thInitCause3 = new ClassCastException("Instance classloader: " + objNewInstance3.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e4);
                                l.d(thInitCause3, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                                throw thInitCause3;
                            }
                        }
                    } else {
                        aVar = new a();
                    }
                }
            } catch (ClassNotFoundException unused4) {
                Object objNewInstance4 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                l.d(objNewInstance4, "forName(\"kotlin.internal…entations\").newInstance()");
                try {
                    aVar = (a) objNewInstance4;
                } catch (ClassCastException e5) {
                    Throwable thInitCause4 = new ClassCastException("Instance classloader: " + objNewInstance4.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e5);
                    l.d(thInitCause4, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw thInitCause4;
                }
            }
        } else if (iA >= 65543) {
            objNewInstance = Class.forName("kotlin.internal.d.a").newInstance();
            l.d(objNewInstance, "forName(\"kotlin.internal…entations\").newInstance()");
            aVar = (a) objNewInstance;
        } else {
            aVar = new a();
        }
        a = aVar;
    }

    private static final int a() {
        String property = System.getProperty("java.specification.version");
        if (property == null) {
            return 65542;
        }
        int iQ = q.Q(property, '.', 0, false, 6, null);
        if (iQ < 0) {
            try {
                return Integer.parseInt(property) * 65536;
            } catch (NumberFormatException unused) {
                return 65542;
            }
        }
        int i = iQ + 1;
        int iQ2 = q.Q(property, '.', i, false, 4, null);
        if (iQ2 < 0) {
            iQ2 = property.length();
        }
        String strSubstring = property.substring(0, iQ);
        l.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String strSubstring2 = property.substring(i, iQ2);
        l.d(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        try {
            return (Integer.parseInt(strSubstring) * 65536) + Integer.parseInt(strSubstring2);
        } catch (NumberFormatException unused2) {
            return 65542;
        }
    }
}
