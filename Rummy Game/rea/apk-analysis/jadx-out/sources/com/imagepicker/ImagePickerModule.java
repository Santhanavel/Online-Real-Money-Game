package com.imagepicker;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import java.io.File;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = ImagePickerModule.NAME)
public class ImagePickerModule extends ReactContextBaseJavaModule implements ActivityEventListener {
    static final String NAME = "ImagePickerManager";
    public static final int REQUEST_LAUNCH_IMAGE_CAPTURE = 13001;
    public static final int REQUEST_LAUNCH_LIBRARY = 13003;
    public static final int REQUEST_LAUNCH_VIDEO_CAPTURE = 13002;
    Callback callback;
    Uri cameraCaptureURI;
    private Uri fileUri;
    d options;
    final ReactApplicationContext reactContext;

    public ImagePickerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void launchCamera(ReadableMap readableMap, Callback callback) {
        int i;
        Intent intent;
        File fileC;
        if (!e.v(this.reactContext)) {
            callback.invoke(e.j(e.f5018b, null));
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            callback.invoke(e.j(e.d, "Activity error"));
            return;
        }
        if (!e.w(this.reactContext, currentActivity)) {
            callback.invoke(e.j(e.d, e.g));
            return;
        }
        this.callback = callback;
        d dVar = new d(readableMap);
        this.options = dVar;
        if (dVar.h.booleanValue() && Build.VERSION.SDK_INT <= 28 && !e.u(currentActivity)) {
            callback.invoke(e.j(e.c, null));
            return;
        }
        if (this.options.k.equals(e.f)) {
            i = REQUEST_LAUNCH_VIDEO_CAPTURE;
            intent = new Intent("android.media.action.VIDEO_CAPTURE");
            intent.putExtra("android.intent.extra.videoQuality", this.options.d);
            int i2 = this.options.i;
            if (i2 > 0) {
                intent.putExtra("android.intent.extra.durationLimit", i2);
            }
            fileC = e.c(this.reactContext, "mp4");
            this.cameraCaptureURI = e.d(fileC, this.reactContext);
        } else {
            i = REQUEST_LAUNCH_IMAGE_CAPTURE;
            intent = new Intent("android.media.action.IMAGE_CAPTURE");
            fileC = e.c(this.reactContext, "jpg");
            this.cameraCaptureURI = e.d(fileC, this.reactContext);
        }
        if (this.options.j.booleanValue()) {
            e.D(intent);
        }
        this.fileUri = Uri.fromFile(fileC);
        intent.putExtra("output", this.cameraCaptureURI);
        intent.addFlags(3);
        try {
            currentActivity.startActivityForResult(intent, i);
        } catch (ActivityNotFoundException e2) {
            callback.invoke(e.j(e.d, e2.getMessage()));
            this.callback = null;
        }
    }

    @ReactMethod
    public void launchImageLibrary(ReadableMap readableMap, Callback callback) {
        Intent intent;
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            callback.invoke(e.j(e.d, "Activity error"));
            return;
        }
        this.callback = callback;
        d dVar = new d(readableMap);
        this.options = dVar;
        boolean z = dVar.a == 1;
        boolean zEquals = this.options.k.equals(e.f5019e);
        boolean zEquals2 = this.options.k.equals(e.f);
        if (z && (zEquals || zEquals2)) {
            intent = new Intent("android.intent.action.PICK");
        } else {
            intent = new Intent("android.intent.action.GET_CONTENT");
            intent.addCategory("android.intent.category.OPENABLE");
        }
        if (!z) {
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        if (zEquals) {
            intent.setType("image/*");
        } else if (zEquals2) {
            intent.setType("video/*");
        } else {
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
        }
        try {
            currentActivity.startActivityForResult(intent, REQUEST_LAUNCH_LIBRARY);
        } catch (ActivityNotFoundException e2) {
            callback.invoke(e.j(e.d, e2.getMessage()));
            this.callback = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        if (!e.z(i) || this.callback == null) {
            return;
        }
        if (i2 != -1) {
            if (i == 13001) {
                e.e(this.fileUri);
            }
            try {
                try {
                    this.callback.invoke(e.i());
                    this.callback = null;
                    return;
                } catch (RuntimeException e2) {
                    this.callback.invoke(e.j(e.d, e2.getMessage()));
                    this.callback = null;
                    switch (i) {
                        case REQUEST_LAUNCH_IMAGE_CAPTURE /* 13001 */:
                            if (this.options.h.booleanValue()) {
                                e.C(this.cameraCaptureURI, this.reactContext, "photo");
                            }
                            onAssetsObtained(Collections.singletonList(this.fileUri));
                            return;
                        case REQUEST_LAUNCH_VIDEO_CAPTURE /* 13002 */:
                            if (this.options.h.booleanValue()) {
                                e.C(this.cameraCaptureURI, this.reactContext, "video");
                            }
                            onAssetsObtained(Collections.singletonList(this.fileUri));
                            return;
                        case REQUEST_LAUNCH_LIBRARY /* 13003 */:
                            onAssetsObtained(e.a(intent));
                            return;
                        default:
                            return;
                    }
                }
            } catch (Throwable th) {
                this.callback = null;
                throw th;
            }
        }
        switch (i) {
            case REQUEST_LAUNCH_IMAGE_CAPTURE /* 13001 */:
                if (this.options.h.booleanValue()) {
                    e.C(this.cameraCaptureURI, this.reactContext, "photo");
                }
                onAssetsObtained(Collections.singletonList(this.fileUri));
                return;
            case REQUEST_LAUNCH_VIDEO_CAPTURE /* 13002 */:
                if (this.options.h.booleanValue()) {
                    e.C(this.cameraCaptureURI, this.reactContext, "video");
                }
                onAssetsObtained(Collections.singletonList(this.fileUri));
                return;
            case REQUEST_LAUNCH_LIBRARY /* 13003 */:
                onAssetsObtained(e.a(intent));
                return;
            default:
                return;
        }
    }

    void onAssetsObtained(List<Uri> list) {
        try {
            try {
                this.callback.invoke(e.s(list, this.options, this.reactContext));
            } catch (RuntimeException e2) {
                this.callback.invoke(e.j(e.d, e2.getMessage()));
            }
        } finally {
            this.callback = null;
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
