package com.agontuk.RNFusedLocation;

import android.annotation.SuppressLint;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;

/* JADX INFO: compiled from: LocationManagerProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements e {
    private final LocationManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.agontuk.RNFusedLocation.b f1988b;
    private boolean c = false;
    private final LocationListener d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f1989e = new Handler(Looper.getMainLooper());
    private final Runnable f = new b();

    /* JADX INFO: compiled from: LocationManagerProvider.java */
    class a implements LocationListener {
        a() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            c.this.f1988b.b(location);
            if (c.this.c) {
                c.this.f1989e.removeCallbacks(c.this.f);
                c.this.a();
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            c.this.f1988b.a(LocationError.POSITION_UNAVAILABLE, null);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            if (i == 2) {
                onProviderEnabled(str);
            } else {
                onProviderDisabled(str);
            }
        }
    }

    /* JADX INFO: compiled from: LocationManagerProvider.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f1988b.a(LocationError.TIMEOUT, null);
            c.this.a();
        }
    }

    /* JADX INFO: renamed from: com.agontuk.RNFusedLocation.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationManagerProvider.java */
    static /* synthetic */ class C0104c {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LocationAccuracy.values().length];
            a = iArr;
            try {
                iArr[LocationAccuracy.high.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LocationAccuracy.balanced.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LocationAccuracy.low.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LocationAccuracy.passive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public c(ReactApplicationContext reactApplicationContext) {
        this.a = (LocationManager) reactApplicationContext.getSystemService("location");
    }

    private String i(LocationAccuracy locationAccuracy) {
        String bestProvider = this.a.getBestProvider(j(locationAccuracy), true);
        if (bestProvider != null) {
            return bestProvider;
        }
        List<String> providers = this.a.getProviders(true);
        if (providers.size() > 0) {
            return providers.get(0);
        }
        return null;
    }

    private Criteria j(LocationAccuracy locationAccuracy) {
        int i = C0104c.a[locationAccuracy.ordinal()];
        int i2 = 0;
        int i3 = 3;
        int i4 = 1;
        if (i == 1) {
            i2 = 1;
            i4 = 3;
        } else if (i == 2) {
            i2 = 2;
            i3 = 2;
            i4 = 2;
        } else if (i == 3) {
            i2 = 2;
            i3 = 1;
        } else {
            if (i != 4) {
                throw new IllegalStateException("Unexpected value: " + locationAccuracy);
            }
            i3 = 0;
            i4 = 0;
        }
        Criteria criteria = new Criteria();
        criteria.setAccuracy(i2);
        criteria.setBearingAccuracy(i3);
        criteria.setHorizontalAccuracy(i3);
        criteria.setPowerRequirement(i4);
        criteria.setSpeedAccuracy(i3);
        criteria.setVerticalAccuracy(i3);
        return criteria;
    }

    @SuppressLint({"MissingPermission"})
    private void k(String str, long j, float f, long j2) {
        this.a.requestLocationUpdates(str, j, f, this.d, Looper.getMainLooper());
        if (!this.c || j2 <= 0 || j2 == Long.MAX_VALUE) {
            return;
        }
        this.f1989e.postDelayed(this.f, j2);
    }

    @Override // com.agontuk.RNFusedLocation.e
    @SuppressLint({"MissingPermission"})
    public void a() {
        this.a.removeUpdates(this.d);
    }

    @Override // com.agontuk.RNFusedLocation.e
    public void b(d dVar, com.agontuk.RNFusedLocation.b bVar) {
        this.c = false;
        this.f1988b = bVar;
        String strI = i(dVar.b());
        if (strI == null) {
            bVar.a(LocationError.POSITION_UNAVAILABLE, null);
        } else {
            k(strI, dVar.f(), dVar.d(), dVar.h());
        }
    }

    @Override // com.agontuk.RNFusedLocation.e
    public boolean c(int i, int i2) {
        return false;
    }

    @Override // com.agontuk.RNFusedLocation.e
    @SuppressLint({"MissingPermission"})
    public void d(d dVar, com.agontuk.RNFusedLocation.b bVar) {
        this.c = true;
        this.f1988b = bVar;
        String strI = i(dVar.b());
        if (strI == null) {
            bVar.a(LocationError.POSITION_UNAVAILABLE, null);
            return;
        }
        Location lastKnownLocation = this.a.getLastKnownLocation(strI);
        if (lastKnownLocation == null || f.c(lastKnownLocation) >= dVar.g()) {
            k(strI, dVar.f(), dVar.d(), dVar.h());
        } else {
            Log.i(RNFusedLocationModule.TAG, "returning cached location.");
            bVar.b(lastKnownLocation);
        }
    }
}
