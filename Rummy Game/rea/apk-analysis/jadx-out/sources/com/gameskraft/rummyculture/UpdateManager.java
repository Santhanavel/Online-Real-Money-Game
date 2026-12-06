package com.gameskraft.rummyculture;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class UpdateManager extends ReactContextBaseJavaModule {
    private Context context;

    public UpdateManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = null;
        this.context = reactApplicationContext;
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "UpdateManager";
    }

    @ReactMethod
    public void installUpdate(String str, Promise promise) {
        Uri uriFromFile;
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.intent.action.VIEW");
        File file = new File(str);
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                intent.addFlags(1);
                uriFromFile = FileProvider.e(this.context, this.context.getPackageName() + ".fileprovider", file);
            } else {
                uriFromFile = Uri.fromFile(file);
            }
            intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
            this.context.startActivity(intent);
        } catch (Exception e2) {
            promise.reject(e2);
        }
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }
}
