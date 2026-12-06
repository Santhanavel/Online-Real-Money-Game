package com.agontuk.RNFusedLocation;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.IntentSender;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.i;
import com.google.android.gms.tasks.Task;
import java.util.Random;

/* JADX INFO: compiled from: FusedLocationProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements com.agontuk.RNFusedLocation.e {
    private final ReactApplicationContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.location.a f1985b;
    private final i c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.agontuk.RNFusedLocation.b f1986e;
    private com.agontuk.RNFusedLocation.d f;
    private LocationRequest g;
    private boolean h = false;
    private final com.google.android.gms.location.b i = new C0103a();
    private final Handler j = new Handler(Looper.getMainLooper());
    private final Runnable k = new b();

    /* JADX INFO: renamed from: com.agontuk.RNFusedLocation.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FusedLocationProvider.java */
    class C0103a extends com.google.android.gms.location.b {
        C0103a() {
        }

        @Override // com.google.android.gms.location.b
        public void a(LocationAvailability locationAvailability) {
            if (locationAvailability.G() || com.agontuk.RNFusedLocation.f.f(a.this.a)) {
                return;
            }
            a.this.f1986e.a(LocationError.POSITION_UNAVAILABLE, "Unable to retrieve location.");
        }

        @Override // com.google.android.gms.location.b
        public void b(LocationResult locationResult) {
            a.this.f1986e.b(locationResult.G());
            if (a.this.h) {
                a.this.j.removeCallbacks(a.this.k);
                a.this.f1985b.v(a.this.i);
            }
        }
    }

    /* JADX INFO: compiled from: FusedLocationProvider.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f1986e.a(LocationError.TIMEOUT, null);
            a.this.f1985b.v(a.this.i);
        }
    }

    /* JADX INFO: compiled from: FusedLocationProvider.java */
    class c implements com.google.android.gms.tasks.c {
        c() {
        }

        @Override // com.google.android.gms.tasks.c
        public void onFailure(Exception exc) {
            a.this.s();
        }
    }

    /* JADX INFO: compiled from: FusedLocationProvider.java */
    class d implements com.google.android.gms.tasks.d<Location> {
        final /* synthetic */ com.agontuk.RNFusedLocation.d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.agontuk.RNFusedLocation.b f1987b;

        d(com.agontuk.RNFusedLocation.d dVar, com.agontuk.RNFusedLocation.b bVar) {
            this.a = dVar;
            this.f1987b = bVar;
        }

        @Override // com.google.android.gms.tasks.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Location location) {
            if (location == null || com.agontuk.RNFusedLocation.f.c(location) >= this.a.g()) {
                a.this.s();
            } else {
                Log.i(RNFusedLocationModule.TAG, "returning cached location.");
                this.f1987b.b(location);
            }
        }
    }

    /* JADX INFO: compiled from: FusedLocationProvider.java */
    class e implements com.google.android.gms.tasks.c {
        e() {
        }

        @Override // com.google.android.gms.tasks.c
        public void onFailure(Exception exc) {
            ApiException apiException = (ApiException) exc;
            int iB = apiException.b();
            if (iB != 6) {
                if (iB == 8502 && com.agontuk.RNFusedLocation.f.g(a.this.a) && com.agontuk.RNFusedLocation.f.h(a.this.a, "gps")) {
                    a.this.v();
                    return;
                } else {
                    a.this.f1986e.a(LocationError.SETTINGS_NOT_SATISFIED, null);
                    return;
                }
            }
            boolean zK = a.this.f.k();
            boolean zJ = a.this.f.j();
            boolean zF = com.agontuk.RNFusedLocation.f.f(a.this.a);
            if (!zK) {
                if (zJ && zF) {
                    a.this.v();
                    return;
                } else {
                    a.this.f1986e.a(zF ? LocationError.SETTINGS_NOT_SATISFIED : LocationError.POSITION_UNAVAILABLE, null);
                    return;
                }
            }
            try {
                ResolvableApiException resolvableApiException = (ResolvableApiException) apiException;
                Activity currentActivity = a.this.a.getCurrentActivity();
                if (currentActivity == null) {
                    a.this.f1986e.a(LocationError.INTERNAL_ERROR, "Tried to open location dialog while not attached to an Activity.");
                } else {
                    a.this.d = a.this.t();
                    resolvableApiException.c(currentActivity, a.this.d);
                }
            } catch (IntentSender.SendIntentException unused) {
                a.this.f1986e.a(LocationError.INTERNAL_ERROR, null);
            } catch (ClassCastException unused2) {
                a.this.f1986e.a(LocationError.INTERNAL_ERROR, null);
            }
        }
    }

    /* JADX INFO: compiled from: FusedLocationProvider.java */
    class f implements com.google.android.gms.tasks.d<com.google.android.gms.location.f> {
        f() {
        }

        @Override // com.google.android.gms.tasks.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(com.google.android.gms.location.f fVar) {
            a.this.v();
        }
    }

    /* JADX INFO: compiled from: FusedLocationProvider.java */
    static /* synthetic */ class g {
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

    public a(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
        this.f1985b = com.google.android.gms.location.d.a(reactApplicationContext);
        this.c = com.google.android.gms.location.d.b(reactApplicationContext);
    }

    private LocationRequest r(com.agontuk.RNFusedLocation.d dVar) {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.T(u(dVar.b()));
        locationRequest.L(dVar.f());
        locationRequest.H(dVar.e());
        locationRequest.a0(dVar.d());
        return locationRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        com.google.android.gms.location.e.a aVar = new com.google.android.gms.location.e.a();
        aVar.a(this.g);
        Task<com.google.android.gms.location.f> taskU = this.c.u(aVar.b());
        taskU.h(new f());
        taskU.e(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int t() {
        return new Random().nextInt(10000);
    }

    private int u(LocationAccuracy locationAccuracy) {
        int i = g.a[locationAccuracy.ordinal()];
        if (i == 1) {
            return 100;
        }
        if (i == 2) {
            return 102;
        }
        if (i == 3) {
            return 104;
        }
        if (i == 4) {
            return 105;
        }
        throw new IllegalStateException("Unexpected value: " + locationAccuracy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void v() {
        this.f1985b.w(this.g, this.i, Looper.getMainLooper());
        if (this.h) {
            long jH = this.f.h();
            if (jH <= 0 || jH == Long.MAX_VALUE) {
                return;
            }
            this.j.postDelayed(this.k, jH);
        }
    }

    @Override // com.agontuk.RNFusedLocation.e
    public void a() {
        this.f1985b.v(this.i);
    }

    @Override // com.agontuk.RNFusedLocation.e
    public void b(com.agontuk.RNFusedLocation.d dVar, com.agontuk.RNFusedLocation.b bVar) {
        this.h = false;
        this.f1986e = bVar;
        this.f = dVar;
        this.g = r(dVar);
        s();
    }

    @Override // com.agontuk.RNFusedLocation.e
    public boolean c(int i, int i2) {
        if (i != this.d) {
            return false;
        }
        if (i2 == -1) {
            v();
            return true;
        }
        boolean zJ = this.f.j();
        boolean zF = com.agontuk.RNFusedLocation.f.f(this.a);
        if (zJ && zF) {
            v();
        } else {
            this.f1986e.a(zF ? LocationError.SETTINGS_NOT_SATISFIED : LocationError.POSITION_UNAVAILABLE, null);
        }
        return true;
    }

    @Override // com.agontuk.RNFusedLocation.e
    @SuppressLint({"MissingPermission"})
    public void d(com.agontuk.RNFusedLocation.d dVar, com.agontuk.RNFusedLocation.b bVar) {
        this.h = true;
        this.f1986e = bVar;
        this.f = dVar;
        this.g = r(dVar);
        Task<Location> taskU = this.f1985b.u();
        taskU.h(new d(dVar, bVar));
        taskU.e(new c());
    }
}
