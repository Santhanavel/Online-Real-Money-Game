package com.appsflyer.internal;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: loaded from: classes.dex */
final class w {

    static final class b {
        static final w AFInAppEventParameterName = new w();
    }

    w() {
    }

    private static boolean valueOf(Context context, String[] strArr) {
        for (String str : strArr) {
            if (ad.AFInAppEventParameterName(context, str)) {
                return true;
            }
        }
        return false;
    }

    final Location values(Context context) {
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            Location lastKnownLocation = valueOf(context, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}) ? locationManager.getLastKnownLocation(PaymentConstants.SubCategory.ApiCall.NETWORK) : null;
            Location lastKnownLocation2 = valueOf(context, new String[]{"android.permission.ACCESS_FINE_LOCATION"}) ? locationManager.getLastKnownLocation("gps") : null;
            if (lastKnownLocation2 == null && lastKnownLocation == null) {
                lastKnownLocation = null;
            } else if ((lastKnownLocation2 != null || lastKnownLocation == null) && ((lastKnownLocation == null && lastKnownLocation2 != null) || 60000 >= lastKnownLocation.getTime() - lastKnownLocation2.getTime())) {
                lastKnownLocation = lastKnownLocation2;
            }
            if (lastKnownLocation != null) {
                return lastKnownLocation;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
