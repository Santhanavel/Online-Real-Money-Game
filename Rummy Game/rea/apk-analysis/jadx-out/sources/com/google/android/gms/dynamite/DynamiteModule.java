package com.google.android.gms.dynamite;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.util.DynamiteApi;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class DynamiteModule {
    private static Boolean d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f3629e = null;
    private static boolean f = false;
    private static int g = -1;
    private static l k;
    private static m l;
    private final Context a;
    private static final ThreadLocal<i> h = new ThreadLocal<>();
    private static final ThreadLocal<Long> i = new d();
    private static final a.InterfaceC0226a j = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3628b = new f();
    public static final a c = new g();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, k kVar) {
            super(str);
        }

        /* synthetic */ LoadingException(String str, Throwable th, k kVar) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
    public interface a {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
        public interface InterfaceC0226a {
            int a(Context context, String str, boolean z) throws LoadingException;

            int b(Context context, String str);
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
        public static class b {
            public int a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f3630b = 0;
            public int c = 0;
        }

        b a(Context context, String str, InterfaceC0226a interfaceC0226a) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        r.k(context);
        this.a = context;
    }

    public static int a(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".");
            sb.append("ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (p.b(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 51 + String.valueOf(str).length());
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e2) {
            String strValueOf2 = String.valueOf(e2.getMessage());
            Log.e("DynamiteModule", strValueOf2.length() != 0 ? "Failed to load module descriptor class: ".concat(strValueOf2) : new String("Failed to load module descriptor class: "));
            return 0;
        }
    }

    public static int c(Context context, String str) {
        return f(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02bf A[Catch: all -> 0x0314, TryCatch #0 {all -> 0x0314, blocks: (B:108:0x024d, B:109:0x0258, B:110:0x0259, B:111:0x025a, B:112:0x0262, B:132:0x02bf, B:133:0x02d8, B:114:0x0264, B:116:0x0276, B:118:0x0281, B:120:0x0288, B:122:0x0297, B:130:0x02b6, B:131:0x02be, B:117:0x027b, B:134:0x02d9, B:135:0x0313, B:26:0x00be), top: B:149:0x0085, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0098 A[Catch: all -> 0x0318, TRY_LEAVE, TryCatch #4 {all -> 0x0318, blocks: (B:3:0x002a, B:7:0x008a, B:12:0x0092, B:15:0x0098, B:26:0x00be), top: B:154:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:18:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b3 A[PHI: r0 r1
  0x00b3: PHI (r0v49 com.google.android.gms.dynamite.DynamiteModule) = (r0v16 com.google.android.gms.dynamite.DynamiteModule), (r0v50 com.google.android.gms.dynamite.DynamiteModule) binds: [B:128:0x02b2, B:21:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x00b3: PHI (r1v21 android.database.Cursor) = (r1v15 android.database.Cursor), (r1v24 android.database.Cursor) binds: [B:128:0x02b2, B:21:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c6 A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TRY_ENTER, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TRY_ENTER, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0172 A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x017e A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ac A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b3 A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01bd A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01cc A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d7 A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e7 A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01fc A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TRY_LEAVE, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x020d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0213  */
    /* JADX WARN: Code duplicated, block: B:90:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0229 A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TRY_ENTER, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0232 A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x023b A[Catch: all -> 0x0247, LoadingException -> 0x0249, RemoteException -> 0x024b, TryCatch #8 {RemoteException -> 0x024b, LoadingException -> 0x0249, all -> 0x0247, blocks: (B:27:0x00c0, B:31:0x00c6, B:33:0x00cd, B:34:0x00f5, B:38:0x00fb, B:40:0x0105, B:42:0x0109, B:43:0x0114, B:50:0x0121, B:52:0x0127, B:54:0x014e, B:56:0x0156, B:57:0x015d, B:58:0x0165, B:53:0x013b, B:61:0x0168, B:62:0x0169, B:63:0x0171, B:64:0x0172, B:65:0x017a, B:68:0x017d, B:69:0x017e, B:71:0x01ac, B:73:0x01b3, B:75:0x01bd, B:81:0x01f6, B:83:0x01fc, B:93:0x0229, B:94:0x0231, B:76:0x01cc, B:77:0x01d4, B:79:0x01d7, B:80:0x01e7, B:95:0x0232, B:96:0x023a, B:97:0x023b, B:98:0x0243, B:101:0x0246), top: B:158:0x00c0 }] */
    public static DynamiteModule e(Context context, a aVar, String str) throws LoadingException {
        long j2;
        DynamiteModule dynamiteModuleH;
        Cursor cursor;
        int i2;
        Boolean bool;
        l lVarK;
        int iM;
        com.google.android.gms.dynamic.a aVarX0;
        DynamiteModule dynamiteModule;
        i iVar;
        Cursor cursor2;
        m mVar;
        i iVar2;
        Boolean boolValueOf;
        com.google.android.gms.dynamic.a aVarM;
        i iVar3 = h.get();
        i iVar4 = new i(null);
        h.set(iVar4);
        long jLongValue = i.get().longValue();
        try {
            i.set(Long.valueOf(SystemClock.elapsedRealtime()));
            a.b bVarA = aVar.a(context, str, j);
            int i3 = bVarA.a;
            int i4 = bVarA.f3630b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 68 + String.valueOf(str).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(i3);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(i4);
            Log.i("DynamiteModule", sb.toString());
            int i5 = bVarA.c;
            try {
                if (i5 != 0) {
                    if (i5 != -1) {
                        if (i5 == 1 || bVarA.f3630b != 0) {
                            if (i5 != -1) {
                                dynamiteModuleH = h(context, str);
                                if (jLongValue == 0) {
                                    i.remove();
                                } else {
                                    i.set(Long.valueOf(jLongValue));
                                }
                                cursor = iVar4.a;
                                if (cursor != null) {
                                    cursor.close();
                                }
                            } else {
                                if (i5 == 1) {
                                    StringBuilder sb2 = new StringBuilder(47);
                                    sb2.append("VersionPolicy returned invalid code:");
                                    sb2.append(i5);
                                    throw new LoadingException(sb2.toString(), null);
                                }
                                try {
                                    i2 = bVarA.f3630b;
                                    try {
                                        synchronized (DynamiteModule.class) {
                                            bool = d;
                                        }
                                        if (bool != null) {
                                            throw new LoadingException("Failed to determine which loading route to use.", null);
                                        }
                                        if (bool.booleanValue()) {
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 51);
                                            sb3.append("Selected remote version of ");
                                            sb3.append(str);
                                            sb3.append(", version >= ");
                                            sb3.append(i2);
                                            Log.i("DynamiteModule", sb3.toString());
                                            synchronized (DynamiteModule.class) {
                                                mVar = l;
                                            }
                                            if (mVar != null) {
                                                throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                            }
                                            iVar2 = h.get();
                                            if (iVar2 != null || iVar2.a == null) {
                                                throw new LoadingException("No result cursor", null);
                                            }
                                            Context applicationContext = context.getApplicationContext();
                                            Cursor cursor3 = iVar2.a;
                                            com.google.android.gms.dynamic.b.x(null);
                                            synchronized (DynamiteModule.class) {
                                                boolValueOf = Boolean.valueOf(g >= 2);
                                            }
                                            if (boolValueOf.booleanValue()) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                aVarM = mVar.x(com.google.android.gms.dynamic.b.x(applicationContext), str, i2, com.google.android.gms.dynamic.b.x(cursor3));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                aVarM = mVar.m(com.google.android.gms.dynamic.b.x(applicationContext), str, i2, com.google.android.gms.dynamic.b.x(cursor3));
                                            }
                                            Context context2 = (Context) com.google.android.gms.dynamic.b.m(aVarM);
                                            if (context2 == null) {
                                                throw new LoadingException("Failed to get module context", null);
                                            }
                                            dynamiteModule = new DynamiteModule(context2);
                                        } else {
                                            StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 51);
                                            sb4.append("Selected remote version of ");
                                            sb4.append(str);
                                            sb4.append(", version >= ");
                                            sb4.append(i2);
                                            Log.i("DynamiteModule", sb4.toString());
                                            lVarK = k(context);
                                            if (lVarK != null) {
                                                throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                            }
                                            iM = lVarK.m();
                                            if (iM >= 3) {
                                                iVar = h.get();
                                                if (iVar != null) {
                                                    throw new LoadingException("No cached result cursor holder", null);
                                                }
                                                aVarX0 = lVarK.Y0(com.google.android.gms.dynamic.b.x(context), str, i2, com.google.android.gms.dynamic.b.x(iVar.a));
                                            } else if (iM == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                aVarX0 = lVarK.c1(com.google.android.gms.dynamic.b.x(context), str, i2);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                aVarX0 = lVarK.x0(com.google.android.gms.dynamic.b.x(context), str, i2);
                                            }
                                            if (com.google.android.gms.dynamic.b.m(aVarX0) != null) {
                                                throw new LoadingException("Failed to load remote module.", null);
                                            }
                                            dynamiteModule = new DynamiteModule((Context) com.google.android.gms.dynamic.b.m(aVarX0));
                                        }
                                        if (jLongValue == 0) {
                                            i.remove();
                                        } else {
                                            i.set(Long.valueOf(jLongValue));
                                        }
                                        cursor2 = iVar4.a;
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                        h.set(iVar3);
                                        return dynamiteModule;
                                    } catch (RemoteException e2) {
                                        throw new LoadingException("Failed to load remote module.", e2, null);
                                    } catch (LoadingException e3) {
                                        throw e3;
                                    } catch (Throwable th) {
                                        com.google.android.gms.common.util.h.a(context, th);
                                        throw new LoadingException("Failed to load remote module.", th, null);
                                    }
                                } catch (LoadingException e4) {
                                    String strValueOf = String.valueOf(e4.getMessage());
                                    Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to load remote module: ".concat(strValueOf) : new String("Failed to load remote module: "));
                                    int i6 = bVarA.a;
                                    if (i6 == 0 || aVar.a(context, str, new j(i6, 0)).c != -1) {
                                        throw new LoadingException("Remote load failed. No local fallback found.", e4, null);
                                    }
                                    dynamiteModuleH = h(context, str);
                                    if (jLongValue == 0) {
                                        i.remove();
                                    } else {
                                        i.set(Long.valueOf(jLongValue));
                                    }
                                    cursor = iVar4.a;
                                    if (cursor != null) {
                                    }
                                }
                            }
                            h.set(iVar3);
                            return dynamiteModuleH;
                        }
                    } else if (bVarA.a != 0) {
                        i5 = -1;
                        if (i5 == 1) {
                        }
                        if (i5 != -1) {
                            if (i5 == 1) {
                                StringBuilder sb5 = new StringBuilder(47);
                                sb5.append("VersionPolicy returned invalid code:");
                                sb5.append(i5);
                                throw new LoadingException(sb5.toString(), null);
                            }
                            i2 = bVarA.f3630b;
                            synchronized (DynamiteModule.class) {
                                bool = d;
                                if (bool != null) {
                                    throw new LoadingException("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 51);
                                    sb6.append("Selected remote version of ");
                                    sb6.append(str);
                                    sb6.append(", version >= ");
                                    sb6.append(i2);
                                    Log.i("DynamiteModule", sb6.toString());
                                    synchronized (DynamiteModule.class) {
                                        mVar = l;
                                        if (mVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        iVar2 = h.get();
                                        if (iVar2 != null) {
                                        }
                                        throw new LoadingException("No result cursor", null);
                                    }
                                }
                                StringBuilder sb7 = new StringBuilder(String.valueOf(str).length() + 51);
                                sb7.append("Selected remote version of ");
                                sb7.append(str);
                                sb7.append(", version >= ");
                                sb7.append(i2);
                                Log.i("DynamiteModule", sb7.toString());
                                lVarK = k(context);
                                if (lVarK != null) {
                                    throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                }
                                iM = lVarK.m();
                                if (iM >= 3) {
                                    iVar = h.get();
                                    if (iVar != null) {
                                        throw new LoadingException("No cached result cursor holder", null);
                                    }
                                    aVarX0 = lVarK.Y0(com.google.android.gms.dynamic.b.x(context), str, i2, com.google.android.gms.dynamic.b.x(iVar.a));
                                } else if (iM == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    aVarX0 = lVarK.c1(com.google.android.gms.dynamic.b.x(context), str, i2);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    aVarX0 = lVarK.x0(com.google.android.gms.dynamic.b.x(context), str, i2);
                                }
                                if (com.google.android.gms.dynamic.b.m(aVarX0) != null) {
                                    throw new LoadingException("Failed to load remote module.", null);
                                }
                                dynamiteModule = new DynamiteModule((Context) com.google.android.gms.dynamic.b.m(aVarX0));
                                if (jLongValue == 0) {
                                    i.remove();
                                } else {
                                    i.set(Long.valueOf(jLongValue));
                                }
                                cursor2 = iVar4.a;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                h.set(iVar3);
                                return dynamiteModule;
                            }
                        }
                        dynamiteModuleH = h(context, str);
                        if (jLongValue == 0) {
                            i.remove();
                        } else {
                            i.set(Long.valueOf(jLongValue));
                        }
                        cursor = iVar4.a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        h.set(iVar3);
                        return dynamiteModuleH;
                    }
                }
                int i7 = bVarA.a;
                int i8 = bVarA.f3630b;
                StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 92);
                sb8.append("No acceptable module ");
                sb8.append(str);
                sb8.append(" found. Local version is ");
                sb8.append(i7);
                sb8.append(" and remote version is ");
                sb8.append(i8);
                sb8.append(".");
                throw new LoadingException(sb8.toString(), null);
            } catch (Throwable th2) {
                th = th2;
                j2 = 0;
                if (jLongValue == j2) {
                    i.remove();
                } else {
                    i.set(Long.valueOf(jLongValue));
                }
                Cursor cursor4 = iVar4.a;
                if (cursor4 != null) {
                    cursor4.close();
                }
                h.set(iVar3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j2 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x0168 A[Catch: all -> 0x01c9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x01c9, blocks: (B:3:0x0002, B:56:0x00d5, B:59:0x00dc, B:68:0x0102, B:90:0x015a, B:94:0x0168, B:119:0x01c2, B:120:0x01c5, B:114:0x01ba, B:62:0x00e2, B:64:0x00f4, B:66:0x00fe, B:65:0x00f9, B:123:0x01c8, B:4:0x0003, B:7:0x0008, B:8:0x0024, B:54:0x00d2, B:36:0x008e, B:39:0x0091, B:47:0x00aa, B:55:0x00d4, B:53:0x00b0), top: B:132:0x0002, inners: #0, #1 }] */
    public static int f(Context context, String str, boolean z) {
        Throwable th;
        RemoteException e2;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = d;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader != null) {
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else {
                                    try {
                                        i(classLoader);
                                    } catch (LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                }
                            } else if (f || Boolean.TRUE.equals(null)) {
                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                bool = Boolean.FALSE;
                            } else {
                                try {
                                    int iG = g(context, str, z);
                                    String str2 = f3629e;
                                    if (str2 != null && !str2.isEmpty()) {
                                        ClassLoader classLoaderA = b.a();
                                        if (classLoaderA == null) {
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                String str3 = f3629e;
                                                r.k(str3);
                                                classLoaderA = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                            } else {
                                                String str4 = f3629e;
                                                r.k(str4);
                                                classLoaderA = new c(str4, ClassLoader.getSystemClassLoader());
                                            }
                                        }
                                        i(classLoaderA);
                                        declaredField.set(null, classLoaderA);
                                        d = Boolean.TRUE;
                                        return iG;
                                    }
                                    return iG;
                                } catch (LoadingException unused2) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                }
                            }
                            d = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e3) {
                        String string = e3.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                boolean zBooleanValue = bool.booleanValue();
                int iX = 0;
                if (zBooleanValue) {
                    try {
                        return g(context, str, z);
                    } catch (LoadingException e4) {
                        String strValueOf = String.valueOf(e4.getMessage());
                        Log.w("DynamiteModule", strValueOf.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf) : new String("Failed to retrieve remote module version: "));
                        return 0;
                    }
                }
                l lVarK = k(context);
                try {
                    if (lVarK != null) {
                        try {
                            int iM = lVarK.m();
                            if (iM >= 3) {
                                i iVar = h.get();
                                if (iVar == null || (cursor = iVar.a) == null) {
                                    Cursor cursor3 = (Cursor) com.google.android.gms.dynamic.b.m(lVarK.f1(com.google.android.gms.dynamic.b.x(context), str, z, i.get().longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i2 = cursor3.getInt(0);
                                                cursor2 = (i2 <= 0 || !j(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iX = i2;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e5) {
                                            e2 = e5;
                                            cursor2 = cursor3;
                                            String strValueOf2 = String.valueOf(e2.getMessage());
                                            Log.w("DynamiteModule", strValueOf2.length() != 0 ? "Failed to retrieve remote module version: ".concat(strValueOf2) : new String("Failed to retrieve remote module version: "));
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iX = cursor.getInt(0);
                                }
                            } else if (iM == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iX = lVarK.J(com.google.android.gms.dynamic.b.x(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iX = lVarK.x(com.google.android.gms.dynamic.b.x(context), str, z);
                            }
                        } catch (RemoteException e6) {
                            e2 = e6;
                        }
                    }
                    return iX;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            com.google.android.gms.common.util.h.a(context, th4);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    private static int g(Context context, String str, boolean z) throws Throwable {
        Throwable th;
        Exception e2;
        ?? r0 = 0;
        ?? r1 = 0;
        ?? r2 = 0;
        ?? r3 = 0;
        try {
            try {
                boolean z2 = true;
                Cursor cursorQuery = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(i.get().longValue())).build(), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            boolean z3 = false;
                            int i2 = cursorQuery.getInt(0);
                            if (i2 > 0) {
                                synchronized (DynamiteModule.class) {
                                    f3629e = cursorQuery.getString(2);
                                    int columnIndex = cursorQuery.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        g = cursorQuery.getInt(columnIndex);
                                    }
                                    int columnIndex2 = cursorQuery.getColumnIndex("disableStandaloneDynamiteLoader");
                                    if (columnIndex2 >= 0) {
                                        if (cursorQuery.getInt(columnIndex2) == 0) {
                                            z2 = false;
                                        }
                                        f = z2;
                                        z3 = z2;
                                    }
                                }
                                if (j(cursorQuery)) {
                                    cursorQuery = null;
                                }
                            }
                            if (z3) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", r2 == true ? 1 : 0);
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return i2;
                        }
                    } catch (Exception e3) {
                        e2 = e3;
                        if (e2 instanceof LoadingException) {
                            throw e2;
                        }
                        throw new LoadingException("V2 version check failed", e2, r1 == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", r3 == true ? 1 : 0);
            } catch (Throwable th2) {
                th = th2;
                r0 = context;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            e2 = e4;
        } catch (Throwable th3) {
            th = th3;
            if (r0 != 0) {
                r0.close();
            }
            throw th;
        }
    }

    private static DynamiteModule h(Context context, String str) {
        String strValueOf = String.valueOf(str);
        Log.i("DynamiteModule", strValueOf.length() != 0 ? "Selected local version of ".concat(strValueOf) : new String("Selected local version of "));
        return new DynamiteModule(context.getApplicationContext());
    }

    private static void i(ClassLoader classLoader) throws LoadingException {
        m mVar;
        k kVar = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                mVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                mVar = iInterfaceQueryLocalInterface instanceof m ? (m) iInterfaceQueryLocalInterface : new m(iBinder);
            }
            l = mVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            throw new LoadingException("Failed to instantiate dynamite loader", e2, kVar);
        }
    }

    private static boolean j(Cursor cursor) {
        i iVar = h.get();
        if (iVar == null || iVar.a != null) {
            return false;
        }
        iVar.a = cursor;
        return true;
    }

    private static l k(Context context) {
        l lVar;
        synchronized (DynamiteModule.class) {
            l lVar2 = k;
            if (lVar2 != null) {
                return lVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    lVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    lVar = iInterfaceQueryLocalInterface instanceof l ? (l) iInterfaceQueryLocalInterface : new l(iBinder);
                }
                if (lVar != null) {
                    k = lVar;
                    return lVar;
                }
            } catch (Exception e2) {
                String strValueOf = String.valueOf(e2.getMessage());
                Log.e("DynamiteModule", strValueOf.length() != 0 ? "Failed to load IDynamiteLoader from GmsCore: ".concat(strValueOf) : new String("Failed to load IDynamiteLoader from GmsCore: "));
            }
            return null;
        }
    }

    public Context b() {
        return this.a;
    }

    public IBinder d(String str) throws LoadingException {
        try {
            return (IBinder) this.a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e2) {
            String strValueOf = String.valueOf(str);
            throw new LoadingException(strValueOf.length() != 0 ? "Failed to instantiate module class: ".concat(strValueOf) : new String("Failed to instantiate module class: "), e2, null);
        }
    }
}
