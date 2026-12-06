package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Calendar;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: classes.dex */
class m {
    private static m d;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f929b;
    private final a c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    private static class a {
        boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f930b;
        long c;
        long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f931e;
        long f;

        a() {
        }
    }

    m(Context context, LocationManager locationManager) {
        this.a = context;
        this.f929b = locationManager;
    }

    static m a(Context context) {
        if (d == null) {
            Context applicationContext = context.getApplicationContext();
            d = new m(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return d;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location locationC = androidx.core.content.d.b(this.a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c(PaymentConstants.SubCategory.ApiCall.NETWORK) : null;
        Location locationC2 = androidx.core.content.d.b(this.a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f929b.isProviderEnabled(str)) {
                return this.f929b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e2) {
            Log.d("TwilightManager", "Failed to get last known location", e2);
            return null;
        }
    }

    private boolean e() {
        return this.c.f > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j;
        long j2;
        a aVar = this.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        l lVarB = l.b();
        lVarB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j3 = lVarB.a;
        lVarB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = lVarB.c == 1;
        long j4 = lVarB.f928b;
        long j5 = lVarB.a;
        boolean z2 = z;
        lVarB.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j6 = lVarB.f928b;
        if (j4 == -1 || j5 == -1) {
            j = 43200000 + jCurrentTimeMillis;
        } else {
            if (jCurrentTimeMillis > j5) {
                j2 = 0 + j6;
            } else {
                j2 = jCurrentTimeMillis > j4 ? 0 + j5 : 0 + j4;
            }
            j = j2 + 60000;
        }
        aVar.a = z2;
        aVar.f930b = j3;
        aVar.c = j4;
        aVar.d = j5;
        aVar.f931e = j6;
        aVar.f = j;
    }

    boolean d() {
        a aVar = this.c;
        if (e()) {
            return aVar.a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }
}
