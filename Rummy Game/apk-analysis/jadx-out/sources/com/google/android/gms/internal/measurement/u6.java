package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u6 {
    private static final Object g = new Object();
    private static volatile s6 h;
    private static final AtomicInteger i;
    public static final /* synthetic */ int j = 0;
    final r6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f3785b;
    private final Object c;
    private volatile int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f3786e;
    private final boolean f;

    static {
        new AtomicReference();
        new x6(m6.a, null);
        i = new AtomicInteger();
    }

    /* synthetic */ u6(r6 r6Var, String str, Object obj, boolean z, t6 t6Var) {
        if (r6Var.f3759b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.a = r6Var;
        this.f3785b = str;
        this.c = obj;
        this.f = true;
    }

    static void d() {
        i.incrementAndGet();
    }

    public static void e(final Context context) {
        if (h == null) {
            synchronized (g) {
                if (h == null) {
                    synchronized (g) {
                        s6 s6Var = h;
                        Context applicationContext = context.getApplicationContext();
                        if (applicationContext != null) {
                            context = applicationContext;
                        }
                        if (s6Var == null || s6Var.a() != context) {
                            a6.e();
                            v6.b();
                            i6.e();
                            h = new x5(context, g7.a(new c7() { // from class: com.google.android.gms.internal.measurement.l6
                                @Override // com.google.android.gms.internal.measurement.c7
                                public final Object zza() {
                                    a7 a7VarC;
                                    a7 a7VarC2;
                                    Context contextCreateDeviceProtectedStorageContext = context;
                                    int i2 = u6.j;
                                    String str = Build.TYPE;
                                    String str2 = Build.TAGS;
                                    if ((!str.equals("eng") && !str.equals("userdebug")) || (!str2.contains("dev-keys") && !str2.contains("test-keys"))) {
                                        return a7.c();
                                    }
                                    if (w5.a() && !contextCreateDeviceProtectedStorageContext.isDeviceProtectedStorage()) {
                                        contextCreateDeviceProtectedStorageContext = contextCreateDeviceProtectedStorageContext.createDeviceProtectedStorageContext();
                                    }
                                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                                    try {
                                        StrictMode.allowThreadDiskWrites();
                                        try {
                                            File file = new File(contextCreateDeviceProtectedStorageContext.getDir("phenotype_hermetic", 0), "overrides.txt");
                                            a7VarC = file.exists() ? a7.d(file) : a7.c();
                                        } catch (RuntimeException e2) {
                                            Log.e("HermeticFileOverrides", "no data dir", e2);
                                            a7VarC = a7.c();
                                        }
                                        if (a7VarC.b()) {
                                            File file2 = (File) a7VarC.a();
                                            try {
                                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
                                                try {
                                                    HashMap map = new HashMap();
                                                    HashMap map2 = new HashMap();
                                                    while (true) {
                                                        String line = bufferedReader.readLine();
                                                        if (line == null) {
                                                            break;
                                                        }
                                                        String[] strArrSplit = line.split(" ", 3);
                                                        if (strArrSplit.length != 3) {
                                                            Log.e("HermeticFileOverrides", "Invalid: " + line);
                                                        } else {
                                                            String str3 = new String(strArrSplit[0]);
                                                            String strDecode = Uri.decode(new String(strArrSplit[1]));
                                                            String strDecode2 = (String) map2.get(strArrSplit[2]);
                                                            if (strDecode2 == null) {
                                                                String str4 = new String(strArrSplit[2]);
                                                                strDecode2 = Uri.decode(str4);
                                                                if (strDecode2.length() < 1024 || strDecode2 == str4) {
                                                                    map2.put(str4, strDecode2);
                                                                }
                                                            }
                                                            if (!map.containsKey(str3)) {
                                                                map.put(str3, new HashMap());
                                                            }
                                                            ((Map) map.get(str3)).put(strDecode, strDecode2);
                                                        }
                                                    }
                                                    Log.i("HermeticFileOverrides", "Parsed " + file2.toString());
                                                    c6 c6Var = new c6(map);
                                                    bufferedReader.close();
                                                    a7VarC2 = a7.d(c6Var);
                                                } catch (Throwable th) {
                                                    try {
                                                        bufferedReader.close();
                                                    } catch (Throwable th2) {
                                                        try {
                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                        } catch (Exception unused) {
                                                        }
                                                    }
                                                    throw th;
                                                }
                                            } catch (IOException e3) {
                                                throw new RuntimeException(e3);
                                            }
                                        } else {
                                            a7VarC2 = a7.c();
                                        }
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        return a7VarC2;
                                    } catch (Throwable th3) {
                                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                                        throw th3;
                                    }
                                }
                            }));
                            i.incrementAndGet();
                        }
                    }
                }
            }
        }
    }

    abstract Object a(Object obj);

    /* JADX WARN: Code duplicated, block: B:39:0x009c  */
    public final Object b() {
        f6 f6VarA;
        String str;
        Object objD;
        if (!this.f && this.f3785b == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i2 = i.get();
        if (this.d < i2) {
            synchronized (this) {
                if (this.d < i2) {
                    s6 s6Var = h;
                    if (s6Var == null) {
                        throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                    }
                    r6 r6Var = this.a;
                    boolean z = r6Var.f;
                    if (r6Var.f3759b == null) {
                        Context contextA = s6Var.a();
                        String str2 = this.a.a;
                        f6VarA = v6.a(contextA, null);
                    } else if (j6.a(s6Var.a(), this.a.f3759b)) {
                        boolean z2 = this.a.h;
                        f6VarA = a6.a(s6Var.a().getContentResolver(), this.a.f3759b);
                    } else {
                        f6VarA = null;
                    }
                    Object objA = (f6VarA == null || (objD = f6VarA.d(c())) == null) ? null : a(objD);
                    if (objA == null) {
                        r6 r6Var2 = this.a;
                        if (r6Var2.f3760e) {
                            objA = null;
                        } else {
                            z6 z6Var = r6Var2.i;
                            i6 i6VarA = i6.a(s6Var.a());
                            r6 r6Var3 = this.a;
                            if (r6Var3.f3760e) {
                                str = null;
                            } else {
                                String str3 = r6Var3.c;
                                str = this.f3785b;
                            }
                            String strB = i6VarA.d(str);
                            if (strB != null) {
                                objA = a(strB);
                            } else {
                                objA = null;
                            }
                        }
                        if (objA == null) {
                            objA = this.c;
                        }
                    }
                    a7 a7Var = (a7) s6Var.b().zza();
                    if (a7Var.b()) {
                        c6 c6Var = (c6) a7Var.a();
                        r6 r6Var4 = this.a;
                        Uri uri = r6Var4.f3759b;
                        String str4 = r6Var4.a;
                        String strA = c6Var.a(uri, null, r6Var4.d, this.f3785b);
                        objA = strA == null ? this.c : a(strA);
                    }
                    this.f3786e = objA;
                    this.d = i2;
                }
            }
        }
        return this.f3786e;
    }

    public final String c() {
        String str = this.a.d;
        return this.f3785b;
    }
}
