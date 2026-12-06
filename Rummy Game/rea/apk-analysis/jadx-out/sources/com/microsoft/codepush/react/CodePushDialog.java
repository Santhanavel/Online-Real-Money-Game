package com.microsoft.codepush.react;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes2.dex */
public class CodePushDialog extends ReactContextBaseJavaModule {

    class a implements LifecycleEventListener {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5023b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Callback f5024e;

        a(String str, String str2, String str3, String str4, Callback callback) {
            this.a = str;
            this.f5023b = str2;
            this.c = str3;
            this.d = str4;
            this.f5024e = callback;
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostDestroy() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostPause() {
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostResume() {
            Activity currentActivity = CodePushDialog.this.getCurrentActivity();
            if (currentActivity != null) {
                CodePushDialog.this.getReactApplicationContext().removeLifecycleEventListener(this);
                CodePushDialog.this.showDialogInternal(this.a, this.f5023b, this.c, this.d, this.f5024e, currentActivity);
            }
        }
    }

    class b implements DialogInterface.OnClickListener {
        final /* synthetic */ Callback a;

        b(CodePushDialog codePushDialog, Callback callback) {
            this.a = callback;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            try {
                dialogInterface.cancel();
                if (i == -2) {
                    this.a.invoke(1);
                } else {
                    if (i != -1) {
                        throw new c("Unknown button ID pressed.");
                    }
                    this.a.invoke(0);
                }
            } catch (Throwable th) {
                f.i(th);
            }
        }
    }

    public CodePushDialog(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDialogInternal(String str, String str2, String str3, String str4, Callback callback, Activity activity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setCancelable(false);
        b bVar = new b(this, callback);
        if (str != null) {
            builder.setTitle(str);
        }
        if (str2 != null) {
            builder.setMessage(str2);
        }
        if (str3 != null) {
            builder.setPositiveButton(str3, bVar);
        }
        if (str4 != null) {
            builder.setNegativeButton(str4, bVar);
        }
        builder.create().show();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "CodePushDialog";
    }

    @ReactMethod
    public void showDialog(String str, String str2, String str3, String str4, Callback callback, Callback callback2) {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            getReactApplicationContext().addLifecycleEventListener(new a(str, str2, str3, str4, callback));
        } else {
            showDialogInternal(str, str2, str3, str4, callback, currentActivity);
        }
    }
}
