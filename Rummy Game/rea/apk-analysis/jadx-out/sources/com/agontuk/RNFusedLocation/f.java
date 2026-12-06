package com.agontuk.RNFusedLocation;

import android.content.ContentResolver;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: LocationUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: compiled from: LocationUtils.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LocationError.values().length];
            a = iArr;
            try {
                iArr[LocationError.PERMISSION_DENIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LocationError.POSITION_UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LocationError.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LocationError.PLAY_SERVICE_NOT_AVAILABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[LocationError.SETTINGS_NOT_SATISFIED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[LocationError.INTERNAL_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static WritableMap a(LocationError locationError, String str) {
        if (str == null) {
            str = b(locationError);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("code", locationError.getValue());
        writableMapCreateMap.putString("message", str);
        return writableMapCreateMap;
    }

    private static String b(LocationError locationError) {
        int i = a.a[locationError.ordinal()];
        if (i == 1) {
            return "Location permission not granted.";
        }
        if (i == 2) {
            return "No location provider available.";
        }
        if (i == 3) {
            return "Location request timed out.";
        }
        if (i != 4) {
            return i != 5 ? "Internal error occurred" : "Location settings are not satisfied.";
        }
        return "Google play service is not available.";
    }

    public static long c(Location location) {
        return Build.VERSION.SDK_INT >= 17 ? (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000 : System.currentTimeMillis() - location.getTime();
    }

    public static boolean d(Context context) {
        return androidx.core.content.b.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || androidx.core.content.b.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    public static boolean e(Context context) {
        int i = com.google.android.gms.common.e.r().i(context);
        return i == 0 || i == 18;
    }

    public static boolean f(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i < 19) {
            return !TextUtils.isEmpty(Settings.Secure.getString(context.getContentResolver(), "location_providers_allowed"));
        }
        if (i == 19) {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode", 0) != 0;
        }
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            if (Build.VERSION.SDK_INT >= 28) {
                return locationManager.isLocationEnabled();
            }
            return locationManager.isProviderEnabled(PaymentConstants.SubCategory.ApiCall.NETWORK) || locationManager.isProviderEnabled("gps");
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean g(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        if (Build.VERSION.SDK_INT >= 17) {
            return Settings.Global.getInt(contentResolver, "airplane_mode_on", 0) != 0;
        }
        return Settings.System.getInt(contentResolver, "airplane_mode_on", 0) != 0;
    }

    public static boolean h(Context context, String str) {
        try {
            return ((LocationManager) context.getSystemService("location")).isProviderEnabled(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public static WritableMap i(Location location) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putDouble("latitude", location.getLatitude());
        writableMapCreateMap2.putDouble("longitude", location.getLongitude());
        writableMapCreateMap2.putDouble("altitude", location.getAltitude());
        writableMapCreateMap2.putDouble("accuracy", location.getAccuracy());
        writableMapCreateMap2.putDouble("heading", location.getBearing());
        writableMapCreateMap2.putDouble("speed", location.getSpeed());
        if (Build.VERSION.SDK_INT >= 26) {
            writableMapCreateMap2.putDouble("altitudeAccuracy", location.getVerticalAccuracyMeters());
        }
        writableMapCreateMap.putMap("coords", writableMapCreateMap2);
        writableMapCreateMap.putString("provider", location.getProvider());
        writableMapCreateMap.putDouble(PaymentConstants.TIMESTAMP, location.getTime());
        if (Build.VERSION.SDK_INT >= 18) {
            writableMapCreateMap.putBoolean("mocked", location.isFromMockProvider());
        }
        return writableMapCreateMap;
    }
}
