package com.bumptech.glide.l;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

/* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
/* JADX INFO: loaded from: classes.dex */
final class e implements c {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c.a f2204b;
    boolean c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f2205e = new a();

    /* JADX INFO: compiled from: DefaultConnectivityMonitor.java */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            e eVar = e.this;
            boolean z = eVar.c;
            eVar.c = eVar.e(context);
            if (z != e.this.c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.c);
                }
                e eVar2 = e.this;
                eVar2.f2204b.a(eVar2.c);
            }
        }
    }

    e(Context context, c.a aVar) {
        this.a = context.getApplicationContext();
        this.f2204b = aVar;
    }

    private void i() {
        if (this.d) {
            return;
        }
        this.c = e(this.a);
        try {
            this.a.registerReceiver(this.f2205e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.d = true;
        } catch (SecurityException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e2);
            }
        }
    }

    private void j() {
        if (this.d) {
            this.a.unregisterReceiver(this.f2205e);
            this.d = false;
        }
    }

    @SuppressLint({"MissingPermission"})
    boolean e(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        com.bumptech.glide.p.j.d(connectivityManager);
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e2) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e2);
            }
            return true;
        }
    }

    @Override // com.bumptech.glide.l.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.l.m
    public void onStart() {
        i();
    }

    @Override // com.bumptech.glide.l.m
    public void onStop() {
        j();
    }
}
