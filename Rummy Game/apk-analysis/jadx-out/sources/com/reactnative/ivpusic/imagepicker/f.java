package com.reactnative.ivpusic.imagepicker;

import android.util.Log;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ResultCollector.java */
/* JADX INFO: loaded from: classes2.dex */
class f {
    private Promise a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5102b;
    private boolean c;
    private AtomicInteger d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WritableArray f5103e;
    private boolean f;

    f() {
    }

    private synchronized boolean a() {
        if (this.f) {
            Log.w("image-crop-picker", "Skipping result, already sent...");
            return false;
        }
        if (this.a != null) {
            return true;
        }
        Log.w("image-crop-picker", "Trying to notify success but promise is not set");
        return false;
    }

    synchronized void b(String str, String str2) {
        if (a()) {
            Log.e("image-crop-picker", "Promise rejected. " + str2);
            this.a.reject(str, str2);
            this.f = true;
        }
    }

    synchronized void c(String str, Throwable th) {
        if (a()) {
            Log.e("image-crop-picker", "Promise rejected. " + th.getMessage());
            this.a.reject(str, th);
            this.f = true;
        }
    }

    synchronized void d(WritableMap writableMap) {
        if (a()) {
            if (this.c) {
                this.f5103e.pushMap(writableMap);
                if (this.d.addAndGet(1) == this.f5102b) {
                    this.a.resolve(this.f5103e);
                    this.f = true;
                }
            } else {
                this.a.resolve(writableMap);
                this.f = true;
            }
        }
    }

    synchronized void e(int i) {
        this.f5102b = i;
        this.d = new AtomicInteger(0);
    }

    synchronized void f(Promise promise, boolean z) {
        this.a = promise;
        this.c = z;
        this.f = false;
        this.f5102b = 0;
        this.d = new AtomicInteger(0);
        if (z) {
            this.f5103e = new WritableNativeArray();
        }
    }
}
