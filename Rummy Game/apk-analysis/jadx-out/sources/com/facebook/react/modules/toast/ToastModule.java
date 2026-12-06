package com.facebook.react.modules.toast;

import android.widget.Toast;
import com.facebook.fbreact.specs.NativeToastAndroidSpec;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@com.facebook.react.x.a.a(name = ToastModule.NAME)
public class ToastModule extends NativeToastAndroidSpec {
    private static final String DURATION_LONG_KEY = "LONG";
    private static final String DURATION_SHORT_KEY = "SHORT";
    private static final String GRAVITY_BOTTOM_KEY = "BOTTOM";
    private static final String GRAVITY_CENTER = "CENTER";
    private static final String GRAVITY_TOP_KEY = "TOP";
    public static final String NAME = "ToastAndroid";

    class a implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3109b;

        a(String str, int i) {
            this.a = str;
            this.f3109b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(ToastModule.this.getReactApplicationContext(), this.a, this.f3109b).show();
        }
    }

    class b implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3110b;
        final /* synthetic */ int c;

        b(String str, int i, int i2) {
            this.a = str;
            this.f3110b = i;
            this.c = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast toastMakeText = Toast.makeText(ToastModule.this.getReactApplicationContext(), this.a, this.f3110b);
            toastMakeText.setGravity(this.c, 0, 0);
            toastMakeText.show();
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3111b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f3112e;

        c(String str, int i, int i2, int i3, int i4) {
            this.a = str;
            this.f3111b = i;
            this.c = i2;
            this.d = i3;
            this.f3112e = i4;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast toastMakeText = Toast.makeText(ToastModule.this.getReactApplicationContext(), this.a, this.f3111b);
            toastMakeText.setGravity(this.c, this.d, this.f3112e);
            toastMakeText.show();
        }
    }

    public ToastModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public Map<String, Object> getTypedExportedConstants() {
        HashMap mapB = com.facebook.react.common.c.b();
        mapB.put(DURATION_SHORT_KEY, 0);
        mapB.put(DURATION_LONG_KEY, 1);
        mapB.put(GRAVITY_TOP_KEY, 49);
        mapB.put(GRAVITY_BOTTOM_KEY, 81);
        mapB.put(GRAVITY_CENTER, 17);
        return mapB;
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void show(String str, double d) {
        UiThreadUtil.runOnUiThread(new a(str, (int) d));
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void showWithGravity(String str, double d, double d3) {
        UiThreadUtil.runOnUiThread(new b(str, (int) d, (int) d3));
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void showWithGravityAndOffset(String str, double d, double d3, double d4, double d5) {
        UiThreadUtil.runOnUiThread(new c(str, (int) d, (int) d3, (int) d4, (int) d5));
    }
}
