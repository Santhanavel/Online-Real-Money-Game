package com.clevertap.android.sdk;

import android.content.Context;
import android.location.Location;
import java.util.concurrent.Future;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocationManager.java */
/* JADX INFO: loaded from: classes.dex */
class c0 extends e {
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2472b = 0;
    private final com.clevertap.android.sdk.events.a c;
    private final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f2473e;
    private final s f;
    private final d0 g;

    c0(Context context, n nVar, s sVar, com.clevertap.android.sdk.events.a aVar) {
        this.f2473e = context;
        this.d = nVar;
        this.g = nVar.m();
        this.f = sVar;
        this.c = aVar;
    }

    @Override // com.clevertap.android.sdk.e
    Future<?> a(Location location) {
        if (location == null) {
            return null;
        }
        this.f.W(location);
        this.g.s(this.d.d(), "Location updated (" + location.getLatitude() + ", " + location.getLongitude() + ")");
        if (!this.f.C() && !CleverTapAPI.u0()) {
            return null;
        }
        int iB = b();
        if (this.f.C() && iB > this.f2472b + 10) {
            Future<?> futureF = this.c.f(this.f2473e, new JSONObject(), 2);
            d(iB);
            this.g.s(this.d.d(), "Queuing location ping event for geofence location (" + location.getLatitude() + ", " + location.getLongitude() + ")");
            return futureF;
        }
        if (this.f.C() || iB <= this.a + 10) {
            return null;
        }
        Future<?> futureF2 = this.c.f(this.f2473e, new JSONObject(), 2);
        c(iB);
        this.g.s(this.d.d(), "Queuing location ping event for location (" + location.getLatitude() + ", " + location.getLongitude() + ")");
        return futureF2;
    }

    int b() {
        return (int) (System.currentTimeMillis() / 1000);
    }

    void c(int i) {
        this.a = i;
    }

    void d(int i) {
        this.f2472b = i;
    }
}
