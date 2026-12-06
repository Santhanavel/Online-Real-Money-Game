package me.furtado.smsretriever;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: SmsHelper.java */
/* JADX INFO: loaded from: classes4.dex */
final class d {
    private final ReactApplicationContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BroadcastReceiver f6546b;
    private Promise c;
    private final com.google.android.gms.tasks.d<Void> d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.tasks.c f6547e = new b();

    /* JADX INFO: compiled from: SmsHelper.java */
    class a implements com.google.android.gms.tasks.d<Void> {
        a() {
        }

        @Override // com.google.android.gms.tasks.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r2) {
            d.this.f(Boolean.valueOf(d.this.h()));
        }
    }

    /* JADX INFO: compiled from: SmsHelper.java */
    class b implements com.google.android.gms.tasks.c {
        b() {
        }

        @Override // com.google.android.gms.tasks.c
        public void onFailure(Exception exc) {
            d.this.i();
            d.this.e("TASK_FAILURE_ERROR_TYPE", "Task failed.");
        }
    }

    d(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String str, String str2) {
        Promise promise = this.c;
        if (promise != null) {
            promise.reject(str, str2);
            this.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Object obj) {
        Promise promise = this.c;
        if (promise != null) {
            promise.resolve(obj);
            this.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        this.f6546b = new SmsBroadcastReceiver(this.a);
        try {
            this.a.registerReceiver(this.f6546b, new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"));
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        BroadcastReceiver broadcastReceiver = this.f6546b;
        if (broadcastReceiver == null) {
            return;
        }
        try {
            this.a.unregisterReceiver(broadcastReceiver);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    void g(Promise promise) {
        this.c = promise;
        if (!me.furtado.smsretriever.a.b(this.a)) {
            e("UNAVAILABLE_ERROR_TYPE", "Google Play Services is not available.");
        } else {
            if (!me.furtado.smsretriever.a.a(this.a)) {
                e("UNSUPORTED_VERSION_ERROR_TYPE", "The device version of Google Play Services is not supported.");
                return;
            }
            Task<Void> taskU = com.google.android.gms.auth.api.d.a.b(this.a).u();
            taskU.h(this.d);
            taskU.e(this.f6547e);
        }
    }
}
