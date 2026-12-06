package com.agontuk.RNFusedLocation;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: LocationOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private final LocationAccuracy a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1990b;
    private final long c;
    private final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f1991e;
    private final double f;
    private final boolean g;
    private final boolean h;
    private final boolean i;

    private d(LocationAccuracy locationAccuracy, long j, long j2, float f, long j3, double d, boolean z, boolean z2, boolean z3) {
        this.a = locationAccuracy;
        this.f1990b = j;
        this.c = j2;
        this.d = f;
        this.f1991e = j3;
        this.f = d;
        this.g = z;
        this.h = z2;
        this.i = z3;
    }

    public static d a(ReadableMap readableMap) {
        LocationAccuracy locationAccuracyC = c(readableMap);
        long j = readableMap.hasKey("interval") ? (long) readableMap.getDouble("interval") : 10000L;
        long j2 = readableMap.hasKey("fastestInterval") ? (long) readableMap.getDouble("fastestInterval") : 5000L;
        float f = readableMap.hasKey("distanceFilter") ? (float) readableMap.getDouble("distanceFilter") : 100.0f;
        long j3 = readableMap.hasKey("timeout") ? (long) readableMap.getDouble("timeout") : Long.MAX_VALUE;
        double d = readableMap.hasKey("maximumAge") ? readableMap.getDouble("maximumAge") : Double.POSITIVE_INFINITY;
        boolean z = false;
        boolean z2 = !readableMap.hasKey("showLocationDialog") || readableMap.getBoolean("showLocationDialog");
        boolean z3 = readableMap.hasKey("forceRequestLocation") && readableMap.getBoolean("forceRequestLocation");
        if (readableMap.hasKey("forceLocationManager") && readableMap.getBoolean("forceLocationManager")) {
            z = true;
        }
        return new d(locationAccuracyC, j, j2, f, j3, d, z2, z3, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static LocationAccuracy c(ReadableMap readableMap) {
        String string;
        ReadableMap map;
        byte b2 = 0;
        boolean z = readableMap.hasKey("enableHighAccuracy") && readableMap.getBoolean("enableHighAccuracy");
        if (!readableMap.hasKey("accuracy") || readableMap.getType("accuracy") != ReadableType.Map || (map = readableMap.getMap("accuracy")) == null || !map.hasKey(PaymentConstants.SubCategory.LifeCycle.ANDROID) || map.getType(PaymentConstants.SubCategory.LifeCycle.ANDROID) != ReadableType.String || (string = map.getString(PaymentConstants.SubCategory.LifeCycle.ANDROID)) == null) {
            string = "";
        }
        switch (string.hashCode()) {
            case -1924829944:
                if (!string.equals("balanced")) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case -792039641:
                if (!string.equals("passive")) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case 107348:
                if (!string.equals("low")) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
            case 3202466:
                if (!string.equals("high")) {
                    b2 = -1;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return LocationAccuracy.high;
        }
        if (b2 == 1) {
            return LocationAccuracy.balanced;
        }
        if (b2 == 2) {
            return LocationAccuracy.low;
        }
        if (b2 != 3) {
            return z ? LocationAccuracy.high : LocationAccuracy.balanced;
        }
        return LocationAccuracy.passive;
    }

    public LocationAccuracy b() {
        return this.a;
    }

    public float d() {
        return this.d;
    }

    public long e() {
        return this.c;
    }

    public long f() {
        return this.f1990b;
    }

    public double g() {
        return this.f;
    }

    public long h() {
        return this.f1991e;
    }

    public boolean i() {
        return this.i;
    }

    public boolean j() {
        return this.h;
    }

    public boolean k() {
        return this.g;
    }
}
