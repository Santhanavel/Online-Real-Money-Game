package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
@com.facebook.soloader.d
class PreverificationHelper {
    PreverificationHelper() {
    }

    @com.facebook.soloader.d
    @TargetApi(26)
    boolean shouldUseHardwareBitmapConfig(Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }
}
