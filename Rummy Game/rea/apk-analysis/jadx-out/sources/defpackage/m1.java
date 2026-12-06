package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class m1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ boolean f6541b = !m1.class.desiredAssertionStatus();
    private static final String a = m1.class.getName();

    public static String a(Signature signature, ce ceVar) throws NoSuchAlgorithmException, IOException, CertificateException {
        return k1.d(c(ceVar, n1.b(signature.toByteArray()).getEncoded()));
    }

    public static List<String> b(String str, ce ceVar, Context context) {
        ArrayList arrayList = new ArrayList();
        Signature[] signatureArrD = d(str, context);
        if (signatureArrD == null) {
            q1.a(a, " appSignature is null. pkg=" + str);
            return arrayList;
        }
        q1.i(a, "num sigs = " + signatureArrD.length);
        for (Signature signature : signatureArrD) {
            String strA = null;
            try {
                strA = a(signature, ceVar);
                arrayList.add(strA.toLowerCase(Locale.US));
            } catch (Exception e2) {
                q1.e(a, "Encountered error while finding signatures for " + str, e2);
            }
            q1.b(a, "Fingerprint checking", "fingerprint = " + strA);
        }
        return arrayList;
    }

    private static byte[] c(ce ceVar, byte[] bArr) throws NoSuchAlgorithmException {
        if (f6541b || bArr != null) {
            return MessageDigest.getInstance(ceVar.a()).digest(bArr);
        }
        throw new AssertionError();
    }

    private static Signature[] d(String str, Context context) {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                packageInfo = packageManager.getPackageInfo(str, 64);
            } catch (PackageManager.NameNotFoundException unused) {
                q1.a(a, "packageName not found for package " + str);
                packageInfo = null;
            }
            if (packageInfo != null) {
                return packageInfo.signatures;
            }
        }
        q1.a(a, "Can't find app signatures as pkgMgr is null ");
        return null;
    }
}
