package androidx.core.a.a;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;

/* JADX INFO: compiled from: FingerprintManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class a {
    private final Context a;

    private a(Context context) {
        this.a = context;
    }

    public static a a(Context context) {
        return new a(context);
    }

    private static FingerprintManager b(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i == 23) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        if (i <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return null;
        }
        return (FingerprintManager) context.getSystemService(FingerprintManager.class);
    }

    public boolean c() {
        FingerprintManager fingerprintManagerB;
        return Build.VERSION.SDK_INT >= 23 && (fingerprintManagerB = b(this.a)) != null && fingerprintManagerB.hasEnrolledFingerprints();
    }

    public boolean d() {
        FingerprintManager fingerprintManagerB;
        return Build.VERSION.SDK_INT >= 23 && (fingerprintManagerB = b(this.a)) != null && fingerprintManagerB.isHardwareDetected();
    }
}
