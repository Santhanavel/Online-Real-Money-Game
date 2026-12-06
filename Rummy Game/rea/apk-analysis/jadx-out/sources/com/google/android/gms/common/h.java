package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class h {
    private static h c;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f3560b;

    public h(Context context) {
        this.a = context.getApplicationContext();
    }

    public static h a(Context context) {
        com.google.android.gms.common.internal.r.k(context);
        synchronized (h.class) {
            if (c == null) {
                y.d(context);
                c = new h(context);
            }
        }
        return c;
    }

    static final u d(PackageInfo packageInfo, u... uVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        v vVar = new v(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < uVarArr.length; i++) {
            if (uVarArr[i].equals(vVar)) {
                return uVarArr[i];
            }
        }
        return null;
    }

    public static final boolean e(PackageInfo packageInfo, boolean z) {
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z ? d(packageInfo, x.a) : d(packageInfo, x.a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private final i0 f(String str, boolean z, boolean z2) {
        i0 i0VarC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return i0.c("null pkg");
        }
        if (str.equals(this.f3560b)) {
            return i0.b();
        }
        if (y.e()) {
            i0VarC = y.b(str, g.honorsDebugCertificates(this.a), false, false);
        } else {
            try {
                PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(str, 64);
                boolean zHonorsDebugCertificates = g.honorsDebugCertificates(this.a);
                if (packageInfo == null) {
                    i0VarC = i0.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        i0VarC = i0.c("single cert required");
                    } else {
                        v vVar = new v(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        i0 i0VarA = y.a(str2, vVar, zHonorsDebugCertificates, false);
                        i0VarC = (!i0VarA.a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !y.a(str2, vVar, false, true).a) ? i0VarA : i0.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                return i0.d(str.length() != 0 ? "no pkg ".concat(str) : new String("no pkg "), e2);
            }
        }
        if (i0VarC.a) {
            this.f3560b = str;
        }
        return i0VarC;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (e(packageInfo, false)) {
            return true;
        }
        if (e(packageInfo, true)) {
            if (g.honorsDebugCertificates(this.a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i) {
        i0 i0VarC;
        String[] packagesForUid = this.a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            i0VarC = i0.c("no pkgs");
        } else {
            i0VarC = null;
            for (String str : packagesForUid) {
                i0VarC = f(str, false, false);
                if (!i0VarC.a) {
                }
            }
            com.google.android.gms.common.internal.r.k(i0VarC);
        }
        i0VarC.e();
        return i0VarC.a;
    }
}
