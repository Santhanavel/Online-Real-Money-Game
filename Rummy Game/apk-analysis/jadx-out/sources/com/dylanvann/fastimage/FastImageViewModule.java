package com.dylanvann.fastimage;

import android.app.Activity;
import com.bumptech.glide.c;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: loaded from: classes.dex */
class FastImageViewModule extends ReactContextBaseJavaModule {
    private static final String REACT_CLASS = "FastImageView";

    class a implements Runnable {
        final /* synthetic */ ReadableArray a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f2674b;

        a(FastImageViewModule fastImageViewModule, ReadableArray readableArray, Activity activity) {
            this.a = readableArray;
            this.f2674b = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (int i = 0; i < this.a.size(); i++) {
                ReadableMap map = this.a.getMap(i);
                FastImageSource fastImageSourceC = com.dylanvann.fastimage.a.c(this.f2674b, map);
                c.C(this.f2674b.getApplicationContext()).mo15load(fastImageSourceC.isBase64Resource() ? fastImageSourceC.getSource() : fastImageSourceC.isResource() ? fastImageSourceC.getUri() : fastImageSourceC.getGlideUrl()).apply((com.bumptech.glide.request.a<?>) com.dylanvann.fastimage.a.d(this.f2674b, fastImageSourceC, map)).preload();
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ Activity a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Promise f2675b;

        b(FastImageViewModule fastImageViewModule, Activity activity, Promise promise) {
            this.a = activity;
            this.f2675b = promise;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.e(this.a.getApplicationContext()).c();
            this.f2675b.resolve(null);
        }
    }

    FastImageViewModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    public void clearDiskCache(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
        } else {
            c.e(currentActivity.getApplicationContext()).b();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void clearMemoryCache(Promise promise) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
        } else {
            currentActivity.runOnUiThread(new b(this, currentActivity, promise));
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactMethod
    public void preload(ReadableArray readableArray) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        currentActivity.runOnUiThread(new a(this, readableArray, currentActivity));
    }
}
