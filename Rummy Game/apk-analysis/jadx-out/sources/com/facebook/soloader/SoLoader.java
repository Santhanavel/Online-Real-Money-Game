package com.facebook.soloader;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes2.dex */
public class SoLoader {
    static final boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static j f3217b;
    private static m[] f;
    private static com.facebook.soloader.b g;
    private static int l;
    private static boolean m;
    private static final ReentrantReadWriteLock c = new ReentrantReadWriteLock();
    private static k[] d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile int f3218e = 0;
    private static final HashSet<String> h = new HashSet<>();
    private static final Map<String, Object> i = new HashMap();
    private static final Set<String> j = Collections.newSetFromMap(new ConcurrentHashMap());
    private static l k = null;

    @d
    @TargetApi(14)
    private static class Api14Utils {
        private Api14Utils() {
        }

        public static String a() {
            ClassLoader classLoader = SoLoader.class.getClassLoader();
            if (classLoader == null || (classLoader instanceof BaseDexClassLoader)) {
                try {
                    return (String) BaseDexClassLoader.class.getMethod("getLdLibraryPath", new Class[0]).invoke((BaseDexClassLoader) classLoader, new Object[0]);
                } catch (Exception e2) {
                    throw new RuntimeException("Cannot call getLdLibraryPath", e2);
                }
            }
            throw new IllegalStateException("ClassLoader " + classLoader.getClass().getName() + " should be of type BaseDexClassLoader");
        }
    }

    static class a implements j {
        final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3219b;
        final /* synthetic */ String c;
        final /* synthetic */ Runtime d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Method f3220e;

        a(boolean z, String str, String str2, Runtime runtime, Method method) {
            this.a = z;
            this.f3219b = str;
            this.c = str2;
            this.d = runtime;
            this.f3220e = method;
        }

        private String b(String str) {
            try {
                File file = new File(str);
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            String str2 = String.format("%32x", new BigInteger(1, messageDigest.digest()));
                            fileInputStream.close();
                            return str2;
                        }
                        messageDigest.update(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            } catch (IOException e2) {
                return e2.toString();
            } catch (SecurityException e3) {
                return e3.toString();
            } catch (NoSuchAlgorithmException e4) {
                return e4.toString();
            }
        }

        /* JADX WARN: Code duplicated, block: B:45:0x009e  */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
        
            if (r1 == null) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
        
            android.util.Log.e("SoLoader", "Error when loading lib: " + r1 + " lib hash: " + b(r9) + " search path is " + r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:?, code lost:
        
            return;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:45:0x009e, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v2 */
        @Override // com.facebook.soloader.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(java.lang.String r9, int r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 205
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.a.a(java.lang.String, int):void");
        }
    }

