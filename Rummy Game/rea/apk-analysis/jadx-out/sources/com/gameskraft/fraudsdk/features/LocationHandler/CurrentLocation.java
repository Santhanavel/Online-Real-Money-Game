package com.gameskraft.fraudsdk.features.LocationHandler;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import androidx.core.content.b;
import com.gameskraft.fraudsdk.USER_LOCATION_TYPE;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: CurrentLocation.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class CurrentLocation extends Service implements LocationListener {
    public static final Companion Companion = new Companion(null);
    private static final long MIN_DISTANCE_CHANGE_FOR_UPDATES = 10;
    private static final long MIN_TIME_BW_UPDATES = 60000;
    private boolean canGetLocation;
    private boolean isGPSEnabled;
    private boolean isLocationMightBeMocked;
    private boolean isNetworkAccessPermissionGranted;
    private boolean isNetworkEnabled;
    private Double latitude;
    private Location location;
    private LocationManager locationManager;
    private Double longitude;
    private final Context mContext;

    /* JADX INFO: compiled from: CurrentLocation.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }
    }

    public CurrentLocation(Context context) {
        l.e(context, "mContext");
        this.mContext = context;
        Double dValueOf = Double.valueOf(0.0d);
        this.latitude = dValueOf;
        this.longitude = dValueOf;
        this.isNetworkAccessPermissionGranted = true;
    }

    public static /* synthetic */ void getLocation$default(CurrentLocation currentLocation, Boolean bool, int i, Object obj) throws Exception {
        if ((i & 1) != 0) {
            bool = Boolean.FALSE;
        }
        currentLocation.getLocation(bool);
    }

    public final void checkLocationMocked(Location location) {
        String str;
        l.e(location, "location");
        int i = Build.VERSION.SDK_INT;
        if (i <= 30) {
            str = "isFromMockProvider";
        } else {
            str = i >= 31 ? "isMock" : "";
        }
        boolean zBooleanValue = false;
        try {
            Object objInvoke = location.getClass().getDeclaredMethod(str, new Class[0]).invoke(location, new Object[0]);
            if (objInvoke == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
            this.isLocationMightBeMocked = zBooleanValue;
        } catch (Exception e2) {
            System.out.println((Object) l.l("FSDK location mock check error: ", e2));
        }
    }

    public final boolean getCanGetLocation() {
        return this.canGetLocation;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    @SuppressLint({"MissingPermission"})
    public final void getLocation(Boolean bool) throws Exception {
        try {
            Object systemService = this.mContext.getSystemService("location");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.location.LocationManager");
            }
            LocationManager locationManager = (LocationManager) systemService;
            this.locationManager = locationManager;
            l.c(locationManager);
            this.isGPSEnabled = locationManager.isProviderEnabled("gps");
            LocationManager locationManager2 = this.locationManager;
            l.c(locationManager2);
            boolean zIsProviderEnabled = locationManager2.isProviderEnabled(PaymentConstants.SubCategory.ApiCall.NETWORK);
            this.isNetworkEnabled = zIsProviderEnabled;
            if (!this.isGPSEnabled && !zIsProviderEnabled) {
                throw new Exception("No network provider available");
            }
            this.canGetLocation = true;
            if (this.isNetworkEnabled) {
                if (b.a(this.mContext, "android.permission.ACCESS_FINE_LOCATION") != 0 && b.a(this.mContext, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                    this.isNetworkAccessPermissionGranted = false;
                    return;
                }
                if (l.a(bool, Boolean.TRUE)) {
                    System.out.println((Object) "FSDK location update started");
                    LocationManager locationManager3 = this.locationManager;
                    l.c(locationManager3);
                    locationManager3.requestLocationUpdates(PaymentConstants.SubCategory.ApiCall.NETWORK, MIN_TIME_BW_UPDATES, 10.0f, this);
                }
                if (this.locationManager != null) {
                    LocationManager locationManager4 = this.locationManager;
                    l.c(locationManager4);
                    Location lastKnownLocation = locationManager4.getLastKnownLocation(PaymentConstants.SubCategory.ApiCall.NETWORK);
                    if (lastKnownLocation != null) {
                        this.latitude = Double.valueOf(lastKnownLocation.getLatitude());
                        this.longitude = Double.valueOf(lastKnownLocation.getLongitude());
                        checkLocationMocked(lastKnownLocation);
                    }
                }
            }
            if (this.isGPSEnabled && this.location == null) {
                if (l.a(bool, Boolean.TRUE)) {
                    System.out.println((Object) "FSDK location update started");
                    LocationManager locationManager5 = this.locationManager;
                    l.c(locationManager5);
                    locationManager5.requestLocationUpdates("gps", MIN_TIME_BW_UPDATES, 10.0f, this);
                }
                if (this.locationManager != null) {
                    LocationManager locationManager6 = this.locationManager;
                    l.c(locationManager6);
                    Location lastKnownLocation2 = locationManager6.getLastKnownLocation("gps");
                    if (lastKnownLocation2 != null) {
                        this.latitude = Double.valueOf(lastKnownLocation2.getLatitude());
                        this.longitude = Double.valueOf(lastKnownLocation2.getLongitude());
                        checkLocationMocked(lastKnownLocation2);
                    }
                }
            }
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }

    public final USER_LOCATION_TYPE getLocationDetails() throws Exception {
        try {
            getLocation$default(this, null, 1, null);
            boolean zIsMockSettingsON = new LocationSpoofDetector(this.mContext).isMockSettingsON();
            MOCK_PERMISSION_APPS_TYPE mock_permission_apps_typeAreThereMockPermissionApps = new LocationSpoofDetector(this.mContext).areThereMockPermissionApps();
            Double d = this.longitude;
            Double d3 = this.latitude;
            boolean z = this.canGetLocation;
            boolean areThereMockPermissionAppsInstalled = mock_permission_apps_typeAreThereMockPermissionApps.getAreThereMockPermissionAppsInstalled();
            return new USER_LOCATION_TYPE(d3, d, Boolean.valueOf(z), Boolean.valueOf(zIsMockSettingsON), Boolean.valueOf(areThereMockPermissionAppsInstalled), mock_permission_apps_typeAreThereMockPermissionApps.getAllMockLocationAppPackages(), mock_permission_apps_typeAreThereMockPermissionApps.getAllMockLocationApps(), Boolean.valueOf(this.isLocationMightBeMocked));
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }

    protected final LocationManager getLocationManager() {
        return this.locationManager;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final boolean isGPSEnabled() {
        return this.isGPSEnabled;
    }

    public final boolean isLocationMightBeMocked() {
        return this.isLocationMightBeMocked;
    }

    public final boolean isNetworkAccessPermissionGranted() {
        return this.isNetworkAccessPermissionGranted;
    }

    public final boolean isNetworkEnabled() {
        return this.isNetworkEnabled;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        l.e(intent, "arg0");
        return null;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        l.e(location, "location");
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        l.e(str, "provider");
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
        l.e(str, "provider");
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
        l.e(str, "provider");
        l.e(bundle, "extras");
    }

    public final void setCanGetLocation(boolean z) {
        this.canGetLocation = z;
    }

    public final void setGPSEnabled(boolean z) {
        this.isGPSEnabled = z;
    }

    public final void setLatitude(Double d) {
        this.latitude = d;
    }

    protected final void setLocationManager(LocationManager locationManager) {
        this.locationManager = locationManager;
    }

    public final void setLocationMightBeMocked(boolean z) {
        this.isLocationMightBeMocked = z;
    }

    public final void setLongitude(Double d) {
        this.longitude = d;
    }

    public final void setNetworkAccessPermissionGranted(boolean z) {
        this.isNetworkAccessPermissionGranted = z;
    }

    public final void setNetworkEnabled(boolean z) {
        this.isNetworkEnabled = z;
    }
}
