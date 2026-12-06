package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.d1;
import com.google.android.gms.common.internal.e1;
import com.google.android.gms.common.util.k;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class y {
    static final w a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final w f3624b;
    private static volatile e1 c;
    private static final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Context f3625e;

    static {
        new q(u.m("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new r(u.m("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        a = new s(u.m("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f3624b = new t(u.m("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        d = new Object();
    }

    static i0 a(String str, u uVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, uVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, com.google.android.gms.dynamic.a] */
    static i0 b(String str, boolean z, boolean z2, boolean z3) {
        i0 i0VarD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            com.google.android.gms.common.internal.r.k(f3625e);
            try {
                g();
                try {
                    c0 c0VarW0 = c.w0(new z(str, z, false, com.google.android.gms.dynamic.b.x(f3625e), false));
                    if (c0VarW0.H()) {
                        i0VarD = i0.b();
                    } else {
                        String strG = c0VarW0.G();
                        if (strG == null) {
                            strG = "error checking package certificate";
                        }
                        i0VarD = c0VarW0.L() == 4 ? i0.d(strG, new PackageManager.NameNotFoundException()) : i0.c(strG);
                    }
                } catch (RemoteException e2) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                    i0VarD = i0.d("module call", e2);
                }
            } catch (DynamiteModule.LoadingException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                String strValueOf = String.valueOf(e3.getMessage());
                i0VarD = i0.d(strValueOf.length() != 0 ? "module init: ".concat(strValueOf) : new String("module init: "), e3);
            }
            return i0VarD;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static /* synthetic */ String c(boolean z, String str, u uVar) throws Exception {
        String str2 = true != (!z && f(str, uVar, true, false).a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = com.google.android.gms.common.util.a.b("SHA-1");
        com.google.android.gms.common.internal.r.k(messageDigestB);
        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", str2, str, k.a(messageDigestB.digest(uVar.x())), Boolean.valueOf(z), "12451000.false");
    }

    static synchronized void d(Context context) {
        if (f3625e != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f3625e = context.getApplicationContext();
        }
    }

    static boolean e() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                g();
                return c.b();
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.LoadingException e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return false;
        }
    }

    private static i0 f(final String str, final u uVar, final boolean z, boolean z2) {
        try {
            g();
            com.google.android.gms.common.internal.r.k(f3625e);
            try {
                return c.q0(new e0(str, uVar, z, z2), com.google.android.gms.dynamic.b.x(f3625e.getPackageManager())) ? i0.b() : new h0(new Callable() { // from class: com.google.android.gms.common.p
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return y.c(z, str, uVar);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return i0.d("module call", e2);
            }
        } catch (DynamiteModule.LoadingException e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            String strValueOf = String.valueOf(e3.getMessage());
            return i0.d(strValueOf.length() != 0 ? "module init: ".concat(strValueOf) : new String("module init: "), e3);
        }
    }

    private static void g() throws DynamiteModule.LoadingException {
        if (c != null) {
            return;
        }
        com.google.android.gms.common.internal.r.k(f3625e);
        synchronized (d) {
            if (c == null) {
                c = d1.k(DynamiteModule.e(f3625e, DynamiteModule.c, "com.google.android.gms.googlecertificates").d("com.google.android.gms.common.GoogleCertificatesImpl"));
            }
        }
    }
}
