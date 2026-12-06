package live.hms.video.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.view.Display;
import android.view.WindowManager;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: compiled from: HMSUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final l a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6535b;
    private static final String c;

    static {
        l lVar = new l();
        a = lVar;
        f6535b = lVar.f();
        c = a.g();
    }

    private l() {
    }

    private final String g() {
        try {
            String strEncode = URLEncoder.encode(f6535b, "UTF-8");
            kotlin.u.d.l.d(strEncode, "{\n            URLEncoder.encode(agent, \"UTF-8\")\n        }");
            return strEncode;
        } catch (UnsupportedEncodingException unused) {
            return kotlin.text.p.x(f6535b, " ", "_", false, 4, null);
        }
    }

    public final String a() {
        return f6535b;
    }

    public final String b() {
        return c;
    }

    @SuppressLint({"HardwareIds"})
    public final String c(Context context) {
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        return Settings.Secure.getString(context.getContentResolver(), "android_id").toString();
    }

    public final int d(Context context) {
        Display defaultDisplay;
        kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
        Object systemService = context.getSystemService("window");
        Integer numValueOf = null;
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            numValueOf = Integer.valueOf(defaultDisplay.getRotation());
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return 90;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return 180;
        }
        return (numValueOf != null && numValueOf.intValue() == 3) ? 270 : 0;
    }

    public final String e(live.hms.video.b.a aVar) {
        kotlin.u.d.l.e(aVar, "event");
        return String.valueOf(Math.abs((aVar.d() + aVar.b()).hashCode()));
    }

    public final String f() {
        String str = Build.MODEL;
        kotlin.u.d.l.d(str, "MODEL");
        String str2 = "hmsClient/2.4.1 Android/" + Build.VERSION.SDK_INT + " (" + kotlin.text.p.x(str, " ", "_", false, 4, null) + ')';
        HMSLogger.a("HMSUtils", kotlin.u.d.l.l("getUserAgent: ", str2));
        return str2;
    }

    public final boolean h(int i, int i2) {
        return (i == i2 || Math.abs(i - i2) == 180) ? false : true;
    }
}
