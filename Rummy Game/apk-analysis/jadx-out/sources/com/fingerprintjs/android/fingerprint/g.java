package com.fingerprintjs.android.fingerprint;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.hardware.SensorManager;
import android.hardware.input.InputManager;
import android.media.MediaCodecList;
import android.media.RingtoneManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.fingerprintjs.android.fingerprint.info_providers.c0;
import com.fingerprintjs.android.fingerprint.info_providers.f0;
import com.fingerprintjs.android.fingerprint.info_providers.h0;
import com.fingerprintjs.android.fingerprint.info_providers.i;
import com.fingerprintjs.android.fingerprint.info_providers.k;
import com.fingerprintjs.android.fingerprint.info_providers.m;
import com.fingerprintjs.android.fingerprint.info_providers.p;
import com.fingerprintjs.android.fingerprint.info_providers.r;
import com.fingerprintjs.android.fingerprint.info_providers.u;
import com.fingerprintjs.android.fingerprint.info_providers.w;
import com.fingerprintjs.android.fingerprint.info_providers.x;
import com.fingerprintjs.android.fingerprint.info_providers.z;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.File;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FingerprinterFactory.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    private static f c;
    public static final g a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f3240b = new c(3, null, 2, null);
    private static com.fingerprintjs.android.fingerprint.j.b.a d = new com.fingerprintjs.android.fingerprint.j.b.b();

    private g() {
    }

    private final com.fingerprintjs.android.fingerprint.i.a a(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        l.c(contentResolver);
        return new com.fingerprintjs.android.fingerprint.i.a(contentResolver);
    }

    private final com.fingerprintjs.android.fingerprint.info_providers.b b(Context context) {
        return new com.fingerprintjs.android.fingerprint.info_providers.b(context);
    }

    private final com.fingerprintjs.android.fingerprint.info_providers.d c() {
        return new com.fingerprintjs.android.fingerprint.info_providers.e();
    }

    private final com.fingerprintjs.android.fingerprint.info_providers.g d() {
        if (Build.VERSION.SDK_INT >= 21) {
            return new com.fingerprintjs.android.fingerprint.info_providers.g(new MediaCodecList(1));
        }
        return null;
    }

    private final i e() {
        return new i();
    }

    private final com.fingerprintjs.android.fingerprint.signal_providers.f.a f(Context context) {
        return new com.fingerprintjs.android.fingerprint.signal_providers.f.a(l(context), a(context), p(), f3240b.b());
    }

    private final k g(Context context) {
        RingtoneManager ringtoneManager = new RingtoneManager(context);
        AssetManager assets = context.getAssets();
        l.d(assets, "context.assets");
        Configuration configuration = context.getResources().getConfiguration();
        l.d(configuration, "context.resources.configuration");
        return new k(ringtoneManager, assets, configuration);
    }

    private final m h(Context context) {
        Object systemService = context.getSystemService("device_policy");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
        }
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
        Object systemService2 = context.getSystemService("keyguard");
        if (systemService2 != null) {
            return new m(devicePolicyManager, (KeyguardManager) systemService2);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.KeyguardManager");
    }

    private final com.fingerprintjs.android.fingerprint.signal_providers.g.b i(Context context) {
        return new com.fingerprintjs.android.fingerprint.signal_providers.g.b(v(context), g(context), h(context), j(context), d, f3240b.b());
    }

    private final p j(Context context) {
        androidx.core.a.a.a aVarA = androidx.core.a.a.a.a(context);
        l.d(aVarA, "from(context)");
        return new p(aVarA);
    }

    private final r k(Context context) {
        Object systemService = context.getSystemService("activity");
        if (systemService != null) {
            return new r((ActivityManager) systemService);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    }

    private final com.fingerprintjs.android.fingerprint.i.b l(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        l.c(contentResolver);
        return new com.fingerprintjs.android.fingerprint.i.b(contentResolver);
    }

    private final com.fingerprintjs.android.fingerprint.signal_providers.h.b m(Context context) {
        return new com.fingerprintjs.android.fingerprint.signal_providers.h.b(e(), q(context), r(), u(context), n(context), b(context), c(), k(context), d, f3240b.b());
    }

    private final u n(Context context) {
        Object systemService = context.getSystemService("input");
        if (systemService != null) {
            return new u((InputManager) systemService);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.hardware.input.InputManager");
    }

    private final com.fingerprintjs.android.fingerprint.signal_providers.i.b o(Context context) {
        return new com.fingerprintjs.android.fingerprint.signal_providers.i.b(t(context), d, f3240b.b());
    }

    private final com.fingerprintjs.android.fingerprint.i.c p() {
        return new com.fingerprintjs.android.fingerprint.i.c();
    }

    private final w q(Context context) {
        Object systemService = context.getSystemService("activity");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
        }
        ActivityManager activityManager = (ActivityManager) systemService;
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        File externalFilesDir = context.getExternalFilesDir(null);
        String absolutePath = externalFilesDir == null ? null : externalFilesDir.getAbsolutePath();
        return new x(activityManager, statFs, absolutePath != null ? new StatFs(absolutePath) : null);
    }

    private final z r() {
        return new z();
    }

    private final com.fingerprintjs.android.fingerprint.signal_providers.j.b s(Context context) {
        return new com.fingerprintjs.android.fingerprint.signal_providers.j.b(r(), d(), h(context), d, f3240b.b());
    }

    private final c0 t(Context context) {
        PackageManager packageManager = context.getPackageManager();
        l.d(packageManager, "context.packageManager");
        return new c0(packageManager);
    }

    private final f0 u(Context context) {
        Object systemService = context.getSystemService("sensor");
        if (systemService != null) {
            return new f0((SensorManager) systemService);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.hardware.SensorManager");
    }

    private final h0 v(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        l.d(contentResolver, "context.contentResolver");
        return new h0(contentResolver);
    }

    public static final f w(Context context, c cVar) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        l.e(cVar, "configuration");
        if (!l.a(f3240b, cVar)) {
            c = null;
        }
        if (c == null) {
            synchronized (g.class) {
                if (c == null) {
                    c = a.x(context, cVar);
                }
                q qVar = q.a;
            }
        }
        f fVar = c;
        l.c(fVar);
        return fVar;
    }

    private final f x(Context context, c cVar) {
        f3240b = cVar;
        d = cVar.a();
        return new h(m(context), s(context), f(context), o(context), i(context), cVar);
    }
}