    public static final class b extends UnsatisfiedLinkError {
        b(Throwable th, String str) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(SysUtil.h()) + " error: " + str);
            initCause(th);
        }
    }

    static {
        boolean z = false;
        try {
            if (Build.VERSION.SDK_INT >= 18) {
                z = true;
            }
        } catch (NoClassDefFoundError | UnsatisfiedLinkError unused) {
        }
        a = z;
    }

    private static void a() {
        if (!i()) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
    }

    private static boolean b(Context context, int i2) {
        return ((i2 & 32) != 0 || context == null || (context.getApplicationInfo().flags & 129) == 0) ? false : true;
    }

    private static void c(String str, int i2, StrictMode.ThreadPolicy threadPolicy) throws UnsatisfiedLinkError {
        boolean z;
        c.readLock().lock();
        try {
            if (d == null) {
                Log.e("SoLoader", "Could not load: " + str + " because no SO source exists");
                throw new UnsatisfiedLinkError("couldn't find DSO to load: " + str);
            }
            c.readLock().unlock();
            int i3 = 0;
            if (threadPolicy == null) {
                threadPolicy = StrictMode.allowThreadDiskReads();
                z = true;
            } else {
                z = false;
            }
            if (a) {
                Api18TraceUtils.a("SoLoader.loadLibrary[", str, "]");
            }
            try {
                c.readLock().lock();
                int iA = 0;
                int i4 = 0;
                while (iA == 0) {
                    try {
                        if (i4 >= d.length) {
                            break;
                        }
                        iA = d[i4].a(str, i2, threadPolicy);
                        if (iA != 3 || f == null) {
                            i4++;
                        } else {
                            Log.d("SoLoader", "Trying backup SoSource for " + str);
                            for (m mVar : f) {
                                mVar.o(str);
                                int iA2 = mVar.a(str, i2, threadPolicy);
                                if (iA2 == 1) {
                                    iA = iA2;
                                    break;
                                }
                            }
                        }
                        th = th;
                        if (a) {
                            Api18TraceUtils.b();
                        }
                        if (z) {
                            StrictMode.setThreadPolicy(threadPolicy);
                        }
                        if (i3 == 0 || i3 == 3) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("couldn't find DSO to load: ");
                            sb.append(str);
                            String message = th.getMessage();
                            if (message == null) {
                                message = th.toString();
                            }
                            sb.append(" caused by: ");
                            sb.append(message);
                            th.printStackTrace();
                            sb.append(" result: ");
                            sb.append(i3);
                            String string = sb.toString();
                            Log.e("SoLoader", string);
                            UnsatisfiedLinkError unsatisfiedLinkError = new UnsatisfiedLinkError(string);
                            unsatisfiedLinkError.initCause(th);
                            throw unsatisfiedLinkError;
                        }
                        return;
                    } catch (Throwable th) {
                        i3 = iA;
                        c.readLock().unlock();
                        throw th;
                    }
                }
                try {
                    c.readLock().unlock();
                    if (a) {
                        Api18TraceUtils.b();
                    }
                    if (z) {
                        StrictMode.setThreadPolicy(threadPolicy);
                    }
                    if (iA == 0 || iA == 3) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("couldn't find DSO to load: ");
                        sb2.append(str);
                        c.readLock().lock();
                        while (i3 < d.length) {
                            sb2.append("\n\tSoSource ");
                            sb2.append(i3);
                            sb2.append(": ");
                            sb2.append(d[i3].toString());
                            i3++;
                        }
                        com.facebook.soloader.b bVar = g;
                        if (bVar != null) {
                            File fileE = com.facebook.soloader.b.e(bVar.f());
                            sb2.append("\n\tNative lib dir: ");
                            sb2.append(fileE.getAbsolutePath());
                            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                        }
                        c.readLock().unlock();
                        sb2.append(" result: ");
                        sb2.append(iA);
                        String string2 = sb2.toString();
                        Log.e("SoLoader", string2);
                        throw new UnsatisfiedLinkError(string2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i3 = iA;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            c.readLock().unlock();
            throw th4;
        }
    }

    private static Method d() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23 && i2 <= 27) {
            try {
                Method declaredMethod = Runtime.class.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (NoSuchMethodException | SecurityException e2) {
                Log.w("SoLoader", "Cannot get nativeLoad method", e2);
            }
        }
        return null;
    }

    public static void e(Context context, int i2, j jVar) throws IOException {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        try {
            m = b(context, i2);
            g(jVar);
            h(context, i2, jVar);
            com.facebook.soloader.n.a.b(new i());
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
        }
    }

    public static void f(Context context, boolean z) {
        try {
            init(context, z ? 1 : 0);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    private static synchronized void g(j jVar) {
        try {
            if (jVar != null) {
                f3217b = jVar;
                return;
            }
            Runtime runtime = Runtime.getRuntime();
            Method methodD = d();
            boolean z = methodD != null;
            String strA = z ? Api14Utils.a() : null;
            f3217b = new a(z, strA, o(strA), runtime, methodD);
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void h(Context context, int i2, j jVar) throws IOException {
        int i3;
        c.writeLock().lock();
        try {
            if (d == null) {
                Log.d("SoLoader", "init start");
                l = i2;
                ArrayList arrayList = new ArrayList();
                String str = System.getenv("LD_LIBRARY_PATH");
                if (str == null) {
                    str = SysUtil.i() ? "/vendor/lib64:/system/lib64" : "/vendor/lib:/system/lib";
                }
                for (String str2 : str.split(Constants.COLON_SEPARATOR)) {
                    Log.d("SoLoader", "adding system library source: " + str2);
                    arrayList.add(new c(new File(str2), 2));
                }
                if (context != null) {
                    if ((i2 & 1) != 0) {
                        f = null;
                        Log.d("SoLoader", "adding exo package source: lib-main");
                        arrayList.add(0, new e(context, "lib-main"));
                    } else {
                        if (m) {
                            i3 = 0;
                        } else {
                            g = new com.facebook.soloader.b(context, Build.VERSION.SDK_INT <= 17 ? 1 : 0);
                            Log.d("SoLoader", "adding application source: " + g.toString());
                            arrayList.add(0, g);
                            i3 = 1;
                        }
                        if ((l & 8) != 0) {
                            f = null;
                        } else {
                            File file = new File(context.getApplicationInfo().sourceDir);
                            ArrayList arrayList2 = new ArrayList();
                            com.facebook.soloader.a aVar = new com.facebook.soloader.a(context, file, "lib-main", i3);
                            arrayList2.add(aVar);
                            Log.d("SoLoader", "adding backup source from : " + aVar.toString());
                            if (Build.VERSION.SDK_INT >= 21 && context.getApplicationInfo().splitSourceDirs != null) {
                                Log.d("SoLoader", "adding backup sources from split apks");
                                String[] strArr = context.getApplicationInfo().splitSourceDirs;
                                int length = strArr.length;
                                int i4 = 0;
                                int i5 = 0;
                                while (i4 < length) {
                                    File file2 = new File(strArr[i4]);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("lib-");
                                    sb.append(i5);
                                    com.facebook.soloader.a aVar2 = new com.facebook.soloader.a(context, file2, sb.toString(), i3);
                                    Log.d("SoLoader", "adding backup source: " + aVar2.toString());
                                    arrayList2.add(aVar2);
                                    i4++;
                                    i5++;
                                }
                            }
                            f = (m[]) arrayList2.toArray(new m[arrayList2.size()]);
                            arrayList.addAll(0, arrayList2);
                        }
                    }
                }
                k[] kVarArr = (k[]) arrayList.toArray(new k[arrayList.size()]);
                int iP = p();
                int length2 = kVarArr.length;
                while (true) {
                    int i6 = length2 - 1;
                    if (length2 <= 0) {
                        break;
                    }
                    Log.d("SoLoader", "Preparing SO source: " + kVarArr[i6]);
                    kVarArr[i6].b(iP);
                    length2 = i6;
                }
                d = kVarArr;
                f3218e++;
                Log.d("SoLoader", "init finish: " + d.length + " SO sources prepared");
            }
        } finally {
            Log.d("SoLoader", "init exiting");
            c.writeLock().unlock();
        }
    }

    public static boolean i() {
        c.readLock().lock();
        try {
            return d != null;
        } finally {
            c.readLock().unlock();
        }
    }

    public static void init(Context context, int i2) throws IOException {
        e(context, i2, null);
    }

    public static boolean j(String str) {
        return k(str, 0);
    }

    public static boolean k(String str, int i2) throws UnsatisfiedLinkError {
        l lVar;
        boolean z;
        c.readLock().lock();
        try {
            if (d == null) {
                if (!"http://www.android.com/".equals(System.getProperty("java.vendor.url"))) {
                    synchronized (SoLoader.class) {
                        z = !h.contains(str);
                        if (z) {
                            if (k != null) {
                                k.a(str);
                            } else {
                                System.loadLibrary(str);
                            }
                        }
                    }
                    c.readLock().unlock();
                    return z;
                }
                a();
            }
            c.readLock().unlock();
            if (!m || (lVar = k) == null) {
                String strB = h.b(str);
                return m(System.mapLibraryName(strB != null ? strB : str), str, strB, i2, null);
            }
            lVar.a(str);
            return true;
        } catch (Throwable th) {
            c.readLock().unlock();
            throw th;
        }
    }

    static void l(String str, int i2, StrictMode.ThreadPolicy threadPolicy) {
        n(str, null, null, i2, threadPolicy);
    }

    private static boolean m(String str, String str2, String str3, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        boolean zN = false;
        do {
            try {
                zN = n(str, str2, str3, i2, threadPolicy);
                z = false;
            } catch (UnsatisfiedLinkError e2) {
                int i3 = f3218e;
                c.writeLock().lock();
                try {
                    try {
                        z = true;
                        if (g == null || !g.d()) {
                            z = false;
                        } else {
                            Log.w("SoLoader", "sApplicationSoSource updated during load: " + str + ", attempting load again.");
                            f3218e = f3218e + 1;
                        }
                        c.writeLock().unlock();
                        if (f3218e == i3) {
                            throw e2;
                        }
                    } catch (IOException e3) {
                        throw new RuntimeException(e3);
                    }
                } catch (Throwable th) {
                    c.writeLock().unlock();
                    throw th;
                }
            }
        } while (z);
        return zN;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c1 A[Catch: all -> 0x0142, PHI: r1
  0x00c1: PHI (r1v7 boolean) = (r1v4 boolean), (r1v5 boolean), (r1v5 boolean) binds: [B:22:0x0047, B:33:0x0062, B:38:0x009a] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {, blocks: (B:23:0x0049, B:28:0x0055, B:34:0x0064, B:35:0x007d, B:41:0x009d, B:43:0x009f, B:45:0x00a5, B:47:0x00ad, B:48:0x00bc, B:49:0x00bd, B:52:0x00c0, B:53:0x00c1, B:55:0x00c5, B:57:0x00cb, B:62:0x00d8, B:64:0x00dc, B:73:0x012d, B:75:0x0131, B:76:0x0134, B:77:0x0135, B:65:0x00e3, B:71:0x0109, B:72:0x012c, B:36:0x007e, B:37:0x0099, B:24:0x004a, B:27:0x0054, B:32:0x0061), top: B:90:0x0049, outer: #2, inners: #3, #5, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5 A[Catch: all -> 0x0142, TryCatch #1 {, blocks: (B:23:0x0049, B:28:0x0055, B:34:0x0064, B:35:0x007d, B:41:0x009d, B:43:0x009f, B:45:0x00a5, B:47:0x00ad, B:48:0x00bc, B:49:0x00bd, B:52:0x00c0, B:53:0x00c1, B:55:0x00c5, B:57:0x00cb, B:62:0x00d8, B:64:0x00dc, B:73:0x012d, B:75:0x0131, B:76:0x0134, B:77:0x0135, B:65:0x00e3, B:71:0x0109, B:72:0x012c, B:36:0x007e, B:37:0x0099, B:24:0x004a, B:27:0x0054, B:32:0x0061), top: B:90:0x0049, outer: #2, inners: #3, #5, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb A[Catch: all -> 0x0142, TryCatch #1 {, blocks: (B:23:0x0049, B:28:0x0055, B:34:0x0064, B:35:0x007d, B:41:0x009d, B:43:0x009f, B:45:0x00a5, B:47:0x00ad, B:48:0x00bc, B:49:0x00bd, B:52:0x00c0, B:53:0x00c1, B:55:0x00c5, B:57:0x00cb, B:62:0x00d8, B:64:0x00dc, B:73:0x012d, B:75:0x0131, B:76:0x0134, B:77:0x0135, B:65:0x00e3, B:71:0x0109, B:72:0x012c, B:36:0x007e, B:37:0x0099, B:24:0x004a, B:27:0x0054, B:32:0x0061), top: B:90:0x0049, outer: #2, inners: #3, #5, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x00dc A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #1 {, blocks: (B:23:0x0049, B:28:0x0055, B:34:0x0064, B:35:0x007d, B:41:0x009d, B:43:0x009f, B:45:0x00a5, B:47:0x00ad, B:48:0x00bc, B:49:0x00bd, B:52:0x00c0, B:53:0x00c1, B:55:0x00c5, B:57:0x00cb, B:62:0x00d8, B:64:0x00dc, B:73:0x012d, B:75:0x0131, B:76:0x0134, B:77:0x0135, B:65:0x00e3, B:71:0x0109, B:72:0x012c, B:36:0x007e, B:37:0x0099, B:24:0x004a, B:27:0x0054, B:32:0x0061), top: B:90:0x0049, outer: #2, inners: #3, #5, #6, #7 }] */
    private static boolean n(String str, String str2, String str3, int i2, StrictMode.ThreadPolicy threadPolicy) {
        boolean z;
        Object obj;
        boolean z2 = false;
        if (!TextUtils.isEmpty(str2) && j.contains(str2)) {
            return false;
        }
        synchronized (SoLoader.class) {
            if (!h.contains(str)) {
                z = false;
            } else {
                if (str3 == null) {
                    return false;
                }
                z = true;
            }
            if (i.containsKey(str)) {
                obj = i.get(str);
            } else {
                obj = new Object();
                i.put(str, obj);
            }
            c.readLock().lock();
            try {
                synchronized (obj) {
                    if (z) {
                        if ((i2 & 16) == 0) {
                            if (!TextUtils.isEmpty(str2)) {
                                z2 = true;
                            }
                            if (str3 != null) {
                                if (a) {
                                    Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                }
                                Log.d("SoLoader", "About to merge: " + str2 + " / " + str);
                                h.a(str2);
                                throw null;
                            }
                        }
                        c.readLock().unlock();
                        return !z;
                    }
                    synchronized (SoLoader.class) {
                        if (h.contains(str)) {
                            if (str3 == null) {
                                c.readLock().unlock();
                                return false;
                            }
                            z = true;
                        }
                        if (z) {
                            if ((i2 & 16) == 0) {
                                if (!TextUtils.isEmpty(str2)) {
                                    z2 = true;
                                }
                                if (str3 != null) {
                                    if (a) {
                                        Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                    }
                                    Log.d("SoLoader", "About to merge: " + str2 + " / " + str);
                                    h.a(str2);
                                    throw null;
                                }
                            }
                            c.readLock().unlock();
                            return !z;
                        }
                        try {
                            Log.d("SoLoader", "About to load: " + str);
                            c(str, i2, threadPolicy);
                            synchronized (SoLoader.class) {
                                Log.d("SoLoader", "Loaded: " + str);
                                h.add(str);
                            }
                            if ((i2 & 16) == 0) {
                                if (!TextUtils.isEmpty(str2) && j.contains(str2)) {
                                    z2 = true;
                                }
                                if (str3 != null && !z2) {
                                    if (a) {
                                        Api18TraceUtils.a("MergedSoMapping.invokeJniOnload[", str2, "]");
                                    }
                                    try {
                                        try {
                                            Log.d("SoLoader", "About to merge: " + str2 + " / " + str);
                                            h.a(str2);
                                            throw null;
                                        } catch (UnsatisfiedLinkError e2) {
                                            throw new RuntimeException("Failed to call JNI_OnLoad from '" + str2 + "', which has been merged into '" + str + "'.  See comment for details.", e2);
                                        }
                                    } catch (Throwable th) {
                                        if (a) {
                                            Api18TraceUtils.b();
                                        }
                                        throw th;
                                    }
                                }
                            }
                            c.readLock().unlock();
                            return !z;
                        } catch (UnsatisfiedLinkError e3) {
                            String message = e3.getMessage();
                            if (message == null || !message.contains("unexpected e_machine:")) {
                                throw e3;
                            }
                            throw new b(e3, message.substring(message.lastIndexOf("unexpected e_machine:")));
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                c.readLock().unlock();
                throw th2;
            }
        }
    }

    public static String o(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!str2.contains("!")) {
                arrayList.add(str2);
            }
        }
        return TextUtils.join(Constants.COLON_SEPARATOR, arrayList);
    }

    private static int p() {
        c.writeLock().lock();
        try {
            return (l & 2) != 0 ? 1 : 0;
        } finally {
            c.writeLock().unlock();
        }
    }

    public static File q(String str) throws UnsatisfiedLinkError {
        a();
        try {
            return r(System.mapLibraryName(str));
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    static File r(String str) throws IOException {
        c.readLock().lock();
        try {
            for (k kVar : d) {
                File fileC = kVar.c(str);
                if (fileC != null) {
                    return fileC;
                }
            }
            throw new FileNotFoundException(str);
        } finally {
            c.readLock().unlock();
        }
    }
}
