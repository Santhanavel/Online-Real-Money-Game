package com.reactnativecommunity.netinfo;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;

/* JADX INFO: compiled from: AmazonFireDeviceConnectivityPoller.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5113b;
    private final InterfaceC0298b c;
    private final Runnable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f5114e;
    private boolean f = false;

    /* JADX INFO: renamed from: com.reactnativecommunity.netinfo.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AmazonFireDeviceConnectivityPoller.java */
    public interface InterfaceC0298b {
        void onAmazonFireDeviceConnectivityChanged(boolean z);
    }

    /* JADX INFO: compiled from: AmazonFireDeviceConnectivityPoller.java */
    private class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f) {
                b.this.f5113b.sendBroadcast(new Intent("com.amazon.tv.networkmonitor.CONNECTIVITY_CHECK"));
                b.this.f5114e.postDelayed(b.this.d, 10000L);
            }
        }
    }

    /* JADX INFO: compiled from: AmazonFireDeviceConnectivityPoller.java */
    private class d extends BroadcastReceiver {
        boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Boolean f5115b;

        private d() {
            this.a = false;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z;
            String action = intent == null ? null : intent.getAction();
            if ("com.amazon.tv.networkmonitor.INTERNET_DOWN".equals(action)) {
                z = false;
            } else if (!"com.amazon.tv.networkmonitor.INTERNET_UP".equals(action)) {
                return;
            } else {
                z = true;
            }
            Boolean bool = this.f5115b;
            if (bool == null || bool.booleanValue() != z) {
                this.f5115b = Boolean.valueOf(z);
                b.this.c.onAmazonFireDeviceConnectivityChanged(z);
            }
        }
    }

    b(Context context, InterfaceC0298b interfaceC0298b) {
        this.a = new d();
        this.d = new c();
        this.f5113b = context;
        this.c = interfaceC0298b;
    }

    private boolean f() {
        return Build.MANUFACTURER.equals("Amazon") && (Build.MODEL.startsWith("AF") || Build.MODEL.startsWith("KF"));
    }

    private void h() {
        if (this.a.a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_DOWN");
        intentFilter.addAction("com.amazon.tv.networkmonitor.INTERNET_UP");
        this.f5113b.registerReceiver(this.a, intentFilter);
        this.a.a = true;
    }

    private void i() {
        if (this.f) {
            return;
        }
        Handler handler = new Handler();
        this.f5114e = handler;
        this.f = true;
        handler.post(this.d);
    }

    private void j() {
        if (this.f) {
            this.f = false;
            this.f5114e.removeCallbacksAndMessages(null);
            this.f5114e = null;
        }
    }

    private void l() {
        d dVar = this.a;
        if (dVar.a) {
            this.f5113b.unregisterReceiver(dVar);
            this.a.a = false;
        }
    }

    public void g() {
        if (f()) {
            h();
            i();
        }
    }

    public void k() {
        if (f()) {
            j();
            l();
        }
    }
}
